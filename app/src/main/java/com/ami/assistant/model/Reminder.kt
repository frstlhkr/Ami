package com.ami.assistant.model

import kotlinx.serialization.Serializable

@Serializable
data class Reminder(
    val id: Long = -1,
    val text: String,
    val triggerAt: Long,
    val localDate: String,
    val localTime: String,
    val zoneId: String,
    val fixedInstant: Boolean,
    val recurrenceType: String,
    val recurrenceInterval: Int,
    val daysOfWeekMask: Int,
    val dayOfMonth: Int,
    val deliveryMode: String,
    val status: String,
    val language: String,
    val createdAt: Long,
    val updatedAt: Long,
    val completedAt: Long? = null,
    val lastFiredAt: Long? = null,
    val snoozeUntil: Long? = null,
    val snoozeCount: Int = 0,
    val audioPath: String? = null,
    val deliveryType: String = "SPOKEN",
    val isDone: Boolean = false
)
