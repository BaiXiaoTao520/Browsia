/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.zex.zexbrowse.util

import android.app.ActivityManager
import android.app.ApplicationExitInfo
import android.app.ApplicationStartInfo
import android.content.Context
import android.content.Intent
import android.os.Build
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs

/** 系统记录的本应用进程退出与启动诊断数据。 */
object ProcessDiagnostics {

    data class ExitRecord(
        val timestamp: Long,
        val pid: Int,
        val processName: String,
        val reason: Int,
        val description: String,
        val status: Int,
        val importance: Int,
        val pss: Long,
        val rss: Long
    )

    data class StartRecord(
        val timestamp: Long,
        val pid: Int,
        val processName: String,
        val startType: Int,
        val reason: Int,
        val startComponent: Int,
        val startupState: Int,
        val launchMode: Int,
        val forceStopped: Boolean,
        val durationMs: Long?,
        val component: String,
        val intentSummary: String
    )

    fun exitRecords(context: Context): List<ExitRecord> = runCatching {
        val am = context.getSystemService(ActivityManager::class.java) ?: return emptyList()
        am.getHistoricalProcessExitReasons(context.packageName, 0, 50).map { info ->
            ExitRecord(
                timestamp = info.timestamp,
                pid = info.pid,
                processName = info.processName.orEmpty().ifBlank { context.packageName },
                reason = info.reason,
                description = info.description.orEmpty(),
                status = info.status,
                importance = info.importance,
                pss = info.pss,
                rss = info.rss
            )
        }
    }.getOrElse { emptyList() }

    fun startRecords(context: Context): List<StartRecord> = runCatching {
        val am = context.getSystemService(ActivityManager::class.java) ?: return emptyList()
        am.getHistoricalProcessStartReasons(50).map { info ->
            val timestamps = info.startupTimestamps
            val launch = timestamps[ApplicationStartInfo.START_TIMESTAMP_LAUNCH]
            val end = timestamps[ApplicationStartInfo.START_TIMESTAMP_FIRST_FRAME]
                ?: timestamps[ApplicationStartInfo.START_TIMESTAMP_FULLY_DRAWN]
            val duration = if (launch != null && end != null && end >= launch) {
                val raw = end - launch
                // 兼容不同系统版本返回毫秒或纳秒时间戳
                if (raw > 10_000_000L) raw / 1_000_000L else raw
            } else null
            val component = info.intent?.component?.flattenToShortString().orEmpty()
            StartRecord(
                timestamp = launch ?: timestamps.values.maxOrNull() ?: 0L,
                pid = info.pid,
                processName = info.processName.orEmpty().ifBlank { context.packageName },
                startType = info.startType,
                reason = info.reason,
                startComponent = info.startComponent,
                startupState = info.startupState,
                launchMode = info.launchMode,
                forceStopped = info.wasForceStopped(),
                durationMs = duration,
                component = component,
                intentSummary = info.intent?.let { intentSummary(it) }.orEmpty()
            )
        }
    }.getOrElse { emptyList() }

    private fun intentSummary(intent: Intent): String = buildString {
        intent.action?.let { append(it) }
        intent.data?.let { if (isNotEmpty()) append(" · "); append(it) }
    }

    fun exitReasonLabel(reason: Int): String = when (reason) {
        ApplicationExitInfo.REASON_UNKNOWN -> "未知退出"
        ApplicationExitInfo.REASON_EXIT_SELF -> "主动退出"
        ApplicationExitInfo.REASON_SIGNALED -> "信号终止"
        ApplicationExitInfo.REASON_LOW_MEMORY -> "低内存回收"
        ApplicationExitInfo.REASON_CRASH -> "应用崩溃"
        ApplicationExitInfo.REASON_CRASH_NATIVE -> "Native 崩溃"
        ApplicationExitInfo.REASON_ANR -> "应用无响应"
        ApplicationExitInfo.REASON_INITIALIZATION_FAILURE -> "初始化失败"
        ApplicationExitInfo.REASON_PERMISSION_CHANGE -> "权限变更"
        ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE -> "资源占用过高"
        ApplicationExitInfo.REASON_USER_REQUESTED -> "用户请求退出"
        ApplicationExitInfo.REASON_USER_STOPPED -> "用户强行停止"
        ApplicationExitInfo.REASON_DEPENDENCY_DIED -> "依赖进程终止"
        ApplicationExitInfo.REASON_OTHER -> "其他退出"
        ApplicationExitInfo.REASON_FREEZER -> "冻结/后台限制"
        ApplicationExitInfo.REASON_PACKAGE_STATE_CHANGE -> "应用状态变化"
        ApplicationExitInfo.REASON_PACKAGE_UPDATED -> "应用已更新"
        ApplicationExitInfo.REASON_MEMORY_LIMITER -> "内存超限"
        ApplicationExitInfo.REASON_ANOMALY -> "异常退出"
        else -> "退出原因 $reason"
    }

