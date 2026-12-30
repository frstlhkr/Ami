package com.ami.assistant.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Snooze
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.ami.assistant.data.Delivery
import com.ami.assistant.data.Outcome
import com.ami.assistant.ui.theme.Amber
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Mint
import com.ami.assistant.ui.theme.RoseDanger
import com.ami.assistant.ui.theme.Violet
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

fun deliveryLabel(mode: String): String = when (mode) {
    Delivery.CALL -> t("Appel")
    Delivery.SPOKEN -> t("Voix")
    else -> t("Notification")
}

fun deliveryIcon(mode: String): ImageVector = when (mode) {
    Delivery.CALL -> Icons.Rounded.Call
    Delivery.SPOKEN -> Icons.Rounded.VolumeUp
    else -> Icons.Rounded.Notifications
}

fun outcomeLabel(o: String): String = when (o) {
    Outcome.DELIVERED -> t("Livré")
    Outcome.DONE -> t("Terminé")
    Outcome.SNOOZED -> t("Reporté")
    Outcome.CANCELLED -> t("Annulé")
    Outcome.MISSED -> t("Manqué")
    Outcome.DELETED -> t("Supprimé")
    Outcome.RESCHEDULED -> t("Programmé")
    else -> o
}

@Composable
fun outcomeColor(o: String): Color = when (o) {
    Outcome.DONE, Outcome.DELIVERED -> Mint
    Outcome.SNOOZED, Outcome.RESCHEDULED -> MaterialTheme.colorScheme.primary
    Outcome.MISSED, Outcome.CANCELLED, Outcome.DELETED -> RoseDanger
    else -> MaterialTheme.colorScheme.outline
}

fun outcomeIcon(o: String): ImageVector = when (o) {
    Outcome.DONE -> Icons.Rounded.CheckCircle
    Outcome.SNOOZED -> Icons.Rounded.Snooze
    Outcome.CANCELLED -> Icons.Rounded.Cancel
    Outcome.DELETED -> Icons.Rounded.Delete
    Outcome.DELIVERED -> Icons.Rounded.NotificationsActive
    Outcome.RESCHEDULED -> Icons.Rounded.RestartAlt
    else -> Icons.Rounded.History
}

fun formatEpoch(ms: Long): String {
    val z = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault())
    return "%s %02d:%02d".format(z.toLocalDate().toString(), z.hour, z.minute)
}

fun dayLabel(date: LocalDate): String {
    val today = LocalDate.now()
    return when (date) {
        today -> t("Aujourd'hui")
        today.plusDays(1) -> t("Demain")
        today.minusDays(1) -> t("Hier")
        else -> longDate(date)
    }
}

fun longDate(date: LocalDate): String {
    val s = date.format(DateTimeFormatter.ofPattern("EEEE d MMMM", Locale.FRENCH))
    return s.replaceFirstChar { it.titlecase(Locale.FRENCH) }
}

fun shortDate(date: LocalDate): String =
    date.format(DateTimeFormatter.ofPattern("d MMM", Locale.FRENCH))

fun dayOfMonth(date: LocalDate): String =
    date.format(DateTimeFormatter.ofPattern("EEEE d MMMM", Locale.FRENCH)).replaceFirstChar { it.titlecase(Locale.FRENCH) }

fun weekdayShort(day: DayOfWeek): String = when (day) {
    DayOfWeek.MONDAY -> "L"
    DayOfWeek.TUESDAY -> "M"
    DayOfWeek.WEDNESDAY -> "M"
    DayOfWeek.THURSDAY -> "J"
    DayOfWeek.FRIDAY -> "V"
    DayOfWeek.SATURDAY -> "S"
    DayOfWeek.SUNDAY -> "D"
}

/** Accent color used to encode the delivery mode across the UI. */
fun deliveryTint(mode: String): Color = when (mode) {
    Delivery.CALL -> Coral
    Delivery.SPOKEN -> Violet
    else -> Mint
}

@Suppress("unused")
val AmberTint: Color = Amber
