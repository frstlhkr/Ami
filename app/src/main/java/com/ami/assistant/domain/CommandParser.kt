package com.ami.assistant.domain

import com.ami.assistant.data.Delivery
import com.ami.assistant.data.Recurrence
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

data class Draft(
    val task: String = "",
    val dateTime: ZonedDateTime? = null,
    val recurrenceType: String = Recurrence.NONE,
    val recurrenceInterval: Int = 1,
    val daysOfWeekMask: Int = 0,
    val dayOfMonth: Int = 0,
    val deliveryMode: String? = null,
    val audioPath: String? = null
)

sealed interface ParseOutcome {
    /** A complete draft ready to create (or to confirm). */
    data class Create(val draft: Draft) : ParseOutcome
    /** Missing information — ask the user for [field] ("task" or "time"). */
    data class Ask(val field: String, val draft: Draft) : ParseOutcome
    object ListReminders : ParseOutcome
    object CancelLast : ParseOutcome
    object SnoozeLast : ParseOutcome
    object Help : ParseOutcome
    data class Error(val message: String) : ParseOutcome
}

object CommandParser {

    /** Default vague-period times (matin / après-midi / soir / nuit), as in 1.x. */
    val DEFAULT_PERIOD_TIMES: Map<String, LocalTime> = mapOf(
        "matin" to LocalTime.of(8, 0),
        "apresmidi" to LocalTime.of(14, 0),
        "soir" to LocalTime.of(20, 0),
        "nuit" to LocalTime.of(22, 0)
    )

    fun parse(
        rawInput: String,
        lang: String,
        now: ZonedDateTime,
        zone: ZoneId,
        periodTimes: Map<String, LocalTime> = DEFAULT_PERIOD_TIMES,
        usePeriodDefaults: Boolean = true
    ): ParseOutcome = when (lang) {
        "en" -> parseEnglish(rawInput, now, zone)
        "ar" -> parseArabic(rawInput, now, zone, periodTimes, usePeriodDefaults)
        else -> parseFrench(rawInput, now, zone, periodTimes, usePeriodDefaults)
    }

    // ------------------------------------------------------------------ FR

    private val frWeekdays = mapOf(
        "lundi" to 1, "mardi" to 2, "mercredi" to 3, "jeudi" to 4,
        "vendredi" to 5, "samedi" to 6, "dimanche" to 7
    )
    private val frMonths = mapOf(
        "janvier" to 1, "fevrier" to 2, "mars" to 3, "avril" to 4, "mai" to 5,
        "juin" to 6, "juillet" to 7, "aout" to 8, "septembre" to 9,
        "octobre" to 10, "novembre" to 11, "decembre" to 12
    )
    private val frNumbers = mapOf(
        "un" to 1, "une" to 1, "deux" to 2, "trois" to 3, "quatre" to 4, "cinq" to 5,
        "six" to 6, "sept" to 7, "huit" to 8, "neuf" to 9, "dix" to 10,
        "onze" to 11, "douze" to 12, "quinze" to 15, "vingt" to 20,
        "trente" to 30, "quarante" to 40, "cinquante" to 50, "juste" to 0
    )

    private fun frNumber(token: String): Int? {
        token.toIntOrNull()?.let { return it }
        return frNumbers[token]
    }