    fun startTypeLabel(type: Int): String = when (type) {
        ApplicationStartInfo.START_TYPE_COLD -> "冷启动"
        ApplicationStartInfo.START_TYPE_WARM -> "温启动"
        ApplicationStartInfo.START_TYPE_HOT -> "热启动"
        else -> "未知启动"
    }

    fun startReasonLabel(reason: Int): String = when (reason) {
        ApplicationStartInfo.START_REASON_ALARM -> "定时唤醒"
        ApplicationStartInfo.START_REASON_BACKUP -> "备份恢复"
        ApplicationStartInfo.START_REASON_BOOT_COMPLETE -> "开机启动"
        ApplicationStartInfo.START_REASON_BROADCAST -> "广播拉起"
        ApplicationStartInfo.START_REASON_CONTENT_PROVIDER -> "ContentProvider 调用"
        ApplicationStartInfo.START_REASON_JOB -> "定时任务拉起"
        ApplicationStartInfo.START_REASON_LAUNCHER -> "桌面图标点击"
        ApplicationStartInfo.START_REASON_LAUNCHER_RECENTS -> "最近任务点击"
        ApplicationStartInfo.START_REASON_PUSH -> "推送唤醒"
        ApplicationStartInfo.START_REASON_SERVICE -> "后台服务拉起"
        ApplicationStartInfo.START_REASON_START_ACTIVITY -> "启动 Activity"
        ApplicationStartInfo.START_REASON_OTHER -> "其他原因"
        else -> "启动原因 $reason"
    }

    private fun componentLabel(component: Int): String = when (component) {
        ApplicationStartInfo.START_COMPONENT_ACTIVITY -> "Activity"
        ApplicationStartInfo.START_COMPONENT_BROADCAST -> "Broadcast"
        ApplicationStartInfo.START_COMPONENT_CONTENT_PROVIDER -> "ContentProvider"
        ApplicationStartInfo.START_COMPONENT_SERVICE -> "Service"
        else -> "其他组件"
    }

    private fun startupStateLabel(state: Int): String = when (state) {
        ApplicationStartInfo.STARTUP_STATE_FIRST_FRAME_DRAWN -> "首帧已绘制"
        ApplicationStartInfo.STARTUP_STATE_STARTED -> "已启动"
        ApplicationStartInfo.STARTUP_STATE_ERROR -> "启动异常"
        else -> "状态 $state"
    }

    private fun importanceLabel(importance: Int): String = when {
        importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND_SERVICE -> "前台服务"
        importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND -> "前台进程"
        importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_VISIBLE -> "可见进程"
        importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_SERVICE -> "后台服务"
        importance >= ActivityManager.RunningAppProcessInfo.IMPORTANCE_CACHED -> "缓存进程"
        else -> "优先级 $importance"
    }

    fun formatTime(timestamp: Long): String =
        if (timestamp <= 0L) "-" else SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(timestamp))

    fun formatShortTime(timestamp: Long): String =
        if (timestamp <= 0L) "-" else SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(Date(timestamp))

    private fun formatMemory(value: Long): String {
        if (value <= 0L) return "-"
        // 不同系统版本该字段可能是 KB 或字节
        val bytes = if (abs(value) < 1_048_576L) value * 1024L else value
        val mb = bytes / (1024.0 * 1024.0)
        return String.format(Locale.US, "%.1f MB", mb)
    }

    fun buildExitDetail(record: ExitRecord): String = buildString {
        appendLine("=== Android 进程退出诊断记录 ===")
        appendLine("发生时间：${formatTime(record.timestamp)}")
        appendLine("进程信息：${record.processName} (PID ${record.pid})")
        appendLine("退出原因：${exitReasonLabel(record.reason)} (${record.reason}) (code=${record.reason}, status=${record.status})")
        appendLine("进程优先级：${importanceLabel(record.importance)}")
        appendLine("内存占用：PSS ${formatMemory(record.pss)} / RSS ${formatMemory(record.rss)}")
        appendLine("系统描述：${record.description.ifBlank { "-" }}")
        append("Android: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT}) · ${Build.MANUFACTURER} ${Build.MODEL}")
    }

    fun buildStartDetail(record: StartRecord): String = buildString {
        appendLine("=== Android 进程启动诊断记录 ===")
        appendLine("启动时间：${formatTime(record.timestamp)}")
        appendLine("进程信息：${record.processName} (PID ${record.pid})")
        appendLine("启动类型：${startTypeLabel(record.startType)}")
        appendLine("启动原因：${startReasonLabel(record.reason)}")
        appendLine("启动组件：${componentLabel(record.startComponent)}${if (record.component.isNotBlank()) " · ${record.component}" else ""}")
        if (record.intentSummary.isNotBlank()) appendLine("启动 Intent：${record.intentSummary}")
        appendLine("启动状态：${startupStateLabel(record.startupState)}")
        appendLine("启动耗时：${record.durationMs?.let { "${it} ms" } ?: "-"}")
        appendLine("强行停止后唤醒：${if (record.forceStopped) "是" else "否"}")
        append("Android: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT}) · ${Build.MANUFACTURER} ${Build.MODEL}")
    }
}
