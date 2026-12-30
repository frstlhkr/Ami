package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
import com.ami.assistant.ui.components.tf
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Snooze
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ami.assistant.data.Delivery
import com.ami.assistant.data.Recurrence
import com.ami.assistant.data.ReminderEntity
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.components.AmiCard
import com.ami.assistant.ui.components.EmptyState
import com.ami.assistant.ui.components.GroupLabel
import com.ami.assistant.ui.components.IconBadge
import com.ami.assistant.ui.components.PillChip
import com.ami.assistant.ui.components.PrimaryButton
import com.ami.assistant.ui.components.dayLabel
import com.ami.assistant.ui.components.deliveryIcon
import com.ami.assistant.ui.components.deliveryLabel
import com.ami.assistant.ui.components.deliveryTint
import com.ami.assistant.ui.components.shortDate
import com.ami.assistant.ui.components.weekdayShort
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Mint
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset

@Composable
fun RemindersScreen(vm: MainViewModel) {
    val active by vm.activeReminders.collectAsState()
    val fired by vm.firedReminders.collectAsState()
    var filter by remember { mutableStateOf("all") }
    var query by remember { mutableStateOf("") }
    var adding by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<ReminderEntity?>(null) }

    val today = LocalDate.now()
    fun matches(r: ReminderEntity): Boolean {
        if (query.isNotBlank() && !r.text.lowercase().contains(query.trim().lowercase())) return false
        return when (filter) {
            "today" -> vm.InstantZoned(r).toLocalDate() == today
            "recurring" -> r.isRecurring()
            "memo" -> !r.audioPath.isNullOrBlank()
            else -> true
        }
    }
    val shown = active.filter { matches(it) }
    val groups = shown.groupBy { vm.InstantZoned(it).toLocalDate() }.toList().sortedBy { it.first }
    val showFired = fired.isNotEmpty() && query.isBlank() && (filter == "all" || filter == "today")

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().statusBarsPadding()) {
            // Header
            Row(
                Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(t("Rappels"), style = MaterialTheme.typography.headlineMedium)
                    Text(
                        tf("${active.size} à venir · ${fired.size} à traiter", "${active.size} upcoming · ${fired.size} to handle", "${active.size} قادمة · ${fired.size} للمعالجة"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    onClick = { adding = true },
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Row(
                        Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(t("Nouveau"), style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Search
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                placeholder = { Text(t("Rechercher un rappel"), style = MaterialTheme.typography.bodyMedium) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant) },
                trailingIcon = if (query.isNotEmpty()) {
                    {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = t("Effacer la recherche"))
                        }
                    }
                } else null,
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )

            Spacer(Modifier.height(10.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item { PillChip(t("Tous"), filter == "all", onClick = { filter = "all" }) }
                item { PillChip(t("Aujourd'hui"), filter == "today", onClick = { filter = "today" }) }
                item { PillChip(t("Récurrents"), filter == "recurring", onClick = { filter = "recurring" }) }
                item { PillChip(t("Mémos"), filter == "memo", onClick = { filter = "memo" }) }
            }

            LazyColumn(
                Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (showFired) {
                    item(key = "fired-header", contentType = "header") {
                        GroupLabel(tf("À traiter · ${fired.size}", "To handle · ${fired.size}", "للمعالجة · ${fired.size}"))
                    }
                    items(fired, key = { "fired-${it.id}" }, contentType = { "fired" }) { r ->
                        AttentionCard(vm, r)
                    }
                    item(key = "fired-spacer") { Spacer(Modifier.height(4.dp)) }
                }
                if (groups.isEmpty() && !showFired) {
                    item(key = "empty", contentType = "empty") {
                        CardEmpty(
                            filtered = query.isNotBlank() || filter != "all",
                            onCreate = { adding = true }
                        )
                    }
                }
                groups.forEach { (date, list) ->
                    item(key = "h-$date", contentType = "header") {
                        GroupLabel("${dayLabel(date)} · ${list.size}")
                    }
                    items(list, key = { it.id }, contentType = { "active" }) { r ->
                        ActiveReminderCard(vm, r, onClick = { editing = r })
                    }
                }
            }
        }
    }

    if (adding) {
        ReminderEditorSheet(
            vm = vm,
            initial = null,
            onDismiss = { adding = false },
            onSave = { text, date, time, rec, delivery, interval, mask, dom, audioPath ->
                vm.addManual(text, date, time, rec, delivery, interval, mask, dom, audioPath)
                adding = false
            }
        )
    }
    editing?.let { orig ->
        ReminderEditorSheet(
            vm = vm,
            initial = orig,
            onDismiss = { editing = null },
            onSave = { text, date, time, rec, delivery, interval, mask, dom, audioPath ->
                vm.saveEdited(orig, text, date, time, rec, interval, mask, dom, delivery)
                editing = null
            }
        )
    }
}

