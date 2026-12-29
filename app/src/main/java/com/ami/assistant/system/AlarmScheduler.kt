package com.ami.assistant.system

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.Log
import com.ami.assistant.ui.MainActivity

enum class AlarmKind { MAIN, SNOOZE }

/**
 * Exact alarms with graceful fallback.
 * - API 31+ : `canScheduleExactAlarms()` → `setAlarmClock` (exact, shows in system clock UI)
 * - otherwise (or SecurityException): `setAndAllowWhileIdle` inexact fallback, logged.
 */
class AlarmScheduler(private val context: Context) {

    private val alarmManager: AlarmManager? =
        context.getSystemService(AlarmManager::class.java)

    fun canScheduleExact(): Boolean =
        if (Build.VERSION.SDK_INT >= 31) alarmManager?.canScheduleExactAlarms() ?: false else true

    private fun requestCode(id: Long, kind: AlarmKind): Int =
        ((id * 2) + kind.ordinal).toInt().let { if (it == Int.MIN_VALUE) Int.MAX_VALUE else kotlin.math.abs(it) % Int.MAX_VALUE }

    private fun broadcastIntent(id: Long, kind: AlarmKind, at: Long): Intent =
        Intent(context, AlarmReceiver::class.java).apply {
            action = ACTION_FIRE
            data = Uri.parse("ami://reminder/$id/${kind.name}")
            putExtra(EXTRA_ID, id)
            putExtra(EXTRA_KIND, kind.name)
            putExtra(EXTRA_AT, at)
        }

    fun schedule(id: Long, kind: AlarmKind, atEpochMs: Long) {
        val am = alarmManager ?: return
        val pi = PendingIntent.getBroadcast(
            context, requestCode(id, kind), broadcastIntent(id, kind, atEpochMs),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        try {
            if (canScheduleExact()) {
                val showPi = PendingIntent.getActivity(
                    context, 0, Intent(context, MainActivity::class.java),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                am.setAlarmClock(AlarmManager.AlarmClockInfo(atEpochMs, showPi), pi)
            } else {
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atEpochMs, pi)
            }
        } catch (e: SecurityException) {
            Log.w(TAG, "Exact alarm refused, using inexact alarm", e)
            runCatching { am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atEpochMs, pi) }
        } catch (e: IllegalArgumentException) {
            Log.w(TAG, "Alarm time in the past ($atEpochMs), skipping", e)
        }
    }

    fun cancel(id: Long, kind: AlarmKind) {
        val am = alarmManager ?: return
        val pi = PendingIntent.getBroadcast(
            context, requestCode(id, kind), broadcastIntent(id, kind, 0L),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        runCatching { am.cancel(pi); pi.cancel() }
    }

    fun cancelAll(id: Long) {
        cancel(id, AlarmKind.MAIN)
        cancel(id, AlarmKind.SNOOZE)
    }

    companion object {
        const val TAG = "AmiAlarms"
        const val ACTION_FIRE = "com.ami.assistant.action.FIRE"
        const val EXTRA_ID = "id"
        const val EXTRA_KIND = "kind"
        const val EXTRA_AT = "at"
    }
}
