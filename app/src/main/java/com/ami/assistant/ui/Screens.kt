package com.ami.assistant.ui

import android.Manifest
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import android.speech.SpeechRecognizer
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Snooze
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.ami.assistant.data.BackupJson
import com.ami.assistant.data.Delivery
import com.ami.assistant.data.Outcome
import com.ami.assistant.data.Recurrence
import com.ami.assistant.data.ReminderEntity
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Teal
import com.ami.assistant.ui.theme.TealDark
import com.ami.assistant.voice.WakeWordService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

// ---------------------------------------------------------------------------
// Root
// ---------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmiAppRoot(
    vm: MainViewModel,
    initialRoute: String?,
    onMicClick: () -> Unit,
    onRequestMic: () -> Boolean
) {
    var tab by remember {
        mutableIntStateOf(
            when (initialRoute) {
                "reminders" -> 1
                "history" -> 2
                "settings", "settings/language", "settings/voice", "settings/delivery", "settings/diagnostics", "settings/privacy" -> 3
                else -> 0
            }
        )
    }
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val active by vm.activeReminders.collectAsState()
    val firedCount = vm.firedReminders.collectAsState().value.size

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(34.dp).clip(RoundedCornerShape(11.dp))
                                .background(Brush.linearGradient(listOf(Teal, TealDark))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                        }
                        Spacer(Modifier.width(10.dp))
                        Text("Ami", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                },
                actions = {
                    Row(
                        Modifier.padding(end = 8.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { tab = 3 }
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier.size(9.dp).clip(CircleShape)
                                .background(if (wakeEnabled) Color(0xFF2EAB6B) else MaterialTheme.colorScheme.outline)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (wakeEnabled) "Écoute active" else "Écoute off",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavItem(tab == 0, "Accueil", Icons.Filled.Home) { tab = 0 }
                NavItem(tab == 1, "Rappels", Icons.Filled.Notifications, badge = firedCount) { tab = 1 }
                NavItem(tab == 2, "Historique", Icons.Filled.History) { tab = 2 }
                NavItem(tab == 3, "Réglages", Icons.Filled.Settings) { tab = 3 }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (tab) {
                0 -> HomeScreen(vm, onMicClick, onRequestMic)
                1 -> RemindersScreen(vm)
                2 -> HistoryScreen(vm)
                else -> SettingsScreen(vm, onRequestMic)
            }
        }
    }
    @Suppress("UNUSED_EXPRESSION") active.size
}

@Composable
private fun androidx.compose.foundation.layout.RowScope.NavItem(
    selected: Boolean, label: String, icon: ImageVector, badge: Int = 0, onClick: () -> Unit
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            Box {
                Icon(icon, contentDescription = label)
                if (badge > 0) {
                    Box(
                        Modifier.align(Alignment.TopEnd).size(17.dp).clip(CircleShape).background(Coral),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$badge", color = Color.White, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        },
        label = { Text(label) }
    )
}

// ---------------------------------------------------------------------------
// Home
// ---------------------------------------------------------------------------

@Composable
private fun HomeScreen(vm: MainViewModel, onMicClick: () -> Unit, onRequestMic: () -> Boolean) {
    val messages by vm.messages.collectAsState()
    val listening by vm.listening.collectAsState()
    val speaking by vm.speaking.collectAsState()
    val active by vm.activeReminders.collectAsState()
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val context = LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { refresh++ }
    val hasMic = remember(refresh) {
        ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    }
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        // Hero: next reminder
        val next = active.firstOrNull()
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                .background(Brush.linearGradient(listOf(Teal, TealDark)))
                .padding(20.dp)
        ) {
            Column {
                val hour = java.time.LocalTime.now().hour
                Text(
                    when {
                        hour < 12 -> "Bonjour"
                        hour < 18 -> "Bonjour"
                        else -> "Bonsoir"
                    },
                    style = MaterialTheme.typography.headlineSmall, color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                if (next != null) {
                    val z = vm.InstantZoned(next)
                    Text("Prochain rappel", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.75f))
                    Spacer(Modifier.height(4.dp))
                    Text(
                        next.text, style = MaterialTheme.typography.titleLarge, color = Color.White,
                        maxLines = 2, overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        vm.fmtDateTime(z) + if (next.isRecurring()) " · ${vm.labelRecurrence(next)}" else "",
                        style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.85f)
                    )
                } else {
                    Text(
                        "Aucun rappel pour l'instant. Touchez le micro et dites : « rappelle-moi d'appeler maman demain à 18 h ».",
                        style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Wake status card (the visible fix: listening state is never silent)
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(40.dp).clip(CircleShape)
                        .background(if (wakeEnabled && hasMic) Color(0xFFDDF3E6) else MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.Mic, contentDescription = null,
                        tint = if (wakeEnabled && hasMic) Color(0xFF1E7A46) else MaterialTheme.colorScheme.outline
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        when {
                            wakeEnabled && hasMic -> "Écoute en arrière-plan active"
                            wakeEnabled && !hasMic -> "Écoute activée, micro manquant"
                            else -> "Écoute en arrière-plan désactivée"
                        },
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        when {
                            wakeEnabled && hasMic -> "Dites « $wakePhrase » à tout moment — même app fermée."
                            wakeEnabled && !hasMic -> "Autorisez le microphone pour dire « $wakePhrase »."
                            else -> "Activez-la pour réveiller Ami avec « $wakePhrase »."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (!hasMic) {
                    Button(onClick = { onRequestMic() }, shape = RoundedCornerShape(50)) { Text("Autoriser") }
                } else if (!wakeEnabled) {
                    Button(onClick = { vm.setWakeEnabled(true) }, shape = RoundedCornerShape(50)) { Text("Activer") }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // Conversation
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { msg ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.mine) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 20.dp, topEnd = 20.dp,
                            bottomStart = if (msg.mine) 20.dp else 6.dp,
                            bottomEnd = if (msg.mine) 6.dp else 20.dp
                        ),
                        color = if (msg.mine) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth(if (msg.mine) 0.82f else 0.92f)
                    ) {
                        Text(
                            msg.text,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        // Quick chips
        Row(
            Modifier.fillMaxWidth().padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickChip("+10 min") { input = "dans 10 minutes, " }
            QuickChip("+30 min") { input = "dans 30 minutes, " }
            QuickChip("+1 h") { input = "dans 1 heure, " }
            QuickChip("Ce soir 20 h") { input = "ce soir à 20h, " }
            QuickChip("Demain 8 h") { input = "demain à 8h, " }
        }

        // Mic orb + label
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            val transition = rememberInfiniteTransition(label = "pulse")
            val scale by transition.animateFloat(
                initialValue = 1f, targetValue = if (listening) 1.12f else 1f,
                animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
                label = "micScale"
            )
            Box(
                Modifier.size((104 * scale).dp).clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Teal, Coral)))
                    .clickable { onMicClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Mic, contentDescription = "Parler à Ami", tint = Color.White, modifier = Modifier.size(42.dp))
            }
            Spacer(Modifier.height(6.dp))
            Text(
                when {
                    listening -> "Je vous écoute… parlez maintenant"
                    speaking -> "Je parle…"
                    else -> "Touchez pour parler à Ami"
                },
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Typed input
        Row(
            Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 12.dp)
                .navigationBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Écrivez un rappel… ex. demain à 8 h, réunion") },
                shape = RoundedCornerShape(26.dp),
                maxLines = 3
            )
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(52.dp).clip(CircleShape).background(Teal).clickable {
                    if (input.isNotBlank()) { vm.handleUserText(input); input = "" }
                },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Send, contentDescription = "Envoyer", tint = Color.White)
            }
        }
    }
}

@Composable
private fun QuickChip(label: String, onClick: () -> Unit) {
    AssistChip(onClick = onClick, label = { Text(label) }, shape = RoundedCornerShape(50))
}

// ---------------------------------------------------------------------------
// Reminders
// ---------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemindersScreen(vm: MainViewModel) {
    val active by vm.activeReminders.collectAsState()
    val fired by vm.firedReminders.collectAsState()
    var filter by remember { mutableStateOf("all") } // all | today | recurring | attention
    var query by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<ReminderEntity?>(null) }
    var adding by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf<ReminderEntity?>(null) }

    val today = LocalDate.now()
    fun matches(r: ReminderEntity): Boolean {
        if (query.isNotBlank() && !r.text.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))) return false
        return when (filter) {
            "today" -> vm.InstantZoned(r).toLocalDate() == today
            "recurring" -> r.isRecurring()
            else -> true
        }
    }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Rechercher un rappel") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = if (query.isNotEmpty()) {
                    { IconButton(onClick = { query = "" }) { Icon(Icons.Filled.Close, contentDescription = "Effacer") } }
                } else null,
                shape = RoundedCornerShape(26.dp), singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip("Tous", filter == "all") { filter = "all" }
                FilterChip("Aujourd'hui", filter == "today") { filter = "today" }
                FilterChip("Récurrents", filter == "recurring") { filter = "recurring" }
                if (fired.isNotEmpty()) FilterChip("À traiter (${fired.size})", filter == "attention") { filter = "attention" }
            }
            Spacer(Modifier.height(12.dp))

            LazyColumn(
                Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 84.dp)
            ) {
                if (fired.isNotEmpty() && filter != "today" && filter != "recurring") {
                    item { SectionTitle("À traiter", "Rappels livrés en attente de votre action") }
                    items(fired, key = { "f${it.id}" }) { r ->
                        ReminderCard(vm, r, attention = true,
                            onEdit = { editing = it }, onDelete = { deleting = it })
                    }
                }
                val shown = active.filter { matches(it) }
                item {
                    SectionTitle(
                        when (filter) {
                            "today" -> "Aujourd'hui"
                            "recurring" -> "Récurrents"
                            else -> "À venir"
                        },
                        if (shown.isEmpty()) "Rien ici pour le moment." else "${shown.size} rappel(s)"
                    )
                }
                if (shown.isEmpty()) {
                    item {
                        Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(
                                "Aucun rappel. Touchez + ou demandez à Ami : « dans 10 minutes, appeler maman ».",
                                modifier = Modifier.padding(18.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                items(shown, key = { it.id }) { r ->
                    ReminderCard(vm, r, attention = false,
                        onEdit = { editing = it }, onDelete = { deleting = it })
                }
            }
        }
        FloatingActionButton(
            onClick = { adding = true },
            modifier = Modifier.align(Alignment.BottomEnd).padding(18.dp),
            containerColor = Teal, contentColor = Color.White, shape = CircleShape
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Nouveau rappel")
        }
    }

    if (adding) {
        ReminderEditorDialog(
            vm = vm, initial = null,
            onDismiss = { adding = false },
            onSave = { text, date, time, rec, delivery ->
                vm.addManual(text, date, time, rec, delivery); adding = false
            }
        )
    }
    editing?.let { orig ->
        ReminderEditorDialog(
            vm = vm, initial = orig,
            onDismiss = { editing = null },
            onSave = { text, date, time, rec, delivery ->
                vm.saveEdited(orig, text, date, time, rec, 1, orig.daysOfWeekMask, orig.dayOfMonth, delivery)
                editing = null
            }
        )
    }
    deleting?.let { r ->
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("Supprimer ce rappel ?") },
            text = { Text("« ${r.text} » sera définitivement supprimé.") },
            confirmButton = {
                TextButton(onClick = { vm.delete(r); deleting = null }) { Text("Supprimer", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("Annuler") } }
        )
    }
}

