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
import com.zex.zexbrowse.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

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
        val monotonicTimestampNanos: Long?,
        val pid: Int,
        val processName: String,
        val startType: Int,
        val reason: Int,
        val startComponent: Int?,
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
        if (Build.VERSION.SDK_INT < 35) return emptyList()
        val am = context.getSystemService(ActivityManager::class.java) ?: return emptyList()
        am.getHistoricalProcessStartReasons(50).map { info ->
            val timestamps = info.startupTimestamps
            val launch = timestamps[ApplicationStartInfo.START_TIMESTAMP_LAUNCH]
            val end = timestamps[ApplicationStartInfo.START_TIMESTAMP_FIRST_FRAME]
                ?: timestamps[ApplicationStartInfo.START_TIMESTAMP_FULLY_DRAWN]
            val duration = if (launch != null && end != null && end >= launch) {
                TimeUnit.NANOSECONDS.toMillis(end - launch)
            } else null
            val component = info.intent?.component?.flattenToShortString().orEmpty()
            StartRecord(
                monotonicTimestampNanos = launch,
                pid = info.pid,
                processName = info.processName.orEmpty().ifBlank { context.packageName },
                startType = info.startType,
                reason = info.reason,
                startComponent = if (Build.VERSION.SDK_INT >= 36) info.startComponent else null,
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

    fun exitReasonLabel(context: Context, reason: Int): String {
        val label = when (reason) {
            ApplicationExitInfo.REASON_UNKNOWN -> R.string.error_log_exit_unknown
            ApplicationExitInfo.REASON_EXIT_SELF -> R.string.error_log_exit_self
            ApplicationExitInfo.REASON_SIGNALED -> R.string.error_log_exit_signaled
            ApplicationExitInfo.REASON_LOW_MEMORY -> R.string.error_log_exit_low_memory
            ApplicationExitInfo.REASON_CRASH -> R.string.error_log_exit_crash
            ApplicationExitInfo.REASON_CRASH_NATIVE -> R.string.error_log_exit_crash_native
            ApplicationExitInfo.REASON_ANR -> R.string.error_log_exit_anr
            ApplicationExitInfo.REASON_INITIALIZATION_FAILURE -> R.string.error_log_exit_initialization_failure
            ApplicationExitInfo.REASON_PERMISSION_CHANGE -> R.string.error_log_exit_permission_change
            ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE -> R.string.error_log_exit_excessive_resource_usage
            ApplicationExitInfo.REASON_USER_REQUESTED -> R.string.error_log_exit_user_requested
            ApplicationExitInfo.REASON_USER_STOPPED -> R.string.error_log_exit_user_stopped
            ApplicationExitInfo.REASON_DEPENDENCY_DIED -> R.string.error_log_exit_dependency_died
            ApplicationExitInfo.REASON_OTHER -> R.string.error_log_exit_other
            ApplicationExitInfo.REASON_FREEZER -> R.string.error_log_exit_freezer
            ApplicationExitInfo.REASON_PACKAGE_STATE_CHANGE -> R.string.error_log_exit_package_state_change
            ApplicationExitInfo.REASON_PACKAGE_UPDATED -> R.string.error_log_exit_package_updated
            ApplicationExitInfo.REASON_MEMORY_LIMITER -> R.string.error_log_exit_memory_limiter
            ApplicationExitInfo.REASON_ANOMALY -> R.string.error_log_exit_anomaly
            else -> return context.getString(R.string.error_log_exit_reason_code, reason)
        }
        return context.getString(label)
    }

    fun startTypeLabel(context: Context, type: Int): String {
        val label = when (type) {
            ApplicationStartInfo.START_TYPE_COLD -> R.string.error_log_start_cold
            ApplicationStartInfo.START_TYPE_WARM -> R.string.error_log_start_warm
            ApplicationStartInfo.START_TYPE_HOT -> R.string.error_log_start_hot
            else -> R.string.error_log_start_unknown
        }
        return context.getString(label)
    }

    fun startReasonLabel(context: Context, reason: Int): String {
        val label = when (reason) {
            ApplicationStartInfo.START_REASON_ALARM -> R.string.error_log_start_alarm
            ApplicationStartInfo.START_REASON_BACKUP -> R.string.error_log_start_backup
            ApplicationStartInfo.START_REASON_BOOT_COMPLETE -> R.string.error_log_start_boot_complete
            ApplicationStartInfo.START_REASON_BROADCAST -> R.string.error_log_start_broadcast
            ApplicationStartInfo.START_REASON_CONTENT_PROVIDER -> R.string.error_log_start_content_provider
            ApplicationStartInfo.START_REASON_JOB -> R.string.error_log_start_job
            ApplicationStartInfo.START_REASON_LAUNCHER -> R.string.error_log_start_launcher
            ApplicationStartInfo.START_REASON_LAUNCHER_RECENTS -> R.string.error_log_start_launcher_recents
            ApplicationStartInfo.START_REASON_PUSH -> R.string.error_log_start_push
            ApplicationStartInfo.START_REASON_SERVICE -> R.string.error_log_start_service
            ApplicationStartInfo.START_REASON_START_ACTIVITY -> R.string.error_log_start_start_activity
            ApplicationStartInfo.START_REASON_OTHER -> R.string.error_log_start_other
            else -> return context.getString(R.string.error_log_start_reason_code, reason)
        }
        return context.getString(label)
    }

    private fun componentLabel(context: Context, component: Int?): String {
        val label = when (component) {
            ApplicationStartInfo.START_COMPONENT_ACTIVITY -> R.string.error_log_component_activity
            ApplicationStartInfo.START_COMPONENT_BROADCAST -> R.string.error_log_component_broadcast
            ApplicationStartInfo.START_COMPONENT_CONTENT_PROVIDER -> R.string.error_log_component_content_provider
            ApplicationStartInfo.START_COMPONENT_SERVICE -> R.string.error_log_component_service
            else -> R.string.error_log_component_unknown
        }
        return context.getString(label)
    }

    private fun startupStateLabel(context: Context, state: Int): String {
        val label = when (state) {
            ApplicationStartInfo.STARTUP_STATE_FIRST_FRAME_DRAWN -> R.string.error_log_state_first_frame_drawn
            ApplicationStartInfo.STARTUP_STATE_STARTED -> R.string.error_log_state_started
            ApplicationStartInfo.STARTUP_STATE_ERROR -> R.string.error_log_state_error
            else -> return context.getString(R.string.error_log_state_code, state)
        }
        return context.getString(label)
    }

    private fun importanceLabel(context: Context, importance: Int): String {
        val label = when (importance) {
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND_SERVICE -> R.string.error_log_importance_foreground_service
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND -> R.string.error_log_importance_foreground
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_VISIBLE -> R.string.error_log_importance_visible
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_SERVICE -> R.string.error_log_importance_service
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_CACHED -> R.string.error_log_importance_cached
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_PERCEPTIBLE -> R.string.error_log_importance_perceptible
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_TOP_SLEEPING -> R.string.error_log_importance_top_sleeping
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_CANT_SAVE_STATE -> R.string.error_log_importance_cant_save_state
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_EMPTY -> R.string.error_log_importance_empty
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_GONE -> R.string.error_log_importance_gone
            else -> return context.getString(R.string.error_log_importance_code, importance)
        }
        return context.getString(label)
    }

    fun formatTime(timestamp: Long): String =
        if (timestamp <= 0L) "-" else SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(timestamp))

    fun formatStartTimestamp(context: Context, timestampNanos: Long?): String =
        timestampNanos?.let { context.getString(R.string.error_log_startup_timestamp, it) } ?: "-"

    fun formatDuration(context: Context, durationMs: Long?): String =
        durationMs?.let { context.getString(R.string.error_log_duration, it) } ?: "-"

    fun startDispositionLabel(context: Context, forceStopped: Boolean): String = context.getString(
        if (forceStopped) R.string.error_log_start_after_force_stop else R.string.error_log_start_normal
    )

    private fun formatMemory(context: Context, sampleKb: Long): String =
        if (sampleKb <= 0L) "-" else context.getString(R.string.error_log_memory, sampleKb / 1024.0)

    private fun androidDetail(context: Context): String = context.getString(
        R.string.error_log_detail_android, Build.VERSION.RELEASE, Build.VERSION.SDK_INT,
        Build.MANUFACTURER, Build.MODEL
    )

    fun buildExitDetail(context: Context, record: ExitRecord): String = buildString {
        appendLine(context.getString(R.string.error_log_exit_detail_header))
        appendLine(context.getString(R.string.error_log_exit_time, formatTime(record.timestamp)))
        appendLine(context.getString(R.string.error_log_detail_process, record.processName, record.pid))
        appendLine(context.getString(
            R.string.error_log_detail_exit_reason, exitReasonLabel(context, record.reason), record.reason, record.status
        ))
        appendLine(context.getString(R.string.error_log_detail_importance, importanceLabel(context, record.importance)))
        appendLine(context.getString(
            R.string.error_log_detail_memory, formatMemory(context, record.pss), formatMemory(context, record.rss)
        ))
        appendLine(context.getString(R.string.error_log_detail_description, record.description.ifBlank { "-" }))
        append(androidDetail(context))
    }

    fun buildStartDetail(context: Context, record: StartRecord): String = buildString {
        appendLine(context.getString(R.string.error_log_start_detail_header))
        appendLine(context.getString(R.string.error_log_start_time, formatStartTimestamp(context, record.monotonicTimestampNanos)))
        appendLine(context.getString(R.string.error_log_detail_process, record.processName, record.pid))
        appendLine(context.getString(R.string.error_log_detail_start_type, startTypeLabel(context, record.startType)))
        appendLine(context.getString(R.string.error_log_detail_start_reason, startReasonLabel(context, record.reason)))
        val component = listOf(componentLabel(context, record.startComponent), record.component)
            .filter { it.isNotBlank() }.joinToString(" · ")
        appendLine(context.getString(R.string.error_log_detail_component, component))
        if (record.intentSummary.isNotBlank()) {
            appendLine(context.getString(R.string.error_log_detail_intent, record.intentSummary))
        }
        appendLine(context.getString(R.string.error_log_detail_state, startupStateLabel(context, record.startupState)))
        appendLine(context.getString(R.string.error_log_detail_duration, formatDuration(context, record.durationMs)))
        appendLine(startDispositionLabel(context, record.forceStopped))
        append(androidDetail(context))
    }
}