@Composable
private fun CardEmpty(filtered: Boolean, onCreate: () -> Unit) {
    AmiCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp)) {
        EmptyState(
            icon = Icons.Rounded.Notifications,
            title = if (filtered) t("Aucun rappel ici") else t("Aucun rappel pour l'instant"),
            message = if (filtered) t("Modifiez votre recherche ou vos filtres.")
            else t("Touchez « Nouveau » ou demandez à Ami : « dans 10 minutes, appeler maman »."),
            actionLabel = if (filtered) null else t("Créer un rappel"),
            onAction = if (filtered) null else onCreate
        )
    }
}

// ---------------------------------------------------------------------------
// Reminder cards
// ---------------------------------------------------------------------------

@Composable
private fun ActiveReminderCard(vm: MainViewModel, r: ReminderEntity, onClick: () -> Unit) {
    val z = vm.InstantZoned(r)
    val today = LocalDate.now()
    val day = when (z.toLocalDate()) {
        today -> t("auj.")
        today.plusDays(1) -> t("demain")
        else -> shortDate(z.toLocalDate())
    }
    AmiCard(Modifier.fillMaxWidth(), onClick = onClick, shape = RoundedCornerShape(24.dp)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.width(60.dp)) {
                Text(
                    "%02d:%02d".format(z.hour, z.minute),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    if (r.snoozeUntil != null) tf("$day · reporté", "$day · snoozed", "$day · مؤجّل") else day,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (r.snoozeUntil != null) Coral else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(r.text, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        deliveryIcon(r.deliveryMode),
                        contentDescription = null,
                        tint = deliveryTint(r.deliveryMode),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        buildString {
                            append(deliveryLabel(r.deliveryMode))
                            if (r.isRecurring()) append(" · ").append(vm.labelRecurrence(r))
                            if (!r.audioPath.isNullOrBlank()) append(tf(" · Mémo", " · Memo", " · مذكرة"))
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Surface(
                onClick = { vm.done(r) },
                shape = CircleShape,
                color = Mint.copy(alpha = 0.16f),
                contentColor = Mint,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.Check, contentDescription = t("Marquer comme terminé"), modifier = Modifier.size(21.dp))
                }
            }
        }
    }
}