@Composable
private fun FilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    AssistChip(
        onClick = onClick, label = { Text(label) },
        shape = RoundedCornerShape(50),
        leadingIcon = if (selected) { { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp)) } } else null
    )
}

@Composable
private fun SectionTitle(title: String, subtitle: String? = null) {
    Column(Modifier.padding(top = 4.dp, bottom = 2.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        if (!subtitle.isNullOrBlank()) {
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ReminderCard(
    vm: MainViewModel, r: ReminderEntity, attention: Boolean,
    onEdit: (ReminderEntity) -> Unit, onDelete: (ReminderEntity) -> Unit
) {
    val z = vm.InstantZoned(r)
    val timeFmt = remember { DateTimeFormatter.ofPattern("HH:mm") }
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (attention) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(14.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(64.dp)) {
                Text(z.format(timeFmt), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text(
                    z.toLocalDate().toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (r.snoozeUntil != null) {
                    Text("snoozé ×${r.snoozeCount}", style = MaterialTheme.typography.labelSmall, color = Coral)
                }
            }
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(r.text, style = MaterialTheme.typography.titleMedium, maxLines = 3, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (r.isRecurring()) MetaChip(vm.labelRecurrence(r), Icons.Filled.Refresh)
                    MetaChip(deliveryLabel(r.deliveryMode), deliveryIcon(r.deliveryMode))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { vm.done(r) }) { Icon(Icons.Filled.Check, contentDescription = "Terminer", tint = Teal) }
                    IconButton(onClick = { vm.snooze(r) }) { Icon(Icons.Filled.Snooze, contentDescription = "Snooze", tint = Coral) }
                    if (attention) {
                        IconButton(onClick = { vm.dismiss(r) }) { Icon(Icons.Filled.Close, contentDescription = "Ignorer") }
                    }
                    Spacer(Modifier.weight(1f))
                    IconButton(onClick = { onEdit(r) }) { Icon(Icons.Filled.Edit, contentDescription = "Modifier") }
                    IconButton(onClick = { onDelete(r) }) { Icon(Icons.Filled.Delete, contentDescription = "Supprimer", tint = MaterialTheme.colorScheme.error) }
                }
            }
        }
    }
}

@Composable
private fun MetaChip(label: String, icon: ImageVector) {
    Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surfaceVariant) {
        Row(Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(13.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(4.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

fun deliveryLabel(mode: String): String = when (mode) {
    Delivery.CALL -> "Appel"
    Delivery.SPOKEN -> "Voix"
    else -> "Notification"
}

fun deliveryIcon(mode: String): ImageVector = when (mode) {
    Delivery.CALL -> Icons.Filled.Call
    Delivery.SPOKEN -> Icons.Filled.VolumeUp
    else -> Icons.Filled.Notifications
}

// ---------------------------------------------------------------------------
// Add / edit dialog
// ---------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReminderEditorDialog(
    vm: MainViewModel,
    initial: ReminderEntity?,
    onDismiss: () -> Unit,
    onSave: (String, LocalDate, LocalTime, String, String) -> Unit
) {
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
    var showDate by remember { mutableStateOf(false) }
    var showTime by remember { mutableStateOf(false) }

    val dateState = rememberDatePickerState(
        initialSelectedDateMillis = date.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    )
    val timeState = rememberTimePickerState(initialHour = time.hour, initialMinute = time.minute, is24Hour = true)

    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Nouveau rappel" else "Modifier le rappel") },
        text = {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(text, { text = it }, label = { Text("Que faut-il rappeler ?") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { showDate = true }, modifier = Modifier.weight(1f)) {
                        Text(date.toString())
                    }
                    OutlinedButton(onClick = { showTime = true }, modifier = Modifier.weight(1f)) {
                        Text("%02d:%02d".format(time.hour, time.minute))
                    }
                }
                Text("Récurrence", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    RecChip("Unique", recurrence == Recurrence.NONE) { recurrence = Recurrence.NONE }
                    RecChip("Chaque jour", recurrence == Recurrence.DAILY) { recurrence = Recurrence.DAILY }
                    RecChip("Chaque semaine", recurrence == Recurrence.WEEKLY) { recurrence = Recurrence.WEEKLY }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    RecChip("Chaque mois", recurrence == Recurrence.MONTHLY) { recurrence = Recurrence.MONTHLY }
                    RecChip("Chaque année", recurrence == Recurrence.YEARLY) { recurrence = Recurrence.YEARLY }
                }
                Text("Livraison", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    RecChip("Notification", delivery == Delivery.NOTIFICATION) { delivery = Delivery.NOTIFICATION }
                    RecChip("Voix", delivery == Delivery.SPOKEN) { delivery = Delivery.SPOKEN }
                    RecChip("Appel", delivery == Delivery.CALL) { delivery = Delivery.CALL }
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = text.isNotBlank(),
                onClick = { onSave(text, date, time, recurrence, delivery) }
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Annuler") } }
    )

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
            dismissButton = { TextButton(onClick = { showDate = false }) { Text("Annuler") } }
        ) { DatePicker(dateState) }
    }
    if (showTime) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showTime = false },
            title = { Text("Heure") },
            text = { TimePicker(timeState) },
            confirmButton = {
                TextButton(onClick = {
                    time = LocalTime.of(timeState.hour, timeState.minute)
                    showTime = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showTime = false }) { Text("Annuler") } }
        )
    }
}

@Composable
private fun RecChip(label: String, selected: Boolean, onClick: () -> Unit) {
    AssistChip(onClick = onClick, label = { Text(label) }, shape = RoundedCornerShape(50))
}

// ---------------------------------------------------------------------------
// History
// ---------------------------------------------------------------------------

@Composable
private fun HistoryScreen(vm: MainViewModel) {
    val history by vm.history.collectAsState()
    val context = LocalContext.current
    var confirmClear by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                SectionTitle("Historique", "Derniers événements (${history.size})")
            }
            if (history.isNotEmpty()) {
                TextButton(onClick = { confirmClear = true }) { Text("Tout effacer", color = MaterialTheme.colorScheme.error) }
            }
        }
        Spacer(Modifier.height(8.dp))
        if (history.isEmpty()) {
            Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Aucun événement pour l'instant. Vos rappels livrés, terminés ou reportés apparaîtront ici.",
                    modifier = Modifier.padding(18.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(history, key = { it.id }) { h ->
                    Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier.size(38.dp).clip(CircleShape).background(outcomeColor(h.outcome).copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(outcomeIcon(h.outcome), contentDescription = null, tint = outcomeColor(h.outcome), modifier = Modifier.size(19.dp))
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text(h.text, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text(
                                    "${outcomeLabel(h.outcome)} · ${formatEpoch(h.eventAt)} · ${deliveryLabel(h.deliveryMode)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    if (confirmClear) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Effacer l'historique ?") },
            text = { Text("Tous les événements enregistrés seront supprimés. Vos rappels ne sont pas affectés.") },
            confirmButton = {
                TextButton(onClick = { vm.clearHistory(); confirmClear = false }) { Text("Effacer", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Annuler") } }
        )
    }
}

fun outcomeLabel(o: String): String = when (o) {
    Outcome.DELIVERED -> "Livré"
    Outcome.DONE -> "Terminé"
    Outcome.SNOOZED -> "Reporté"
    Outcome.CANCELLED -> "Annulé"
    Outcome.MISSED -> "Manqué"
    Outcome.DELETED -> "Supprimé"
    Outcome.RESCHEDULED -> "Programmé"
    else -> o
}

@Composable
fun outcomeColor(o: String): Color = when (o) {
    Outcome.DONE, Outcome.DELIVERED -> Color(0xFF2EAB6B)
    Outcome.SNOOZED, Outcome.RESCHEDULED -> Teal
    Outcome.MISSED, Outcome.CANCELLED, Outcome.DELETED -> MaterialTheme.colorScheme.error
    else -> MaterialTheme.colorScheme.outline
}

fun outcomeIcon(o: String): ImageVector = when (o) {
    Outcome.DONE -> Icons.Filled.Check
    Outcome.SNOOZED -> Icons.Filled.Snooze
    Outcome.CANCELLED, Outcome.DELETED -> Icons.Filled.Delete
    Outcome.DELIVERED -> Icons.Filled.Notifications
    else -> Icons.Filled.History
}

fun formatEpoch(ms: Long): String {
    val z = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault())
    return "%s %02d:%02d".format(z.toLocalDate().toString(), z.hour, z.minute)
}

// ---------------------------------------------------------------------------
// Settings
// ---------------------------------------------------------------------------

@Composable
private fun SettingsScreen(vm: MainViewModel, onRequestMic: () -> Boolean) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var refresh by remember { mutableIntStateOf(0) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { refresh++ }

    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val delivery by vm.deliveryState.collectAsState()
    val snooze by vm.snoozeState.collectAsState()
    val language by vm.languageState.collectAsState()
    val theme by vm.themeState.collectAsState()
    val dynamic by vm.dynamicState.collectAsState()
    val silent by vm.silentState.collectAsState()
    val rate by vm.rateState.collectAsState()
    val beep by vm.beepState.collectAsState()

    var phraseInput by remember(wakePhrase) { mutableStateOf(wakePhrase) }
    var confirmDeleteAll by remember { mutableStateOf(false) }

    val hasMic = remember(refresh) {
        ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    }
    val am = remember { context.getSystemService(android.app.AlarmManager::class.java) }
    val exactOk = remember(refresh) {
        if (Build.VERSION.SDK_INT >= 31) am?.canScheduleExactAlarms() ?: false else true
    }
    val notifOk = remember(refresh) {
        NotificationManagerCompatEnabled(context)
    }
    val fullScreenOk = remember(refresh) {
        if (Build.VERSION.SDK_INT >= 34) {
            (context.getSystemService(NotificationManager::class.java))?.canUseFullScreenIntent() ?: false
        } else true
    }
    val batteryOk = remember(refresh) {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
        pm?.isIgnoringBatteryOptimizations(context.packageName) ?: true
    }
    val onDeviceOk = remember(refresh) {
        Build.VERSION.SDK_INT >= 31 && SpeechRecognizer.isOnDeviceRecognitionAvailable(context)
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        val json = vm.pendingExportJson
        if (uri != null && json != null) {
            scope.launch {
                runCatching {
                    withContext(Dispatchers.IO) {
                        context.contentResolver.openOutputStream(uri)?.use { it.write(json.toByteArray()) }
                    }
                    Toast.makeText(context, "Sauvegarde exportée.", Toast.LENGTH_SHORT).show()
                }.onFailure { Toast.makeText(context, "Export impossible.", Toast.LENGTH_LONG).show() }
            }
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            scope.launch {
                val text = withContext(Dispatchers.IO) {
                    runCatching { context.contentResolver.openInputStream(uri)?.bufferedReader()?.readText() }.getOrNull()
                }
                if (!text.isNullOrBlank()) vm.importJson(text) { msg -> Toast.makeText(context, msg, Toast.LENGTH_LONG).show() }
                else Toast.makeText(context, "Fichier illisible.", Toast.LENGTH_LONG).show()
            }
        }
    }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionTitle("Réglages", "Tout est local : aucun compte, aucune donnée envoyée.")

        // --- Wake ---------------------------------------------------------
        SettingsCard("Écoute en arrière-plan — le réveil vocal") {
            SwitchRow("Activer l'écoute « $wakePhrase »", wakeEnabled) { v ->
                if (v && !hasMic) {
                    onRequestMic()
                    vm.setWakeEnabled(true)
                } else vm.setWakeEnabled(v)
            }
            StatusRow("Microphone", hasMic, if (hasMic) "Autorisé" else "Non autorisé") {
                if (!hasMic) onRequestMic()
            }
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                phraseInput, { phraseInput = it },
                label = { Text("Phrase de réveil") },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { vm.setWakePhrase(phraseInput) }, shape = RoundedCornerShape(50)) { Text("Enregistrer la phrase") }
                OutlinedButton(onClick = { requestWakePermissions(context) }, shape = RoundedCornerShape(50)) { Text("Vérifier les permissions") }
            }
            SwitchRow("Bip + vibration quand Ami m'entend", beep) { vm.setBeep(it) }
            Text(
                "Astuce fiabilité : ajoutez Ami aux exceptions d'économie de batterie de votre téléphone (Xiaomi, Samsung, Huawei, OPPO, vivo…). Sinon le système peut tuer l'écoute en arrière-plan.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )
            TextButton(onClick = { openBatterySettings(context) }) { Text("Ouvrir les réglages de batterie") }
            Text(
                "Moyens de réveil toujours disponibles : tuile « Parler à Ami » dans les réglages rapides, notification d'écoute, icône de l'app, assistant système.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // --- Voice & language ---------------------------------------------
        SettingsCard("Voix, langue et livraison") {
            Text("Langue de l'assistant", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                FilterChip("Français", language == "fr") { vm.setLanguage("fr") }
                FilterChip("English", language == "en") { vm.setLanguage("en") }
            }
            Text("Mode de livraison par défaut", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                FilterChip("Notification", delivery == Delivery.NOTIFICATION) { vm.setDelivery(Delivery.NOTIFICATION) }
                FilterChip("Voix", delivery == Delivery.SPOKEN) { vm.setDelivery(Delivery.SPOKEN) }
                FilterChip("Appel", delivery == Delivery.CALL) { vm.setDelivery(Delivery.CALL) }
            }
            SwitchRow("Respecter le mode silencieux", silent) { vm.setSilent(it) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Snooze par défaut", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                IconButton(onClick = { vm.setSnooze(snooze - 1) }) { Text("−", style = MaterialTheme.typography.titleLarge) }
                Text("$snooze min", style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = { vm.setSnooze(snooze + 1) }) { Text("+", style = MaterialTheme.typography.titleLarge) }
            }
            Text("Vitesse de la voix : ${"%.1f".format(rate)}×", style = MaterialTheme.typography.titleMedium)
            Slider(rate, { vm.setRate(it) }, valueRange = 0.6f..1.6f)
            OutlinedButton(onClick = { vm.testVoice() }, shape = RoundedCornerShape(50)) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp)); Text("Tester la voix")
            }
        }

        // --- Appearance -----------------------------------------------------
        SettingsCard("Apparence") {
            Text("Thème", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                FilterChip("Système", theme == 0) { vm.setTheme(0) }
                FilterChip("Clair", theme == 1) { vm.setTheme(1) }
                FilterChip("Sombre", theme == 2) { vm.setTheme(2) }
            }
            SwitchRow("Couleurs dynamiques (Material You)", dynamic) { vm.setDynamic(it) }
        }

        // --- Diagnostics ----------------------------------------------------
        SettingsCard("Diagnostic et fiabilité") {
            DiagRow("Notifications", notifOk, if (notifOk) "Activées" else "Désactivées") { openAppSettings(context) }
            DiagRow("Alarmes exactes", exactOk, if (exactOk) "Autorisées — rappels à l'heure" else "Non autorisées — retards possibles") { openExactAlarmSettings(context) }
            DiagRow("Écran plein écran", fullScreenOk, if (fullScreenOk) "Autorisé" else "Non autorisé (Android 14+)") { openAppSettings(context) }
            DiagRow("Économie de batterie", batteryOk, if (batteryOk) "Ami exempté" else "Peut tuer l'écoute et retarder les rappels") { openBatterySettings(context) }
            DiagRow("Reconnaissance sur l'appareil", onDeviceOk, if (onDeviceOk) "Disponible (hors ligne)" else "Non disponible — repli système") { }
            DiagRow("Microphone", hasMic, if (hasMic) "Autorisé" else "Non autorisé") { if (!hasMic) onRequestMic() }
            Text(
                "Si un rappel arrive en retard ou si « $wakePhrase » ne répond plus, touchez la ligne correspondante pour ouvrir le bon réglage Android.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // --- Data -----------------------------------------------------------
        SettingsCard("Données et confidentialité") {
            Text(
                "Vos rappels restent sur cet appareil. Exportez-les en JSON pour les transférer ou les sauvegarder.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    scope.launch {
                        val json = BackupJson.export(vm.services.repository.allOnce())
                        vm.pendingExportJson = json
                        exportLauncher.launch("ami-backup.json")
                    }
                }, shape = RoundedCornerShape(50)) { Text("Exporter (JSON)") }
                OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) }, shape = RoundedCornerShape(50)) { Text("Importer") }
            }
            Spacer(Modifier.height(6.dp))
            TextButton(onClick = { confirmDeleteAll = true }) {
                Text("Supprimer toutes les données", color = MaterialTheme.colorScheme.error)
            }
        }

        Text(
            "Ami 2.0.0 · 100 % hors ligne · Aucun compte requis",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 28.dp)
        )
    }

    if (confirmDeleteAll) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmDeleteAll = false },
            title = { Text("Supprimer toutes les données ?") },
            text = { Text("Rappels, historique et réglages seront effacés définitivement. Exportez d'abord une sauvegarde si besoin.") },
            confirmButton = {
                TextButton(onClick = { vm.deleteAllData(); confirmDeleteAll = false }) {
                    Text("Tout supprimer", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = { TextButton(onClick = { confirmDeleteAll = false }) { Text("Annuler") } }
        )
    }
}

