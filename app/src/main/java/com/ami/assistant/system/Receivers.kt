package com.ami.assistant.system

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationManagerCompat
import com.ami.assistant.AmiApp
import com.ami.assistant.data.Delivery as DeliveryMode
import com.ami.assistant.domain.MessageFormatter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Fires a reminder delivery. */
class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val safeIntent = intent ?: return
        val id = safeIntent.getLongExtra(AlarmScheduler.EXTRA_ID, -1L)
        if (id <= 0) return
        val kindName = safeIntent.getStringExtra(AlarmScheduler.EXTRA_KIND) ?: AlarmKind.MAIN.name
        val kind = runCatching { AlarmKind.valueOf(kindName) }.getOrDefault(AlarmKind.MAIN)
        val at = safeIntent.getLongExtra(AlarmScheduler.EXTRA_AT, 0L)
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val services = AmiApp.of(context.applicationContext as AmiApp)
                val delivery = services.repository.fire(id, kind, at) ?: return@launch
                val r = delivery.reminder
                val msg = MessageFormatter.format(
                    r.text, r.language,
                    services.settings.templateStyle, services.settings.customTemplate
                )
                NotificationHelper.deliver(
                    context, r, msg,
                    services.settings.respectSilent, services.settings.notificationSound
                )
                // If the full-screen screen could not be shown, a tap still opens the app.
            } finally {
                pending.finish()
            }
        }
    }
}

/** Notification / call-screen actions: DONE, SNOOZE, DISMISS. */
class ActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val safeIntent = intent ?: return
        val id = safeIntent.getLongExtra(EXTRA_ID, -1L)
        if (id <= 0) return
        val minutes = safeIntent.getIntExtra(EXTRA_MINUTES, 10)
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val services = AmiApp.of(context.applicationContext as AmiApp)
                val r = services.repository.byId(id) ?: return@launch
                when (safeIntent.action) {
                    ACTION_DONE -> services.repository.done(r)
                    ACTION_SNOOZE -> services.repository.snooze(r, minutes)
                    ACTION_DISMISS -> services.repository.dismiss(r)
                }
                withContext(Dispatchers.Main) {
                    NotificationManagerCompat.from(context)
                        .cancel(NotificationHelper.reminderNotificationId(id))
                }
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_MINUTES = "minutes"
        const val ACTION_DONE = "com.ami.assistant.action.DONE"
        const val ACTION_SNOOZE = "com.ami.assistant.action.SNOOZE"
        const val ACTION_DISMISS = "com.ami.assistant.action.DISMISS"
        const val ACTION_CANCEL = "com.ami.assistant.action.CANCEL"
    }
}

/**
 * Boot / update / time changes: re-arm alarms and (when enabled) resume
 * hands-free listening. If Android refuses a microphone foreground service
 * from the background, we fall back to the "tap to resume" notification
 * instead of failing silently — the 1.x bug.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val services = AmiApp.of(context.applicationContext as AmiApp)
                services.repository.rearmAll()
                if (services.settings.wakeEnabled) {
                    val ok = com.ami.assistant.voice.WakeWordService.start(context)
                    if (!ok) NotificationHelper.showResumeListening(context)
                }
            } catch (t: Throwable) {
                // Never crash a boot receiver.
            } finally {
                pending.finish()
            }
        }
    }
}
