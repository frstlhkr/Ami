package com.ami.assistant.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Delivery modes (kept compatible with the 1.x backup format). */
object Delivery {
    const val SPOKEN = "SPOKEN"
    const val CALL = "CALL"
    const val NOTIFICATION = "NOTIFICATION"
    fun normalize(v: String?): String = when (v?.uppercase()) {
        CALL -> CALL; SPOKEN -> SPOKEN; else -> NOTIFICATION
    }
}

object Recurrence {
    const val NONE = "NONE"
    const val DAILY = "DAILY"
    const val WEEKLY = "WEEKLY"
    const val MONTHLY = "MONTHLY"
    const val YEARLY = "YEARLY"
    fun normalize(v: String?): String = when (v?.uppercase()) {
        DAILY, WEEKLY, MONTHLY, YEARLY -> v.uppercase(); else -> NONE
    }
    fun isRecurring(v: String) = v != NONE
}

object Status {
    const val ACTIVE = "ACTIVE"
    const val FIRED = "FIRED"
    const val DONE = "DONE"
    const val CANCELLED = "CANCELLED"
    const val MISSED = "MISSED"
}

object Outcome {
    const val DELIVERED = "DELIVERED"
    const val DONE = "DONE"
    const val SNOOZED = "SNOOZED"
    const val CANCELLED = "CANCELLED"
    const val MISSED = "MISSED"
    const val DELETED = "DELETED"
    const val RESCHEDULED = "RESCHEDULED"
}

@Entity(
    tableName = "reminders",
    indices = [Index("status"), Index("triggerAt")]
)
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    /** Next occurrence, epoch millis. */
    val triggerAt: Long,
    val localDate: String,   // yyyy-MM-dd
    val localTime: String,   // HH:mm
    val zoneId: String,
    val recurrenceType: String = Recurrence.NONE,
    val recurrenceInterval: Int = 1,
    /** WEEKLY mask: Monday = bit0 … Sunday = bit6. */
    val daysOfWeekMask: Int = 0,
    val dayOfMonth: Int = 0,
    val deliveryMode: String = Delivery.NOTIFICATION,
    val status: String = Status.ACTIVE,
    val language: String = "fr",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null,
    val lastFiredAt: Long? = null,
    val snoozeUntil: Long? = null,
    val snoozeCount: Int = 0,
    /** Voice-memo file (filesDir/memos/*.m4a) played at delivery, if any. */
    val audioPath: String? = null
) {
    /** Effective next time (snooze wins over the scheduled trigger). */
    fun effectiveAt(): Long = snoozeUntil ?: triggerAt
    fun isRecurring(): Boolean = Recurrence.isRecurring(recurrenceType)
}

@Entity(
    tableName = "history",
    indices = [Index("reminderId"), Index("eventAt")]
)
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val reminderId: Long,
    val text: String,
    val scheduledAt: Long,
    val eventAt: Long,
    val outcome: String,
    val deliveryMode: String
)
