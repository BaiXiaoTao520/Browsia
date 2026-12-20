/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.zex.zexbrowse.download

import android.content.Context
import android.net.Uri
import com.zex.zexbrowse.R
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.job
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.security.MessageDigest
import java.util.concurrent.TimeUnit
import kotlin.coroutines.coroutineContext

data class UpdateDownloadResult(val file: File, val sha256: String)

data class UpdateDownloadProgress(
    val downloadedBytes: Long,
    val totalBytes: Long
) {
    val percent: Int
        get() = if (totalBytes > 0L) ((downloadedBytes * 100) / totalBytes).toInt().coerceIn(0, 100) else 0
}

internal fun updateFiles(filesDir: File, fileName: String): Pair<File, File> {
    // The version used in fileName comes from release metadata; keep it inside filesDir.
    val safeName = fileName.replace('/', '_').replace('\\', '_')
        .takeUnless { it.isBlank() || it == "." || it == ".." } ?: "Browsia-update.apk"
    val destination = File(File(filesDir, "updates"), safeName)
    return destination to File(destination.parentFile, "${destination.name}.download")
}

object ApkHashVerifier {
    suspend fun sha256(input: InputStream): String = withContext(Dispatchers.IO) {
        val digest = MessageDigest.getInstance("SHA-256")
        input.use { stream ->
            val buffer = ByteArray(8192)
            while (true) {
                val count = stream.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        digest.digest().joinToString("") { byte -> "%02x".format(byte) }
    }
}

class DownloadManager(private val context: Context) {
    private companion object {
        // Activity recreation can replace the screen before the cancelled writer finishes.
        val updateFileLock = Mutex()
    }

    private val client = OkHttpClient()
    private val updateClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    /** 更新包存放目录：不进用户下载目录，仅用于应用内更新流程 */
    private fun updateDirectory(): File =
        File(context.filesDir, "updates")

    /** 更新包与同名临时文件；统一定位，避免下载与清场指向不同路径 */
    private fun updateFiles(fileName: String): Pair<File, File> = updateFiles(context.filesDir, fileName)

    /** 删除更新包及其未完成的临时文件，供取消下载 / 放弃安装时清场，避免残留 */
    suspend fun deleteUpdateApk(fileName: String) = updateFileLock.withLock {
        withContext(Dispatchers.IO) {
            val (destination, temporary) = updateFiles(fileName)
            temporary.delete()
            destination.delete()
        }
    }

    private fun isUpdateApk(file: File): Boolean =
        file.isFile && file.length() > 0L &&
            context.packageManager.getPackageArchiveInfo(file.absolutePath, 0)?.packageName == context.packageName

    suspend fun recoverUpdateApk(fileName: String, savedPath: String): File? = updateFileLock.withLock {
        withContext(Dispatchers.IO) {
            val (destination, _) = updateFiles(fileName)
            // Android may expose filesDir through an alias such as /data/user/0.
            val expected = File(File(context.filesDir.canonicalFile, "updates"), destination.name)
            destination.takeIf {
                it.absolutePath == savedPath && it.canonicalFile == expected && isUpdateApk(it)
            }
        }
    }

    suspend fun download(url: String, target: Uri): String = withContext(Dispatchers.IO) {
        val request = Request.Builder().url(url).header("User-Agent", DOWNLOAD_USER_AGENT).build()
        client.newCall(request).execute().use { response ->
            check(response.isSuccessful) { context.getString(R.string.dl_err_http, response.code.toString()) }
            val responseBody = response.body ?: error(context.getString(R.string.dl_err_empty_body))
            val output = context.contentResolver.openOutputStream(target) ?: error(context.getString(R.string.dl_err_cannot_write))
            output.use { stream -> responseBody.byteStream().use { input -> input.copyTo(stream) } }
        }
        val downloadedFile = context.contentResolver.openInputStream(target) ?: error(context.getString(R.string.dl_err_cannot_read))
        ApkHashVerifier.sha256(downloadedFile)
    }

    /**
     * 下载更新包，支持暂停后续传：已有临时文件时用 Range 从断点继续。
     *
     * 取消（暂停）时保留临时文件；真实错误会清掉临时文件，重试从头开始。
     */
    suspend fun downloadUpdateApk(
        url: String,
        fileName: String,
        onProgress: (UpdateDownloadProgress) -> Unit
    ): UpdateDownloadResult = updateFileLock.withLock {
        downloadUpdateApkLocked(url, fileName, onProgress)
    }

    @OptIn(InternalCoroutinesApi::class)
    private suspend fun downloadUpdateApkLocked(
        url: String,
        fileName: String,
        onProgress: (UpdateDownloadProgress) -> Unit
    ): UpdateDownloadResult = withContext(Dispatchers.IO) {
        val directory = updateDirectory()
        check(directory.exists() || directory.mkdirs()) { context.getString(R.string.dl_err_cannot_create_dir) }
        val (destination, temporary) = updateFiles(fileName)
        if (destination.exists()) destination.delete()

        var existing = if (temporary.exists()) temporary.length() else 0L

        try {
            val requestBuilder = Request.Builder().url(url).header("User-Agent", DOWNLOAD_USER_AGENT)
            if (existing > 0L) requestBuilder.header("Range", "bytes=$existing-")
            val call = updateClient.newCall(requestBuilder.build())
            val cancellationHandle = coroutineContext.job.invokeOnCompletion(onCancelling = true) { cause ->
                if (cause is CancellationException) call.cancel()
            }
            try {
                call.execute().use { response ->
                    if (existing > 0L && response.code == 416) {
                        temporary.delete()
                        error(context.getString(R.string.dl_err_http, response.code.toString()))
                    }
                    // 服务器不支持断点续传时丢弃旧片段从头再来
                    if (existing > 0L && response.code == 200) {
                        temporary.delete()
                        existing = 0L
                    }
                    check(response.isSuccessful) { context.getString(R.string.dl_err_http, response.code.toString()) }
                    val responseBody = response.body ?: error(context.getString(R.string.dl_err_empty_body))
                    val remaining = responseBody.contentLength()
                    val totalBytes = if (remaining > 0L) existing + remaining else 0L
                    var downloadedBytes = existing
                    var lastEmittedBytes = existing
                    var lastEmitNanos = System.nanoTime()
                    withContext(Dispatchers.Main.immediate) {
                        onProgress(UpdateDownloadProgress(downloadedBytes, totalBytes))
                    }
                    responseBody.byteStream().use { input ->
                        FileOutputStream(temporary, existing > 0L).buffered().use { output ->
                            val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                            while (true) {
                                coroutineContext.ensureActive()
                                val count = input.read(buffer)
                                if (count < 0) break
                                output.write(buffer, 0, count)
                                downloadedBytes += count
                                val now = System.nanoTime()
                                if (downloadedBytes - lastEmittedBytes >= 64L * 1024L || now - lastEmitNanos >= 1_000_000_000L) {
                                    lastEmittedBytes = downloadedBytes
                                    lastEmitNanos = now
                                    withContext(Dispatchers.Main.immediate) {
                                        onProgress(UpdateDownloadProgress(downloadedBytes, totalBytes))
                                    }
                                }
                            }
                        }
                    }
                    if (totalBytes > 0L && temporary.length() < totalBytes) {
                        error(context.getString(R.string.dl_err_cannot_save_update))
                    }
                    val finalTotal = totalBytes.takeIf { it > 0L } ?: downloadedBytes
                    withContext(Dispatchers.Main.immediate) {
                        onProgress(UpdateDownloadProgress(finalTotal, finalTotal))
                    }
                    check(temporary.renameTo(destination)) { context.getString(R.string.dl_err_cannot_save_update) }
                    // The system installer verifies the signing identity when applying an update.
                    if (!isUpdateApk(destination)) {
                        destination.delete()
                        error(context.getString(R.string.dl_err_invalid_update))
                    }
                    val digest = destination.inputStream().use { ApkHashVerifier.sha256(it) }
                    UpdateDownloadResult(destination, digest)
                }
            } finally {
                cancellationHandle.dispose()
            }
        } catch (cancelled: CancellationException) {
            // 暂停：保留已下载的临时文件，继续时从这里续传
            throw cancelled
        } catch (throwable: Throwable) {
            if (!coroutineContext.isActive) throw CancellationException("download cancelled")
            temporary.delete()
            throw throwable
        }
    }
}
