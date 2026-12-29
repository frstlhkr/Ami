package com.ami.assistant.system

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.ami.assistant.R
import com.ami.assistant.data.Delivery as DeliveryMode
import com.ami.assistant.data.ReminderEntity
import com.ami.assistant.domain.MessageFormatter
import com.ami.assistant.ui.AlertActivity
import com.ami.assistant.ui.MainActivity

object NotificationHelper {

    const val CHANNEL_REMINDERS = "reminders_v1"
    const val CHANNEL_SILENT = "reminders_silent_v1"
    const val CHANNEL_CALLS = "reminder_calls_v1"
    const val CHANNEL_LISTENING = "listening_v1"
    const val CHANNEL_STATUS = "status_v1"

    const val ID_WAKE_SERVICE = 9001
    const val ID_STATUS = 9003

    fun ensureChannels(context: Context) {
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val defSound = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_NOTIFICATION)
        val ringSound = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_RINGTONE)
        val alarmAttrs = android.media.AudioAttributes.Builder()
            .setUsage(android.media.AudioAttributes.USAGE_ALARM).setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
        val ringAttrs = android.media.AudioAttributes.Builder()
            .setUsage(android.media.AudioAttributes.USAGE_NOTIFICATION_RINGTONE).setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION).build()

        val reminders = NotificationChannel(CHANNEL_REMINDERS, context.getString(R.string.channel_reminders), NotificationManager.IMPORTANCE_HIGH).apply {
            description = "Rappels Ami"
            enableVibration(true); setSound(defSound, alarmAttrs); setBypassDnd(false)
        }
        val silent = NotificationChannel(CHANNEL_SILENT, context.getString(R.string.channel_reminders_silent), NotificationManager.IMPORTANCE_HIGH).apply {
            description = "Rappels en mode silencieux"
            enableVibration(true); setSound(null, null)
        }
        val calls = NotificationChannel(CHANNEL_CALLS, context.getString(R.string.channel_calls), NotificationManager.IMPORTANCE_HIGH).apply {
            description = "Appels Ami"
            enableVibration(true); vibrationPattern = longArrayOf(0, 800, 600, 800, 600, 800)
            setSound(ringSound, ringAttrs)
        }
        val listening = NotificationChannel(CHANNEL_LISTENING, context.getString(R.string.channel_listening), NotificationManager.IMPORTANCE_LOW).apply {
            setSound(null, null); setShowBadge(false)
        }
        val status = NotificationChannel(CHANNEL_STATUS, context.getString(R.string.channel_status), NotificationManager.IMPORTANCE_LOW).apply {
            setSound(null, null); setShowBadge(false)
        }
        nm.createNotificationChannels(listOf(reminders, silent, calls, listening, status))
    }

    fun reminderNotificationId(id: Long): Int = (((id % 1_000_000).toInt()) * 4) + 1
    fun callNotificationId(id: Long): Int = (((id % 1_000_000).toInt()) * 4) + 2

    fun cancel(context: Context, reminder: ReminderEntity) {
        NotificationManagerCompat.from(context).apply {
            cancel(reminderNotificationId(reminder.id))
            cancel(callNotificationId(reminder.id))
        }
    }

    private fun actionIntent(context: Context, reminderId: Long, action: String, minutes: Int = 0): PendingIntent {
        val intent = Intent(context, ActionReceiver::class.java).apply {
            this.action = action
            putExtra(ActionReceiver.EXTRA_ID, reminderId)
            putExtra(ActionReceiver.EXTRA_MINUTES, minutes)
        }
        val code = (reminderId * 31 + action.hashCode() and 0x7fffffff).toInt()
        return PendingIntent.getBroadcast(
            context, code, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun canUseFullScreen(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < 34) return true
        val nm = context.getSystemService(NotificationManager::class.java) ?: return false
        return nm.canUseFullScreenIntent()
    }

    /** Builds & posts the delivery notification. Returns true when a full-screen activity was attached. */
    fun deliver(context: Context, reminder: ReminderEntity, message: String, respectSilent: Boolean, soundOn: Boolean = true): Boolean {
        ensureChannels(context)
        val isCall = reminder.deliveryMode == DeliveryMode.CALL
        val silent = (respectSilent && isSilenced(context)) || !soundOn
        val channel = when {
            isCall -> CHANNEL_CALLS
            silent -> CHANNEL_SILENT
            else -> CHANNEL_REMINDERS
        }
        val notifId = if (isCall) callNotificationId(reminder.id) else reminderNotificationId(reminder.id)
        val title = when {
            isCall -> "Ami vous appelle"
            else -> "Rappel"
        }

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("route", "reminders")
        }
        val openPi = PendingIntent.getActivity(
            context, notifId, openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, channel)
            .setSmallIcon(R.drawable.ic_stat_ami)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setContentIntent(openPi)
            .setAutoCancel(false)
            .addAction(0, "Terminé", actionIntent(context, reminder.id, ActionReceiver.ACTION_DONE))
            .addAction(0, "Snooze 10 min", actionIntent(context, reminder.id, ActionReceiver.ACTION_SNOOZE, 10))
            .addAction(0, "Ignorer", actionIntent(context, reminder.id, ActionReceiver.ACTION_DISMISS))

        var fullScreen = false
        if (reminder.deliveryMode != DeliveryMode.NOTIFICATION && !(silent && !isCall) && canUseFullScreen(context)) {
            val alertIntent = Intent(context, AlertActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra(AlertActivity.EXTRA_ID, reminder.id)
                putExtra(AlertActivity.EXTRA_MESSAGE, message)
                putExtra(AlertActivity.EXTRA_LANG, reminder.language)
                putExtra(AlertActivity.EXTRA_MODE, reminder.deliveryMode)
                putExtra(AlertActivity.EXTRA_SPEAK, reminder.deliveryMode == DeliveryMode.SPOKEN || isCall)
            }
            val alertPi = PendingIntent.getActivity(
                context, notifId + 100, alertIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.setFullScreenIntent(alertPi, true)
            fullScreen = true
        }

        runCatching { NotificationManagerCompat.from(context).notify(notifId, builder.build()) }
        return fullScreen
    }

    fun isSilenced(context: Context): Boolean {
        val nm = context.getSystemService(NotificationManager::class.java) ?: return false
        return nm.currentInterruptionFilter != NotificationManager.INTERRUPTION_FILTER_ALL
    }

    /** « Reprendre l'écoute » status notification (shown after boot when the mic FGS cannot auto-start). */
    fun showResumeListening(context: Context, snoozeMinutes: Int = 0) {
        ensureChannels(context)
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("resume_listening", true)
            putExtra("route", "home")
        }
        val pi = PendingIntent.getActivity(
            context, ID_STATUS, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val n = NotificationCompat.Builder(context, CHANNEL_STATUS)
            .setSmallIcon(R.drawable.ic_stat_ami)
            .setContentTitle("Ami est prêt à écouter")
            .setContentText("Touchez pour réactiver l'écoute « Salut Ami »")
            .setContentIntent(pi)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
        runCatching { NotificationManagerCompat.from(context).notify(ID_STATUS, n) }
    }

    fun cancelStatus(context: Context) {
        NotificationManagerCompat.from(context).cancel(ID_STATUS)
    }
}
