package com.ami.assistant.data

import android.content.Context
import com.ami.assistant.domain.NextOccurrence
import com.ami.assistant.system.AlarmKind
import com.ami.assistant.system.AlarmScheduler
import com.ami.assistant.system.NotificationHelper
import kotlinx.coroutines.flow.Flow
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

data class FireDelivery(val reminder: ReminderEntity, val occurrenceAt: Long, val late: Boolean)

class ReminderRepository(
    private val db: AmiDatabase,
    private val alarms: AlarmScheduler,
    private val context: Context,
    private val settings: AmiSettings? = null
) {
    val active: Flow<List<ReminderEntity>> = db.reminders().observeActive()
    val fired: Flow<List<ReminderEntity>> = db.reminders().observeFired()
    val history: Flow<List<HistoryEntity>> = db.history().observeRecent()

    suspend fun create(r: ReminderEntity): Long {
        val id = db.reminders().insert(r.copy(id = 0))
        alarms.schedule(id, AlarmKind.MAIN, r.effectiveAt())
        logHistory(id, r.text, r.effectiveAt(), Outcome.RESCHEDULED, r.deliveryMode)
        return id
    }

    suspend fun update(r: ReminderEntity) {
        val now = System.currentTimeMillis()
        db.reminders().update(r.copy(updatedAt = now))
        alarms.cancelAll(r.id)
        if (r.status == Status.ACTIVE) alarms.schedule(r.id, AlarmKind.MAIN, r.effectiveAt())
        logHistory(r.id, r.text, r.effectiveAt(), Outcome.RESCHEDULED, r.deliveryMode)
    }

    /** Marks [r] done, cancels its alarms, journals DONE. */
    suspend fun done(r: ReminderEntity) {
        val now = System.currentTimeMillis()
        db.reminders().update(r.copy(status = Status.DONE, completedAt = now, updatedAt = now))
        alarms.cancelAll(r.id)
        NotificationHelper.cancel(context, r)
        logHistory(r.id, r.text, r.effectiveAt(), Outcome.DONE, r.deliveryMode)
    }

    /** Snoozes [r] by [minutes]; returns the new trigger time. */
    suspend fun snooze(r: ReminderEntity, minutes: Int): Long {
        val now = System.currentTimeMillis()
        val until = now + minutes.coerceIn(1, 24 * 60) * 60_000L
        db.reminders().update(
            r.copy(
                status = Status.ACTIVE, snoozeUntil = until,
                snoozeCount = r.snoozeCount + 1, updatedAt = now
            )
        )
        alarms.cancel(r.id, AlarmKind.MAIN)
        alarms.schedule(r.id, AlarmKind.SNOOZE, until)
        NotificationHelper.cancel(context, r)
        logHistory(r.id, r.text, until, Outcome.SNOOZED, r.deliveryMode)
        return until
    }

    /** Voice/“cancel last”: cancels the freshest active reminder. */
    suspend fun cancelLastActive(): ReminderEntity? {
        val last = db.reminders().lastActive() ?: return null
        cancel(last)
        return last
    }

    suspend fun cancel(r: ReminderEntity) {
        val now = System.currentTimeMillis()
        db.reminders().update(r.copy(status = Status.CANCELLED, completedAt = now, updatedAt = now))
        alarms.cancelAll(r.id)
        NotificationHelper.cancel(context, r)
        logHistory(r.id, r.text, r.effectiveAt(), Outcome.CANCELLED, r.deliveryMode)
    }

    /** Dismiss a fired reminder without completing it (→ MISSED). */
    suspend fun dismiss(r: ReminderEntity) {
        val now = System.currentTimeMillis()
        db.reminders().update(r.copy(status = Status.MISSED, completedAt = now, updatedAt = now))
        alarms.cancelAll(r.id)
        NotificationHelper.cancel(context, r)
        logHistory(r.id, r.text, r.effectiveAt(), Outcome.MISSED, r.deliveryMode)
    }

    suspend fun delete(r: ReminderEntity) {
        alarms.cancelAll(r.id)
        NotificationHelper.cancel(context, r)
        db.reminders().deleteById(r.id)
        logHistory(r.id, r.text, r.effectiveAt(), Outcome.DELETED, r.deliveryMode)
    }

    suspend fun byId(id: Long): ReminderEntity? = db.reminders().byId(id)
    suspend fun allOnce(): List<ReminderEntity> = db.reminders().allOnce()
    suspend fun lastActiveOnce(): ReminderEntity? = db.reminders().lastActive()

    /**
     * Fire path (AlarmReceiver): transitions the reminder and returns the
     * delivery to present, or null when the alarm is stale/unknown.
     */
    suspend fun fire(id: Long, kind: AlarmKind, at: Long): FireDelivery? {
        val r = db.reminders().byId(id) ?: return null
        if (r.status != Status.ACTIVE) return null
        val now = System.currentTimeMillis()
        val occurrenceAt = r.effectiveAt()
        val late = now - occurrenceAt > LATE_THRESHOLD_MS

        if (r.isRecurring()) {
            // follow_tz (1.x setting): re-resolve the local time in the device zone.
            val zone = if (settings?.followTz != false) ZoneId.systemDefault()
            else runCatching { ZoneId.of(r.zoneId) }.getOrDefault(ZoneId.systemDefault())
            val next = NextOccurrence.next(
                recurrenceType = r.recurrenceType,
                interval = r.recurrenceInterval,
                daysOfWeekMask = r.daysOfWeekMask,
                dayOfMonth = r.dayOfMonth,
                localDate = LocalDate.parse(r.localDate),
                localTime = LocalTime.parse(r.localTime),
                zone = zone,
                after = Instant.ofEpochMilli(maxOf(now, occurrenceAt))
            )
            if (next != null) {
                val nextMs = next.toInstant().toEpochMilli()
                db.reminders().update(
                    r.copy(
                        triggerAt = nextMs,
                        localDate = next.toLocalDate().toString(),
                        localTime = next.toLocalTime().toString().substring(0, 5),
                        lastFiredAt = now, updatedAt = now, snoozeUntil = null, status = Status.ACTIVE
                    )
                )
                alarms.schedule(r.id, AlarmKind.MAIN, nextMs)
                logHistory(r.id, r.text, occurrenceAt, Outcome.DELIVERED, r.deliveryMode)
                return FireDelivery(r.copy(lastFiredAt = now), occurrenceAt, late)
            }
        }
        db.reminders().update(
            r.copy(status = Status.FIRED, lastFiredAt = now, updatedAt = now, snoozeUntil = null)
        )
        logHistory(r.id, r.text, occurrenceAt, Outcome.DELIVERED, r.deliveryMode)
        return FireDelivery(r.copy(status = Status.FIRED, lastFiredAt = now), occurrenceAt, late)
    }

    /** Re-arms every active alarm (boot, update, time change, manual). */
    suspend fun rearmAll() {
        abortStaleAndSchedule()
    }

    private suspend fun abortStaleAndSchedule() {
        val now = System.currentTimeMillis()
        for (r in db.reminders().activeOnce()) {
            alarms.cancel(r.id, AlarmKind.MAIN)
            alarms.cancel(r.id, AlarmKind.SNOOZE)
            val at = r.effectiveAt()
            val kind = if (r.snoozeUntil != null) AlarmKind.SNOOZE else AlarmKind.MAIN
            if (at > now) alarms.schedule(r.id, kind, at)
            else alarms.schedule(r.id, kind, now + 1000L) // overdue: fire (almost) now, marked late
        }
    }

    suspend fun importAll(items: List<ReminderEntity>): Int {
        var count = 0
        for (item in items) {
            val id = db.reminders().insert(item.copy(id = 0, updatedAt = System.currentTimeMillis()))
            count++
            if (item.status == Status.ACTIVE) {
                val at = item.effectiveAt()
                if (at > System.currentTimeMillis()) alarms.schedule(id, AlarmKind.MAIN, at)
            }
        }
        rearmAll()
        return count
    }

    suspend fun clearHistory() {
        db.history().deleteAll()
    }

    suspend fun deleteAllData() {
        for (r in db.reminders().activeOnce()) alarms.cancelAll(r.id)
        db.reminders().deleteAll()
        db.history().deleteAll()
    }

    private suspend fun logHistory(reminderId: Long, text: String, scheduledAt: Long, outcome: String, mode: String) {
        db.history().insert(
            HistoryEntity(
                reminderId = reminderId, text = text, scheduledAt = scheduledAt,
                eventAt = System.currentTimeMillis(), outcome = outcome, deliveryMode = mode
            )
        )
    }

    companion object { const val LATE_THRESHOLD_MS = 15 * 60_000L }
}