    fun parseFrench(
        rawInput: String,
        now: ZonedDateTime,
        zone: ZoneId,
        periodTimes: Map<String, LocalTime> = DEFAULT_PERIOD_TIMES,
        usePeriodDefaults: Boolean = true
    ): ParseOutcome {
        val input = TextNormalizer.normalize(rawInput)
        if (input.isBlank()) return ParseOutcome.Error("Je n'ai rien entendu.")
        val today = now.toLocalDate()

        // --- Intentions simples -------------------------------------------
        if (Regex("\\b(liste|affiche|montre|quels sont|vois) mes rappels\\b|\\bmes rappels\\b.*\\?").containsMatchIn(input) ||
            input in setOf("mes rappels", "liste des rappels")
        ) return ParseOutcome.ListReminders

        if (Regex("(annule|supprime|efface|retire).*(dernier|rappel)").containsMatchIn(input) &&
            !Regex("dernier rappel.*(a|à) ").containsMatchIn(input)
        ) return ParseOutcome.CancelLast

        if (Regex("^(snooze|reporte|repousse)").containsMatchIn(input)) return ParseOutcome.SnoozeLast

        if (input in setOf("aide", "help", "que sais tu faire", "que peux tu faire")) return ParseOutcome.Help

        // --- Mode de livraison --------------------------------------------
        var delivery: String? = null
        val deliveryStripped = stripDeliveryFr(input).also { delivery = it.second }
        var text = deliveryStripped.first

        // --- Récurrence -----------------------------------------------------
        var recurrenceType = Recurrence.NONE
        var interval = 1
        var mask = 0
        var dayOfMonth = 0
        var recurring = false

        Regex("tous les (\\d+|un|une|deux|trois) (jours|semaines|mois|ans|annees)").find(text)?.let { m ->
            val n = frNumber(m.groupValues[1]) ?: 1
            interval = n; recurring = true
            recurrenceType = when (m.groupValues[2]) {
                "jours" -> Recurrence.DAILY
                "semaines" -> Recurrence.WEEKLY
                "mois" -> Recurrence.MONTHLY
                else -> Recurrence.YEARLY
            }
            text = (text.removeRange(m.range)).trim()
        }
        if (!recurring) {
            when {
                Regex("\\btous les jours\\b|\\bchaque jour\\b|\\btous les matins\\b|\\btous les soirs\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.DAILY; recurring = true
                    text = Regex("\\btous les jours\\b|\\bchaque jour\\b|\\btous les matins\\b|\\btous les soirs\\b")
                        .replace(text, " ").trim()
                }
                Regex("\\btous les (lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche)s?\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.WEEKLY; recurring = true
                    val m = Regex("\\btous les (lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche)s?\\b").find(text)!!
                    val dow = frWeekdays[m.groupValues[1]] ?: 1
                    mask = 1 shl (dow - 1)
                    text = text.removeRange(m.range).trim()
                }
                Regex("\\btous les week ends?\\b|\\ble week end\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.WEEKLY; recurring = true
                    mask = (1 shl 5) or (1 shl 6)
                    text = Regex("\\btous les week ends?\\b|\\ble week end\\b").replace(text, " ").trim()
                }
                Regex("\\bchaque semaine\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.WEEKLY; recurring = true
                    text = text.replace("chaque semaine", " ").trim()
                }
                Regex("\\bchaque mois\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.MONTHLY; recurring = true
                    text = text.replace("chaque mois", " ").trim()
                }
                Regex("\\ble (\\d{1,2})(er)? de chaque mois\\b").containsMatchIn(text) -> {
                    val m = Regex("\\ble (\\d{1,2})(er)? de chaque mois\\b").find(text)!!
                    recurrenceType = Recurrence.MONTHLY; recurring = true
                    dayOfMonth = m.groupValues[1].toIntOrNull() ?: 1
                    text = text.removeRange(m.range).trim()
                }
                Regex("\\bchaque annee\\b|\\btous les ans\\b").containsMatchIn(text) -> {
                    recurrenceType = Recurrence.YEARLY; recurring = true
                    text = Regex("\\bchaque annee\\b|\\btous les ans\\b").replace(text, " ").trim()
                }
            }
        }

        // --- Date / heure ---------------------------------------------------
        var date: LocalDate? = null
        var time: LocalTime? = null
        var usedSpan: IntRange? = null

        // "dans une heure et demie" / "dans 2 heures et demie" / "dans 1h30"
        Regex("\\b(dans|d ici) (\\d+)\\s*h\\s*(\\d{2})\\b").find(text)?.let { m ->
            val mins = (m.groupValues[2].toIntOrNull() ?: 0) * 60 + (m.groupValues[3].toIntOrNull() ?: 0)
            return finishFr(text, m.range, now.plusMinutes(mins.toLong()), recurrenceType, interval, mask, dayOfMonth, delivery, now)
        }
        Regex("\\b(dans|d ici) (\\d+|un|une|deux|trois|quatre|cinq) heures? et demie\\b").find(text)?.let { m ->
            val n = frNumber(m.groupValues[2]) ?: 1
            return finishFr(text, m.range, now.plusMinutes(n * 60L + 30L), recurrenceType, interval, mask, dayOfMonth, delivery, now)
        }

        // "dans N minutes/heures/jours"
        Regex("\\b(dans|d ici|d'ici) (\\d+|un|une|deux|trois|quatre|cinq|six|sept|huit|neuf|dix|quinze|vingt|trente) ?(minutes?|heures?|jours?|semaines?)\\b")
            .find(text)?.let { m ->
            val n = frNumber(m.groupValues[2]) ?: 0
            val unit = m.groupValues[3]
            val instant = when {
                unit.startsWith("minute") -> now.plusMinutes(n.toLong())
                unit.startsWith("heure") -> now.plusHours(n.toLong())
                unit.startsWith("jour") -> now.plusDays(n.toLong())
                else -> now.plusWeeks(n.toLong())
            }
            return finishFr(text, m.range, instant, recurrenceType, interval, mask, dayOfMonth, delivery, now)
        }

        // "apres-demain" / "demain" / "aujourd'hui" (+ période)
        val periodTime = mapOf(
            "matin" to (periodTimes["matin"] ?: LocalTime.of(8, 0)),
            "apres midi" to (periodTimes["apresmidi"] ?: LocalTime.of(14, 0)),
            "soir" to (periodTimes["soir"] ?: LocalTime.of(20, 0)),
            "nuit" to (periodTimes["nuit"] ?: LocalTime.of(22, 0))
        )
        var explicitDate = false
        when {
            Regex("\\bapres demain\\b").containsMatchIn(text) -> {
                date = today.plusDays(2); explicitDate = true
                usedSpan = Regex("\\bapres demain\\b").find(text)!!.range
            }
            Regex("\\bdemain\\b").containsMatchIn(text) -> {
                date = today.plusDays(1); explicitDate = true
                usedSpan = Regex("\\bdemain\\b").find(text)!!.range
            }
            Regex("\\baujourd hui\\b|\\baujourd'hui\\b").containsMatchIn(text) -> {
                date = today; explicitDate = true
                usedSpan = Regex("\\baujourd hui\\b|\\baujourd'hui\\b").find(text)?.range
            }
            Regex("\\bce (matin|soir|soir|apres midi|apres-midi|apresmidi)\\b").containsMatchIn(text) -> {
                date = today; explicitDate = true
                usedSpan = Regex("\\bce (matin|soir|apres midi|apres-midi)\\b").find(text)!!.range
                if (usePeriodDefaults) periodTime[Regex("\\bce (matin|soir|apres midi|apres-midi)\\b").find(text)!!.groupValues[1]]?.let { time = it }
            }
            Regex("\\bcette nuit\\b").containsMatchIn(text) -> {
                date = today; explicitDate = true; if (usePeriodDefaults) time = periodTime["nuit"]
                usedSpan = Regex("\\bcette nuit\\b").find(text)!!.range
            }
            Regex("\\bce soir\\b").containsMatchIn(text) -> {
                date = today; explicitDate = true; if (usePeriodDefaults) time = periodTime["soir"]
                usedSpan = Regex("\\bce soir\\b").find(text)!!.range
            }
        }

        // "le 1er janvier" / "le 12 mars"
        if (!explicitDate) {
            Regex("\\ble (\\d{1,2})(er)? ([a-z]+)\\b").find(text)?.let { m ->
                val month = frMonths[m.groupValues[3]]
                val day = m.groupValues[1].toIntOrNull()
                if (month != null && day != null) {
                    var d = LocalDate.of(today.year, month, minOf(day, LocalDate.of(today.year, month, 1).lengthOfMonth()))
                    if (d.isBefore(today)) d = d.plusYears(1)
                    date = d; explicitDate = true; usedSpan = m.range
                }
            }
        }
        // "12/03"
        if (!explicitDate) {
            Regex("\\b(\\d{1,2})/(\\d{1,2})\\b").find(text)?.let { m ->
                val dnum = m.groupValues[1].toIntOrNull(); val mnum = m.groupValues[2].toIntOrNull()
                if (dnum in 1..31 && mnum in 1..12) {
                    var d = LocalDate.of(today.year, mnum!!, minOf(dnum!!, LocalDate.of(today.year, mnum, 1).lengthOfMonth()))
                    if (d.isBefore(today)) d = d.plusYears(1)
                    date = d; explicitDate = true; usedSpan = m.range
                }
            }
        }
        // Jour de semaine ("lundi", "mardi prochain"…) : prochain strictement après aujourd'hui
        if (!explicitDate) {
            for ((name, dowValue) in frWeekdays) {
                val m = Regex("\\b$name\\b").find(text)
                if (m != null) {
                    var d = today
                    var guard = 0
                    do {
                        d = d.plusDays(1); guard++
                    } while (d.dayOfWeek.value != dowValue && guard < 8)
                    date = d; explicitDate = true; usedSpan = m.range
                    if (recurrenceType == Recurrence.NONE) {
                        recurrenceType = Recurrence.WEEKLY; interval = 1
                        mask = 1 shl (dowValue - 1)
                        // A bare weekday ("lundi à 8h") is one-shot in 1.x semantics,
                        // but treating it weekly is wrong; keep one-shot:
                        recurrenceType = Recurrence.NONE; mask = 0
                    }
                    break
                }
            }
        }

        // Heure explicite : "14h30", "14h", "14:30", "à 8 heures", "midi", "minuit"
        val timeMatch = Regex("\\b(\\d{1,2})\\s*h\\s*(\\d{2})?\\b(?!\\s*(?:moins|et demie)\\b)|\\b(\\d{1,2}):(\\d{2})\\b|\\b(\\d{1,2})\\s*heures?(\\s*(\\d{2}))?\\b|\\b(midi|minuit)\\b|\\b(\\d{1,2})h moins le quart\\b|\\b(\\d{1,2})h et demie\\b|\\b(\\d{1,2})h moins (\\d{1,2})\\b")
            .find(text)
        if (timeMatch != null) {
            val g = timeMatch.groupValues
            when {
                g[9].isNotEmpty() -> time = LocalTime.of((g[9].toInt().coerceIn(0, 23) + 23) % 24, 45)
                g[10].isNotEmpty() -> time = LocalTime.of(g[10].toInt().coerceIn(0, 23), 30)
                g[11].isNotEmpty() -> time = LocalTime.of(g[11].toInt().coerceIn(0, 23), 0).minusMinutes(g[12].toLongOrNull() ?: 0)
                g[8] == "midi" -> time = LocalTime.NOON
                g[8] == "minuit" -> time = LocalTime.MIDNIGHT
                g[1].isNotEmpty() -> time = LocalTime.of(
                    g[1].toInt().coerceIn(0, 23),
                    (g[2].ifEmpty { "0" }).toInt().coerceIn(0, 59)
                )
                g[3].isNotEmpty() -> time = LocalTime.of(
                    g[3].toInt().coerceIn(0, 23), g[4].toInt().coerceIn(0, 59)
                )
                g[5].isNotEmpty() -> time = LocalTime.of(
                    g[5].toInt().coerceIn(0, 23),
                    (g[7].ifEmpty { "0" }).toInt().coerceIn(0, 59)
                )
            }
            if (usedSpan == null) usedSpan = timeMatch.range
            else if (timeMatch.range.first > (usedSpan?.last ?: -1)) {
                // widen removal span over both pieces by keeping them separate via task cleanup below
            }
        }
        // Période vague sans date ("ce matin" déjà géré) : "ce soir à 20h" couvert ci-dessus.
        if (time == null && date == null && Regex("\\bce soir\\b").containsMatchIn(text)) {
            date = today; if (usePeriodDefaults) time = periodTime["soir"]
        }
        if (time == null && date != null && periodTime.isEmpty()) {
            // date sans heure -> défaut 9h00 (sera précisé si l'utilisateur veut autre chose)
            time = LocalTime.of(9, 0)
        }

        var taskText = text
        val spans = listOfNotNull(usedSpan, timeMatch?.range).distinct()
            .sortedByDescending { it.first }
        for (span in spans) {
            taskText = removeSpan(taskText, span)
        }
        taskText = cleanTaskFr(taskText)

        val finalDate = date ?: today
        val finalTime = time
        if (finalTime == null) {
            return if (taskText.isBlank()) ParseOutcome.Ask("task", Draft(recurrenceType = recurrenceType))
            else ParseOutcome.Ask("time", Draft(task = taskText, recurrenceType = recurrenceType, recurrenceInterval = interval, daysOfWeekMask = mask, dayOfMonth = dayOfMonth, deliveryMode = delivery))
        }
        var zdt = ZonedDateTime.of(finalDate, finalTime, zone)
        if (!explicitDate && date == null && !zdt.isAfter(now)) {
            zdt = zdt.plusDays(1)
        }
        if (taskText.isBlank()) {
            return ParseOutcome.Ask("task", Draft(dateTime = zdt, recurrenceType = recurrenceType, recurrenceInterval = interval, daysOfWeekMask = mask, dayOfMonth = dayOfMonth, deliveryMode = delivery))
        }
        val draft = Draft(
            task = taskText, dateTime = zdt, recurrenceType = recurrenceType,
            recurrenceInterval = interval, daysOfWeekMask = mask,
            dayOfMonth = dayOfMonth, deliveryMode = delivery
        )
        return ParseOutcome.Create(draft)
    }