@Composable
private fun SettingsCard(title: String, content: @Composable () -> Unit) {
    Card(shape = RoundedCornerShape(26.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun SwitchRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Switch(checked, onChange)
    }
}

@Composable
private fun StatusRow(label: String, ok: Boolean, value: String, onClick: (() -> Unit)? = null) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 6.dp).then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(10.dp).clip(CircleShape)
                .background(if (ok) Color(0xFF2EAB6B) else Coral)
        )
        Spacer(Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun DiagRow(label: String, ok: Boolean, value: String, onClick: () -> Unit) =
    StatusRow(label, ok, value, onClick)

private fun NotificationManagerCompatEnabled(context: Context): Boolean =
    androidx.core.app.NotificationManagerCompat.from(context).areNotificationsEnabled()

private fun openAppSettings(context: Context) {
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    runCatching { context.startActivity(intent) }
}

private fun openExactAlarmSettings(context: Context) {
    if (Build.VERSION.SDK_INT >= 31) {
        val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:${context.packageName}"))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (runCatching { context.startActivity(intent) }.isSuccess) return
    }
    openAppSettings(context)
}

private fun openBatterySettings(context: Context) {
    val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:${context.packageName}"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    if (runCatching { context.startActivity(intent) }.isFailure) {
        runCatching {
            context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }
}

private fun requestWakePermissions(context: Context) {
    // Mic + notifications + exact alarms are requested from their own rows;
    // here we simply surface the app settings page with everything in one place.
    openAppSettings(context)
}
