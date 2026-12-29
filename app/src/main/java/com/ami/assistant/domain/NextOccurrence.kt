package com.ami.assistant.domain

import com.ami.assistant.data.Recurrence
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZonedDateTime
import java.time.ZoneId

/**
 * Pure occurrence math (no Android dependency — fully unit-testable).
 * Mirrors the behaviour recovered from 1.x: monthly day clamped to the
 * month length, Feb 29 clamped to Feb 28 on non-leap years, weekly mask
 * Monday=bit0 … Sunday=bit6, DST resolved through the zone.
 */
object NextOccurrence {

    fun resolve(localDate: LocalDate, localTime: LocalTime, zone: ZoneId): ZonedDateTime =
        ZonedDateTime.of(localDate, localTime, zone)

    /**
     * Next occurrence strictly after [after] for a recurring reminder,
     * or null for one-shot / no future occurrence.
     */
    fun next(
        recurrenceType: String,
        interval: Int,
        daysOfWeekMask: Int,
        dayOfMonth: Int,
        localDate: LocalDate,
        localTime: LocalTime,
        zone: ZoneId,
        after: Instant
    ): ZonedDateTime? {
        val step = interval.coerceAtLeast(1)
        val afterZdt = after.atZone(zone)
        return when (Recurrence.normalize(recurrenceType)) {
            Recurrence.NONE -> null
            Recurrence.DAILY -> {
                var date = localDate
                var candidate = resolve(date, localTime, zone)
                var guard = 0
                while (!candidate.toInstant().isAfter(after) && guard < 3660) {
                    date = date.plusDays(step.toLong())
                    candidate = resolve(date, localTime, zone)
                    guard++
                }
                candidate.takeIf { it.toInstant().isAfter(after) }
            }
            Recurrence.WEEKLY -> nextWeekly(step, daysOfWeekMask, localDate, localTime, zone, afterZdt)
            Recurrence.MONTHLY -> {
                val dom = dayOfMonth.coerceIn(1, 31)
                var cursor = localDate.withDayOfMonth(1)
                var guard = 0
                while (guard < 480) {
                    val date = cursor.withDayOfMonth(minOf(dom, cursor.lengthOfMonth()))
                    val candidate = resolve(date, localTime, zone)
                    if (candidate.toInstant().isAfter(after)) return candidate
                    cursor = cursor.plusMonths(step.toLong())
                    guard++
                }
                null
            }
            Recurrence.YEARLY -> {
                var cursor = localDate
                var guard = 0
                while (guard < 200) {
                    val date = cursor.withDayOfMonth(minOf(cursor.dayOfMonth, cursor.lengthOfMonth()))
                    val candidate = resolve(date, localTime, zone)
                    if (candidate.toInstant().isAfter(after)) return candidate
                    cursor = cursor.plusYears(step.toLong())
                    guard++
                }
                null
            }
            else -> null
        }
    }

    private fun nextWeekly(
        interval: Int,
        mask: Int,
        anchor: LocalDate,
        time: LocalTime,
        zone: ZoneId,
        after: ZonedDateTime
    ): ZonedDateTime? {
        val days = mutableListOf<DayOfWeek>()
        for (d in DayOfWeek.values()) {
            if (mask and (1 shl (d.value - 1)) != 0) days.add(d)
        }
        if (days.isEmpty()) days.add(anchor.dayOfWeek)
        days.sortBy { it.value }

        // Monday of the anchor week
        var weekStart = anchor.minusDays((anchor.dayOfWeek.value - 1).toLong())
        var guard = 0
        while (guard < 520) {
            for (d in days) {
                val date = weekStart.plusDays((d.value - 1).toLong())
                val candidate = resolve(date, time, zone)
                if (candidate.isAfter(after)) return candidate
            }
            weekStart = weekStart.plusWeeks(interval.toLong())
            guard++
        }
        return null
    }
}