@Composable
private fun AttentionCard(vm: MainViewModel, r: ReminderEntity) {
    val z = vm.InstantZoned(r)
    AmiCard(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
        shape = RoundedCornerShape(24.dp),
        border = false
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBadge(
                    Icons.Rounded.NotificationsActive,
                    Coral,
                    size = 40.dp,
                    iconSize = 20.dp,
                    background = Color.White.copy(alpha = 0.55f)
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(r.text, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(
                        tf("Livré à ${"%02d:%02d".format(z.hour, z.minute)} · en attente", "Delivered at ${"%02d:%02d".format(z.hour, z.minute)} · waiting", "سُلّم في ${"%02d:%02d".format(z.hour, z.minute)} · قيد الانتظار"),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    onClick = { vm.done(r) },
                    shape = RoundedCornerShape(50),
                    color = Mint,
                    contentColor = Color.White
                ) {
                    Row(Modifier.padding(horizontal = 14.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(t("Terminé"), style = MaterialTheme.typography.labelMedium)
                    }
                }
                Surface(
                    onClick = { vm.snooze(r) },
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.75f),
                    contentColor = Coral
                ) {
                    Row(Modifier.padding(horizontal = 14.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Snooze, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(t("Reporter"), style = MaterialTheme.typography.labelMedium)
                    }
                }
                Spacer(Modifier.weight(1f))
                Surface(
                    onClick = { vm.dismiss(r) },
                    shape = RoundedCornerShape(50),
                    color = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ) {
                    Text(
                        t("Ignorer"),
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Full editor as a bottom sheet
// ---------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReminderEditorSheet(
    vm: MainViewModel,
    initial: ReminderEntity?,
    onDismiss: () -> Unit,
    onSave: (String, LocalDate, LocalTime, String, String, Int, Int, Int, String?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var text by remember { mutableStateOf(initial?.text ?: "") }
    var date by remember {
        mutableStateOf(
            initial?.let { runCatching { LocalDate.parse(it.localDate) }.getOrDefault(LocalDate.now()) }
                ?: LocalDate.now()
        )
    }
    var time by remember {
        mutableStateOf(
            initial?.let { runCatching { LocalTime.parse(it.localTime) }.getOrDefault(LocalTime.of(9, 0)) }
                ?: LocalTime.of(9, 0)
        )
    }
    var recurrence by remember { mutableStateOf(initial?.recurrenceType ?: Recurrence.NONE) }
    var delivery by remember { mutableStateOf(initial?.deliveryMode ?: vm.settings.defaultDelivery) }
    var interval by remember { mutableIntStateOf(initial?.recurrenceInterval ?: 1) }
    var weekMask by remember { mutableIntStateOf(initial?.daysOfWeekMask ?: 0) }
    var monthDay by remember {
        mutableIntStateOf(if ((initial?.dayOfMonth ?: 0) in 1..31) initial!!.dayOfMonth else date.dayOfMonth)
    }
    var showDate by remember { mutableStateOf(false) }
    var showTime by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }

    val dateState = rememberDatePickerState(
        initialSelectedDateMillis = date.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    )
    val timeState = rememberTimePickerState(initialHour = time.hour, initialMinute = time.minute, is24Hour = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        dragHandle = { BottomSheetDefaults.DragHandle(color = MaterialTheme.colorScheme.outlineVariant) }
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (initial == null) t("Nouveau rappel") else t("Modifier le rappel"),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.weight(1f)
                )
                if (initial != null) {
                    Surface(
                        onClick = { confirmDelete = true },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                        contentColor = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Delete, contentDescription = t("Supprimer"), modifier = Modifier.size(19.dp))
                        }
                    }
                }
            }

            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(t("Que faut-il vous rappeler ?")) },
                placeholder = { Text(t("Ex. Appeler maman")) },
                shape = RoundedCornerShape(18.dp),
                maxLines = 3,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SelectorTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Rounded.CalendarMonth,
                    label = t("Date"),
                    value = when (date) {
                        LocalDate.now() -> t("Aujourd'hui")
                        LocalDate.now().plusDays(1) -> t("Demain")
                        else -> shortDate(date)
                    },
                    onClick = { showDate = true }
                )
                SelectorTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Rounded.Schedule,
                    label = t("Heure"),
                    value = "%02d:%02d".format(time.hour, time.minute),
                    onClick = { showTime = true }
                )
            }

            Text(t("Répéter"), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PillChip(t("Unique"), recurrence == Recurrence.NONE, { recurrence = Recurrence.NONE }, Modifier.weight(1f))
                PillChip(t("Quotidien"), recurrence == Recurrence.DAILY, { recurrence = Recurrence.DAILY }, Modifier.weight(1f))
                PillChip(t("Hebdo"), recurrence == Recurrence.WEEKLY, { recurrence = Recurrence.WEEKLY }, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PillChip(t("Mensuel"), recurrence == Recurrence.MONTHLY, { recurrence = Recurrence.MONTHLY }, Modifier.weight(1f))
                PillChip(t("Annuel"), recurrence == Recurrence.YEARLY, { recurrence = Recurrence.YEARLY }, Modifier.weight(1f))
            }

            if (recurrence != Recurrence.NONE) {
                val unit = when (recurrence) {
                    Recurrence.DAILY -> if (interval > 1) t("jours") else t("jour")
                    Recurrence.WEEKLY -> if (interval > 1) t("semaines") else t("semaine")
                    Recurrence.MONTHLY -> t("mois")
                    else -> if (interval > 1) t("ans") else t("an")
                }
                StepperRow(
                    label = tf("Tous les $interval $unit", "Every $interval $unit", "كل $interval $unit"),
                    value = interval,
                    onDecrease = { interval = (interval - 1).coerceAtLeast(1) },
                    onIncrease = { interval = (interval + 1).coerceAtMost(30) }
                )
            }
            if (recurrence == Recurrence.WEEKLY) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    DayOfWeek.values().forEach { d ->
                        val bit = 1 shl (d.value - 1)
                        val on = weekMask and bit != 0
                        val bg by animateColorAsState(
                            if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            label = "dayBg"
                        )
                        val fg by animateColorAsState(
                            if (on) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            label = "dayFg"
                        )
                        Surface(
                            onClick = { weekMask = weekMask xor bit },
                            shape = CircleShape,
                            color = bg,
                            contentColor = fg,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(weekdayShort(d), style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }
            if (recurrence == Recurrence.MONTHLY) {
                StepperRow(
                    label = tf("Le $monthDay du mois", "On day $monthDay of the month", "في اليوم $monthDay من الشهر"),
                    value = monthDay,
                    onDecrease = { monthDay = (monthDay - 1).coerceAtLeast(1) },
                    onIncrease = { monthDay = (monthDay + 1).coerceAtMost(31) }
                )
            }

            Text(t("Livraison"), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DeliveryOption(t("Notification"), Icons.Rounded.Notifications, delivery == Delivery.NOTIFICATION, Modifier.weight(1f)) { delivery = Delivery.NOTIFICATION }
                DeliveryOption(t("Voix"), Icons.Rounded.VolumeUp, delivery == Delivery.SPOKEN, Modifier.weight(1f)) { delivery = Delivery.SPOKEN }
                DeliveryOption(t("Appel"), Icons.Rounded.Call, delivery == Delivery.CALL, Modifier.weight(1f)) { delivery = Delivery.CALL }
            }

            if (!initial?.audioPath.isNullOrBlank()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        t("Mémo vocal joint à ce rappel"),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            PrimaryButton(
                text = if (initial == null) t("Créer le rappel") else t("Enregistrer les modifications"),
                onClick = { onSave(text.trim(), date, time, recurrence, delivery, interval, weekMask, monthDay, initial?.audioPath) },
                modifier = Modifier.fillMaxWidth(),
                enabled = text.isNotBlank(),
                icon = Icons.Rounded.Check
            )
        }
    }

    if (showDate) {
        DatePickerDialog(
            onDismissRequest = { showDate = false },
            confirmButton = {
                TextButton(onClick = {
                    dateState.selectedDateMillis?.let { ms ->
                        date = Instant.ofEpochMilli(ms).atZone(ZoneOffset.UTC).toLocalDate()
                    }
                    showDate = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDate = false }) { Text(t("Annuler")) } }
        ) { DatePicker(dateState) }
    }
    if (showTime) {
        AlertDialog(
            onDismissRequest = { showTime = false },
            title = { Text(t("Heure")) },
            text = { TimePicker(timeState) },
            confirmButton = {
                TextButton(onClick = {
                    time = LocalTime.of(timeState.hour, timeState.minute)
                    showTime = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showTime = false }) { Text(t("Annuler")) } }
        )
    }
    if (confirmDelete && initial != null) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text(t("Supprimer ce rappel ?")) },
            text = { Text("« ${initial.text} » sera définitivement supprimé.") },
            confirmButton = {
                TextButton(onClick = {
                    vm.delete(initial)
                    confirmDelete = false
                    onDismiss()
                }) { Text(t("Supprimer"), color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text(t("Annuler")) } }
        )
    }
}

@Composable
private fun SelectorTile(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconBadge(icon, MaterialTheme.colorScheme.primary, size = 34.dp, iconSize = 18.dp)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(value, style = MaterialTheme.typography.titleMedium, maxLines = 1)
            }
        }
    }
}

@Composable
private fun StepperRow(
    label: String,
    value: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Surface(
            onClick = onDecrease,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Remove, contentDescription = t("Diminuer"), modifier = Modifier.size(18.dp))
            }
        }
        Text(
            "$value",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 14.dp)
        )
        Surface(
            onClick = onIncrease,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Add, contentDescription = t("Augmenter"), modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun DeliveryOption(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
    ) {
        Column(
            Modifier.fillMaxWidth().padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(4.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}