    private fun finishFr(
        fullText: String, span: IntRange, instant: ZonedDateTime,
        recurrenceType: String, interval: Int, mask: Int, dayOfMonth: Int,
        delivery: String?, now: ZonedDateTime
    ): ParseOutcome {
        var rest = (fullText.substring(0, span.first) + " " + fullText.substring(span.last + 1)).trim()
        rest = stripDeliveryFr(rest).first
        val task = cleanTaskFr(rest)
        if (task.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = instant, recurrenceType = recurrenceType, recurrenceInterval = interval, daysOfWeekMask = mask, dayOfMonth = dayOfMonth, deliveryMode = delivery))
        return ParseOutcome.Create(
            Draft(task, instant, recurrenceType, interval, mask, dayOfMonth, delivery)
        )
    }

    private fun stripDeliveryFr(input: String): Pair<String, String?> {
        val normalized = input
        val rules = listOf(
            Regex("\\b(par un appel|par appel|en appel|appelle moi|appele moi)\\b") to Delivery.CALL,
            Regex("\\b(dis le moi|dis le|a voix haute|en vocal|en audio|lis le moi)\\b") to Delivery.SPOKEN,
            Regex("\\b(par notification|en notification|juste une notification|une simple notification)\\b") to Delivery.NOTIFICATION
        )
        for ((re, mode) in rules) {
            if (re.containsMatchIn(normalized)) return normalized.replace(re, " ").trim() to mode
        }
        return normalized to null
    }

    private fun removeSpan(s: String, span: IntRange): String {
        if (span.isEmpty() || span.first < 0 || span.last >= s.length) return s
        return (s.substring(0, span.first) + " " + s.substring(span.last + 1))
            .replace(Regex("\\s+"), " ").trim()
    }

    private fun cleanTaskFr(s: String): String {
        var t = s.trim()
        val prefixes = listOf(
            "rappelle moi de", "rappelle moi", "me rappeler de", "me rappeler",
            "ajoute un rappel pour", "ajoute un rappel", "cree un rappel pour", "cree un rappel",
            "dis moi de", "dis moi", "n oublie pas de", "n oublie pas",
            "il faut que je", "je dois", "pense a", "pense a me rappeler de"
        )
        for (p in prefixes) {
            if (t.startsWith(p)) { t = t.removePrefix(p).trim(); break }
        }
        // « rappelle-moi d'appeler … » → le « d' » a été normalisé en « d »
        if (t.startsWith("d ")) t = t.removePrefix("d ").trim()
        t = t.removePrefix("de ").trim().removePrefix("que ").trim()
        if (t.startsWith("d ")) t = t.removePrefix("d ").trim()
        // Retire les prépositions orphelines laissées par l'extraction date/heure (« … demain à 8h »)
        t = t.replace(Regex("\\s+(a|au|aux|le|la|les|en|pour)$"), "").trim()
        t = t.replace(Regex("^(a|au|le|la)\\s+"), "").trim()
        t = t.trim(' ', '.', ',', '!')
        return t.replace(Regex("\\s+"), " ").trim()
    }

    // ------------------------------------------------------------------ EN (basique)

    fun parseEnglish(rawInput: String, now: ZonedDateTime, zone: ZoneId): ParseOutcome {
        val input = TextNormalizer.normalize(rawInput)
        if (input.isBlank()) return ParseOutcome.Error("I didn't hear anything.")
        val today = now.toLocalDate()

        if (Regex("\\b(list|show) (my )?reminders\\b").containsMatchIn(input)) return ParseOutcome.ListReminders
        if (Regex("\\b(cancel|delete|remove) (my )?(last|the last) reminder\\b").containsMatchIn(input)) return ParseOutcome.CancelLast
        if (Regex("^snooze\\b").containsMatchIn(input)) return ParseOutcome.SnoozeLast
        if (input in setOf("help", "what can you do")) return ParseOutcome.Help

        var delivery: String? = null
        var text = input
        Regex("\\b(call me|by call|as a call)\\b").find(text)?.let { delivery = Delivery.CALL; text = text.removeRange(it.range).trim() }
        Regex("\\b(say it|read it aloud|voice)\\b").find(text)?.let { delivery = Delivery.SPOKEN; text = text.removeRange(it.range).trim() }
        Regex("\\b(just a notification|by notification)\\b").find(text)?.let { delivery = Delivery.NOTIFICATION; text = text.removeRange(it.range).trim() }

        var recurrenceType = Recurrence.NONE
        var interval = 1
        var mask = 0
        Regex("\\bevery (\\d+) (days?|weeks?|months?|years?)\\b").find(text)?.let { m ->
            interval = m.groupValues[1].toIntOrNull() ?: 1
            recurrenceType = when {
                m.groupValues[2].startsWith("day") -> Recurrence.DAILY
                m.groupValues[2].startsWith("week") -> Recurrence.WEEKLY
                m.groupValues[2].startsWith("month") -> Recurrence.MONTHLY
                else -> Recurrence.YEARLY
            }
            text = text.removeRange(m.range).trim()
        }
        if (recurrenceType == Recurrence.NONE) {
            when {
                Regex("\\bevery day\\b").containsMatchIn(text) -> { recurrenceType = Recurrence.DAILY; text = text.replace("every day", " ").trim() }
                Regex("\\bevery week\\b").containsMatchIn(text) -> { recurrenceType = Recurrence.WEEKLY; text = text.replace("every week", " ").trim() }
                Regex("\\bevery month\\b").containsMatchIn(text) -> { recurrenceType = Recurrence.MONTHLY; text = text.replace("every month", " ").trim() }
                Regex("\\bevery year\\b").containsMatchIn(text) -> { recurrenceType = Recurrence.YEARLY; text = text.replace("every year", " ").trim() }
            }
        }

        Regex("\\bin (?:an|1) hour and a half\\b").find(text)?.let { m ->
            val instant = now.plusMinutes(90)
            var rest = (text.substring(0, m.range.first) + " " + text.substring(m.range.last + 1)).trim()
            rest = cleanTaskEn(rest)
            if (rest.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = instant, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
            return ParseOutcome.Create(Draft(rest, instant, recurrenceType, interval, mask, 0, delivery))
        }

        Regex("\\bin (\\d+) (minutes?|hours?|days?|weeks?)\\b").find(text)?.let { m ->
            val n = m.groupValues[1].toIntOrNull() ?: 0
            val instant = when {
                m.groupValues[2].startsWith("minute") -> now.plusMinutes(n.toLong())
                m.groupValues[2].startsWith("hour") -> now.plusHours(n.toLong())
                m.groupValues[2].startsWith("day") -> now.plusDays(n.toLong())
                else -> now.plusWeeks(n.toLong())
            }
            var rest = (text.substring(0, m.range.first) + " " + text.substring(m.range.last + 1)).trim()
            rest = cleanTaskEn(rest)
            if (rest.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = instant, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
            return ParseOutcome.Create(Draft(rest, instant, recurrenceType, interval, mask, 0, delivery))
        }

        var date: LocalDate? = null
        var time: LocalTime? = null
        var span: IntRange? = null
        when {
            Regex("\\bday after tomorrow\\b").containsMatchIn(text) -> { date = today.plusDays(2); span = Regex("\\bday after tomorrow\\b").find(text)!!.range }
            Regex("\\btomorrow\\b").containsMatchIn(text) -> { date = today.plusDays(1); span = Regex("\\btomorrow\\b").find(text)!!.range }
            Regex("\\btonight\\b").containsMatchIn(text) -> { date = today; time = LocalTime.of(20, 0); span = Regex("\\btonight\\b").find(text)!!.range }
            Regex("\\bthis morning\\b").containsMatchIn(text) -> { date = today; time = LocalTime.of(8, 0); span = Regex("\\bthis morning\\b").find(text)!!.range }
            Regex("\\bthis evening\\b").containsMatchIn(text) -> { date = today; time = LocalTime.of(19, 0); span = Regex("\\bthis evening\\b").find(text)!!.range }
            Regex("\\btoday\\b").containsMatchIn(text) -> { date = today; span = Regex("\\btoday\\b").find(text)!!.range }
        }
        val timeMatch = Regex("\\bat (\\d{1,2})(?::(\\d{2}))?\\s*(am|pm)?\\b|\\b(\\d{1,2}):(\\d{2})\\b|\\bnoon\\b|\\bmidnight\\b").find(text)
        if (timeMatch != null) {
            val g = timeMatch.groupValues
            time = when {
                "noon" in timeMatch.value -> LocalTime.NOON
                "midnight" in timeMatch.value -> LocalTime.MIDNIGHT
                g[1].isNotEmpty() -> {
                    var h = g[1].toInt().coerceIn(0, 23); val min = (g[2].ifEmpty { "0" }).toInt().coerceIn(0, 59)
                    if (g[3] == "pm" && h < 12) h += 12
                    if (g[3] == "am" && h == 12) h = 0
                    LocalTime.of(h, min)
                }
                else -> LocalTime.of(g[4].toInt().coerceIn(0, 23), g[5].toInt().coerceIn(0, 59))
            }
            if (span == null) span = timeMatch.range
        }
        if (date == null && time != null) date = today
        if (time == null && date != null) time = LocalTime.of(9, 0)

        var taskText = text
        span?.let { taskText = (taskText.substring(0, it.first) + " " + taskText.substring(it.last + 1)).trim() }
        timeMatch?.let { if (span != it.range) taskText = taskText.replace(it.value, " ").trim() }
        taskText = cleanTaskEn(taskText)

        if (time == null) {
            return if (taskText.isBlank()) ParseOutcome.Ask("task", Draft(recurrenceType = recurrenceType))
            else ParseOutcome.Ask("time", Draft(task = taskText, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
        }
        var zdt = ZonedDateTime.of(date ?: today, time, zone)
        if (date == null && !zdt.isAfter(now)) zdt = zdt.plusDays(1)
        if (taskText.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = zdt, recurrenceType = recurrenceType, recurrenceInterval = interval, daysOfWeekMask = mask, deliveryMode = delivery))
        return ParseOutcome.Create(Draft(taskText, zdt, recurrenceType, interval, mask, 0, delivery))
    }

    private fun cleanTaskEn(s: String): String {
        var t = s.trim()
        val prefixes = listOf(
            "remind me to", "remind me", "add a reminder to", "add a reminder for", "create a reminder to",
            "create a reminder for", "add a reminder", "create a reminder", "don't forget to", "do not forget to"
        )
        for (p in prefixes) if (t.startsWith(p)) { t = t.removePrefix(p).trim(); break }
        return t.trim(' ', '.', ',', '!').replace(Regex("\\s+"), " ").trim()
    }

    // ------------------------------------------------------------------ AR (basique)

    fun parseArabic(
        rawInput: String,
        now: ZonedDateTime,
        zone: ZoneId,
        periodTimes: Map<String, LocalTime> = DEFAULT_PERIOD_TIMES,
        usePeriodDefaults: Boolean = true
    ): ParseOutcome {
        val input = TextNormalizer.normalize(rawInput)
        if (input.isBlank()) return ParseOutcome.Error("لم أسمع شيئا.")
        val today = now.toLocalDate()

        if (input.contains("قائمه") || input.contains("اعرض تذكيراتي") || input == "تذكيراتي") return ParseOutcome.ListReminders
        if (Regex("(احذف|الغي|الغ).*(اخر|الأخير|الاخير)").containsMatchIn(input)) return ParseOutcome.CancelLast
        if (Regex("^اجل").containsMatchIn(input)) return ParseOutcome.SnoozeLast
        if (input in setOf("مساعده", "ماذا تستطيع")) return ParseOutcome.Help

        var delivery: String? = null
        var text = input
        if (text.contains("اتصل") || text.contains("مكالمه")) { delivery = Delivery.CALL; text = text.replace("اتصل بي", " ").replace("مكالمه", " ") }
        if (text.contains("اشعار")) { delivery = Delivery.NOTIFICATION; text = text.replace("اشعار", " ") }

        var recurrenceType = Recurrence.NONE
        var interval = 1
        var mask = 0
        Regex("كل (\\d+) (ايام|اسابيع|شهور|سنوات|يوم|اسبوع)").find(text)?.let { m ->
            interval = m.groupValues[1].toIntOrNull() ?: 1
            recurrenceType = when (m.groupValues[2]) {
                "ايام", "يوم" -> Recurrence.DAILY
                "اسابيع", "اسبوع" -> Recurrence.WEEKLY
                "شهور" -> Recurrence.MONTHLY
                else -> Recurrence.YEARLY
            }
            text = text.removeRange(m.range).trim()
        }
        if (recurrenceType == Recurrence.NONE) {
            when {
                text.contains("كل يوم") -> { recurrenceType = Recurrence.DAILY; text = text.replace("كل يوم", " ") }
                text.contains("كل اسبوع") -> { recurrenceType = Recurrence.WEEKLY; text = text.replace("كل اسبوع", " ") }
                text.contains("كل شهر") -> { recurrenceType = Recurrence.MONTHLY; text = text.replace("كل شهر", " ") }
                text.contains("كل سنه") -> { recurrenceType = Recurrence.YEARLY; text = text.replace("كل سنه", " ") }
            }
        }

        // Relatifs : بعد ساعة ونصف / بعد N دقائق…
        Regex("بعد ساعه ونصف").find(text)?.let { m ->
            var rest = (text.substring(0, m.range.first) + " " + text.substring(m.range.last + 1)).trim()
            rest = cleanTaskAr(rest)
            val instant = now.plusMinutes(90)
            if (rest.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = instant, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
            return ParseOutcome.Create(Draft(rest, instant, recurrenceType, interval, mask, 0, delivery))
        }
        Regex("بعد (\\d+) (دقيقه|دقائق|دقايق|ساعه|ساعات|يوم|ايام|اسبوع|اسابيع)").find(text)?.let { m ->
            val n = m.groupValues[1].toIntOrNull() ?: 0
            val instant = when (m.groupValues[2]) {
                "دقيقه", "دقائق", "دقايق" -> now.plusMinutes(n.toLong())
                "ساعه", "ساعات" -> now.plusHours(n.toLong())
                "يوم", "ايام" -> now.plusDays(n.toLong())
                else -> now.plusWeeks(n.toLong())
            }
            var rest = (text.substring(0, m.range.first) + " " + text.substring(m.range.last + 1)).trim()
            rest = cleanTaskAr(rest)
            if (rest.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = instant, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
            return ParseOutcome.Create(Draft(rest, instant, recurrenceType, interval, mask, 0, delivery))
        }

        var date: LocalDate? = null
        var time: LocalTime? = null
        var span: IntRange? = null
        val eveningT = periodTimes["soir"] ?: LocalTime.of(20, 0)
        val morningT = periodTimes["matin"] ?: LocalTime.of(8, 0)
        when {
            Regex("بعد غد").containsMatchIn(text) -> { date = today.plusDays(2); span = Regex("بعد غد").find(text)!!.range }
            text.contains("غدا") -> { date = today.plusDays(1); span = Regex("غدا").find(text)!!.range }
            text.contains("الليله") -> { date = today; if (usePeriodDefaults) time = eveningT; span = Regex("الليله").find(text)!!.range }
            text.contains("صباحا") && !text.contains("غدا") -> { date = today; if (usePeriodDefaults) time = morningT; span = Regex("صباحا").find(text)!!.range }
            text.contains("مساء") && !text.contains("غدا") -> { date = today; if (usePeriodDefaults) time = eveningT; span = Regex("مساء").find(text)!!.range }
            text.contains("اليوم") -> { date = today; span = Regex("اليوم").find(text)!!.range }
        }
        // Jour de semaine arabe → prochain
        if (date == null) {
            val daysAr = mapOf("الاثنين" to 1, "الثلاثاء" to 2, "الاربعاء" to 3, "الخميس" to 4, "الجمعه" to 5, "السبت" to 6, "الاحد" to 7)
            for ((name, dow) in daysAr) {
                val m = Regex(name).find(text)
                if (m != null) {
                    var d = today; var guard = 0
                    do { d = d.plusDays(1); guard++ } while (d.dayOfWeek.value != dow && guard < 8)
                    date = d; span = m.range; break
                }
            }
        }
        // Heure : الساعة 8 / 8:30 / 8 مساء
        val timeMatch = Regex("الساعه (\\d{1,2})(?::(\\d{2}))?|(\\d{1,2}):(\\d{2})|(\\d{1,2}) (صباحا|مساء)").find(text)
        if (timeMatch != null) {
            val g = timeMatch.groupValues
            val hourRaw = when {
                g[1].isNotEmpty() -> g[1].toInt()
                g[3].isNotEmpty() -> g[3].toInt()
                else -> g[5].toIntOrNull() ?: 9
            }
            val minute = when {
                g[2].isNotEmpty() -> g[2].toInt()
                g[4].isNotEmpty() -> g[4].toInt()
                else -> 0
            }
            var h = hourRaw.coerceIn(0, 23)
            val periodWord = g[6]
            if (periodWord == "مساء" && h in 1..11) h += 12
            if (periodWord == "صباحا" && h == 12) h = 0
            time = LocalTime.of(h, minute.coerceIn(0, 59))
            if (span == null) span = timeMatch.range
        }
        if (date == null && time != null) date = today
        if (time == null && date != null) time = LocalTime.of(9, 0)

        var taskText = text
        val spans = listOfNotNull(span, timeMatch?.range).distinct().sortedByDescending { it.first }
        for (sp in spans) taskText = removeSpan(taskText, sp)
        taskText = cleanTaskAr(taskText)

        if (time == null) {
            return if (taskText.isBlank()) ParseOutcome.Ask("task", Draft(recurrenceType = recurrenceType))
            else ParseOutcome.Ask("time", Draft(task = taskText, recurrenceType = recurrenceType, recurrenceInterval = interval, deliveryMode = delivery))
        }
        var zdt = ZonedDateTime.of(date ?: today, time, zone)
        if (span == null || date == null) {
            if (!zdt.isAfter(now)) zdt = zdt.plusDays(1)
        }
        if (taskText.isBlank()) return ParseOutcome.Ask("task", Draft(dateTime = zdt, recurrenceType = recurrenceType, recurrenceInterval = interval, daysOfWeekMask = mask, deliveryMode = delivery))
        return ParseOutcome.Create(Draft(taskText, zdt, recurrenceType, interval, mask, 0, delivery))
    }

    private fun cleanTaskAr(s: String): String {
        var t = s.trim()
        val prefixes = listOf("ذكرني ب", "ذكرني", "اضف تذكيرا ب", "اضف تذكيرا", "اضف لي تذكيرا", "لا تنس ان", "لا تنس")
        for (p in prefixes) if (t.startsWith(p)) { t = t.removePrefix(p).trim(); break }
        if (t.startsWith("ب")) t = t.removePrefix("ب").trim()
        return t.trim(' ', '.', ',', '!').replace(Regex("\\s+"), " ").trim()
    }

}
