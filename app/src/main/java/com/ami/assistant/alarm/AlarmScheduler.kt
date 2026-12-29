package com.ami.assistant.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ami.assistant.ui.MainActivity
import com.ami.assistant.model.Reminder

class AlarmScheduler(private val context: Context) {

    fun schedule(reminder: Reminder) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pendingIntent = createPendingIntent(reminder)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (alarmManager.canScheduleExactAlarms()) {
                alarmManager.setAlarmClock(
                    AlarmManager.AlarmClockInfo(reminder.triggerAt, createMainActivityPendingIntent()),
                    pendingIntent
                )
            } else {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, reminder.triggerAt, pendingIntent)
            }
        } else {
            alarmManager.setAlarmClock(
                AlarmManager.AlarmClockInfo(reminder.triggerAt, createMainActivityPendingIntent()),
                pendingIntent
            )
        }
    }

    fun cancel(reminderId: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pendingIntent = createPendingIntentById(reminderId)
        alarmManager.cancel(pendingIntent)
    }

    private fun createPendingIntent(reminder: Reminder): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = AlarmReceiver.ACTION_FIRE
            data = android.net.Uri.parse("ami://reminder/${reminder.id}/MAIN")
            putExtra("id", reminder.id)
            putExtra("kind", "MAIN")
            putExtra("at", reminder.triggerAt)
        }
        return PendingIntent.getBroadcast(
            context,
            (reminder.id * 2 + 0).toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun createPendingIntentById(reminderId: Long): PendingIntent {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            action = AlarmReceiver.ACTION_FIRE
            data = android.net.Uri.parse("ami://reminder/$reminderId/MAIN")
            putExtra("id", reminderId)
            putExtra("kind", "MAIN")
        }
        return PendingIntent.getBroadcast(
            context,
            (reminderId * 2 + 0).toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun createMainActivityPendingIntent(): PendingIntent {
        val intent = Intent(context, MainActivity::class.java)
        return PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
