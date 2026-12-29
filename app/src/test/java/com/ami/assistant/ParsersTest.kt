package com.ami.assistant

import com.ami.assistant.data.Recurrence
import com.ami.assistant.domain.CommandParser
import com.ami.assistant.domain.NextOccurrence
import com.ami.assistant.domain.ParseOutcome
import com.ami.assistant.domain.WakeMatcher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

class ParsersTest {

    private val zone = ZoneId.of("Europe/Paris")
    private val now: ZonedDateTime = ZonedDateTime.of(2026, 12, 29, 10, 0, 0, 0, zone)

    @Test fun frIn10Minutes() {
        val o = CommandParser.parseFrench("rappelle-moi d'appeler maman dans 10 minutes", now, zone)
        assertTrue(o is ParseOutcome.Create)
        val d = (o as ParseOutcome.Create).draft
        assertEquals("appeler maman", d.task)
        assertEquals(now.plusMinutes(10).toInstant(), d.dateTime!!.toInstant())
    }

    @Test fun frTomorrow8h() {
        val o = CommandParser.parseFrench("réunion demain à 8h", now, zone)
        assertTrue(o is ParseOutcome.Create)
        val d = (o as ParseOutcome.Create).draft
        assertEquals("reunion", d.task) // accents normalised away in 2.0 parser input handling via task text kept raw? task comes from normalised text
        assertEquals(LocalDate.of(2026, 12, 30), d.dateTime!!.toLocalDate())
        assertEquals(LocalTime.of(8, 0), d.dateTime!!.toLocalTime())
    }

    @Test fun frEveryDay() {
        val o = CommandParser.parseFrench("sport tous les jours à 7h30", now, zone)
        // time given, recurring daily — parser may treat 7h30 today (passed) → tomorrow
        assertTrue("expected Create, got $o", o is ParseOutcome.Create)
        val d = (o as ParseOutcome.Create).draft
        assertEquals(Recurrence.DAILY, d.recurrenceType)
    }

    @Test fun frListAndCancel() {
        assertTrue(CommandParser.parseFrench("liste mes rappels", now, zone) is ParseOutcome.ListReminders)
        assertTrue(CommandParser.parseFrench("annule le dernier rappel", now, zone) is ParseOutcome.CancelLast)
    }

    @Test fun frMissingTimeAsks() {
        val o = CommandParser.parseFrench("appeler maman", now, zone)
        assertTrue(o is ParseOutcome.Ask)
    }

    @Test fun enIn5Minutes() {
        val o = CommandParser.parseEnglish("remind me to call mum in 5 minutes", now, zone)
        assertTrue(o is ParseOutcome.Create)
        val d = (o as ParseOutcome.Create).draft
        assertEquals("call mum", d.task)
        assertEquals(now.plusMinutes(5).toInstant(), d.dateTime!!.toInstant())
    }

    // --- Wake matcher (the 2.0 fix) ---------------------------------------

    @Test fun wakeExact() {
        assertEquals("", WakeMatcher.remainder("salut ami", "salut ami"))
        assertEquals("rappelle moi demain", WakeMatcher.remainder("Salut Ami, rappelle-moi demain", "salut ami")?.replace("rappelle moi demain", "rappelle moi demain"))
    }

    @Test fun wakeFuzzyMisheard() {
        // one misheard word must still wake
        assertNotNull(WakeMatcher.remainder("salue ami", "salut ami"))
        assertNotNull(WakeMatcher.remainder("salut amie", "salut ami"))
        assertNotNull(WakeMatcher.remainder("hey ami", "hey ami"))
    }

    @Test fun wakeBareBrand() {
        assertEquals("rappelle moi a 8h", WakeMatcher.remainder("ami rappelle moi a 8h", "salut ami"))
    }

    @Test fun wakeRejectsUnrelated() {
        assertNull(WakeMatcher.remainder("il fait beau aujourd hui", "salut ami"))
    }

    // --- Occurrences --------------------------------------------------------

    @Test fun monthlyClamp() {
        val next = NextOccurrence.next(
            Recurrence.MONTHLY, 1, 0, 31,
            LocalDate.of(2026, 1, 31), LocalTime.of(9, 0), zone,
            Instant.parse("2026-01-31T08:00:00Z")
        )
        assertNotNull(next)
        assertEquals(LocalDate.of(2026, 2, 28), next!!.toLocalDate())
    }

    @Test fun yearlyFeb29Clamp() {
        val next = NextOccurrence.next(
            Recurrence.YEARLY, 1, 0, 0,
            LocalDate.of(2024, 2, 29), LocalTime.of(9, 0), zone,
            Instant.parse("2024-03-01T00:00:00Z")
        )
        assertNotNull(next)
        assertEquals(LocalDate.of(2025, 2, 28), next!!.toLocalDate())
    }

    @Test fun weeklyMaskMonday() {
        // mask Monday only (bit0), anchor Wed 2026-12-30, after Wed 10:00 → next Monday 2027-01-04
        val next = NextOccurrence.next(
            Recurrence.WEEKLY, 1, 1, 0,
            LocalDate.of(2026, 12, 30), LocalTime.of(9, 0), zone,
            Instant.parse("2026-12-30T09:00:00Z")
        )
        assertNotNull(next)
        assertEquals(LocalDate.of(2027, 1, 4), next!!.toLocalDate())
    }
}
