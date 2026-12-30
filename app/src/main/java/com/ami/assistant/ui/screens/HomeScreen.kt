package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
import com.ami.assistant.ui.components.tf
import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.ami.assistant.data.ReminderEntity
import com.ami.assistant.ui.ChatMsg
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.components.AmiCard
import com.ami.assistant.ui.components.BrandMark
import com.ami.assistant.ui.components.IconBadge
import com.ami.assistant.ui.components.StatTile
import com.ami.assistant.ui.components.dayLabel
import com.ami.assistant.ui.components.deliveryIcon
import com.ami.assistant.ui.components.deliveryLabel
import com.ami.assistant.ui.components.deliveryTint
import com.ami.assistant.ui.components.longDate
import com.ami.assistant.ui.components.shortDate
import com.ami.assistant.ui.theme.Amber
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.CoralDeep
import com.ami.assistant.ui.theme.Mint
import com.ami.assistant.ui.theme.Violet
import com.ami.assistant.ui.theme.VioletDeep
import java.time.LocalDate
import java.time.LocalTime

@Composable
fun HomeScreen(
    vm: MainViewModel,
    onMicClick: () -> Unit,
    onRequestMic: () -> Boolean,
    onOpenReminders: () -> Unit,
    onOpenSettings: (String?) -> Unit
) {
    val messages by vm.messages.collectAsState()
    val listening by vm.listening.collectAsState()
    val speaking by vm.speaking.collectAsState()
    val active by vm.activeReminders.collectAsState()
    val fired by vm.firedReminders.collectAsState()
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val memoRecording by vm.memoRecording.collectAsState()

    val context = LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { refresh++ }
    val hasMic = remember(refresh) {
        ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    }
    var input by remember { mutableStateOf("") }

    val today = LocalDate.now()
    val hour = LocalTime.now().hour
    val greeting = when {
        hour < 6 -> t("Bonne nuit")
        hour < 18 -> t("Bonjour")
        else -> t("Bonsoir")
    }
    val todayCount = active.count { vm.InstantZoned(it).toLocalDate() == today }

    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(10.dp))

            // --- Header -----------------------------------------------------
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrandMark(size = 46.dp, contentDescription = "Ami")
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(greeting, style = MaterialTheme.typography.titleLarge)
                    Text(
                        longDate(today),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                WakePill(
                    enabled = wakeEnabled,
                    hasMic = hasMic,
                    onClick = { onOpenSettings("wake") }
                )
            }

            Spacer(Modifier.height(18.dp))

            // --- Hero: next reminder ----------------------------------------
            HeroNextCard(
                reminder = active.firstOrNull(),
                vm = vm,
                onOpenReminders = onOpenReminders
            )

            Spacer(Modifier.height(14.dp))

            // --- Today at a glance ------------------------------------------
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatTile("$todayCount", t("Aujourd'hui"), Icons.Rounded.Today, Violet, Modifier.weight(1f)) { onOpenReminders() }
                StatTile("${active.size}", t("À venir"), Icons.Rounded.Event, Coral, Modifier.weight(1f)) { onOpenReminders() }
                StatTile("${fired.size}", t("À traiter"), Icons.Rounded.NotificationsActive, Amber, Modifier.weight(1f)) { onOpenReminders() }
            }

            Spacer(Modifier.height(18.dp))

            // --- Assistant --------------------------------------------------
            AmiCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        BrandMark(size = 40.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(t("Assistant Ami"), style = MaterialTheme.typography.titleMedium)
                            Text(
                                when {
                                    listening -> t("Je vous écoute…")
                                    speaking -> t("Ami vous répond…")
                                    memoRecording -> t("Enregistrement du mémo…")
                                    else -> if (wakeEnabled && hasMic) tf("Prêt · réveil « $wakePhrase »", "Ready · wake word « $wakePhrase »", "جاهز · كلمة التنبيه « $wakePhrase »") else t("Prêt à vous aider")
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (listening || speaking || memoRecording) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        when {
                            speaking -> SpeakingBars(MaterialTheme.colorScheme.primary)
                            listening -> ListeningDots(MaterialTheme.colorScheme.primary)
                            memoRecording -> RecordingPulse(Coral)
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        messages.takeLast(4).forEach { msg -> ChatBubble(msg) }
                    }

                    Spacer(Modifier.height(14.dp))

                    // Suggestion chips
                    val suggestions = listOf(
                        t("Demain 8 h, réunion") to "demain à 8h, réunion",
                        t("Dans 10 min, appeler maman") to "dans 10 minutes, appeler maman",
                        t("Ce soir 20 h, sport") to "ce soir à 20h, sport",
                        t("Tous les jours 7 h, sport") to "tous les jours à 7h, sport",
                        t("Mes rappels") to null
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(horizontal = 0.dp)
                    ) {
                        items(suggestions, key = { it.first }) { (label, phrase) ->
                            Surface(
                                onClick = {
                                    if (phrase == null) vm.handleUserText("liste mes rappels")
                                    else input = phrase
                                },
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ) {
                                Text(
                                    label,
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // Mic orb
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        if (listening) PulseRings(Violet.copy(alpha = 0.55f))
                        MicButton(
                            listening = listening,
                            onClick = { onMicClick() }
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        when {
                            listening -> t("Parlez maintenant…")
                            speaking -> t("Écoutez Ami…")
                            memoRecording -> t("Mémo en cours — touchez « Arrêter » ci-dessous")
                            else -> t("Touchez pour parler à Ami")
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = if (listening || speaking || memoRecording) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(14.dp))

                    // Composer
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = input,
                            onValueChange = { input = it },
                            modifier = Modifier.weight(1f),
                            placeholder = {
                                Text(
                                    t("Écrivez un rappel…"),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            shape = RoundedCornerShape(22.dp),
                            maxLines = 3,
                            textStyle = MaterialTheme.typography.bodyMedium,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surface,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                                cursorColor = MaterialTheme.colorScheme.primary
                            )
                        )
                        Spacer(Modifier.width(8.dp))
                        val canSend = input.isNotBlank()
                        Surface(
                            onClick = {
                                if (canSend) {
                                    vm.handleUserText(input)
                                    input = ""
                                }
                            },
                            enabled = canSend,
                            shape = RoundedCornerShape(18.dp),
                            color = if (canSend) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (canSend) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = t("Envoyer"), modifier = Modifier.size(21.dp))
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    // Voice memo
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Surface(
                            onClick = {
                                if (!hasMic) onRequestMic() else vm.toggleMemo()
                            },
                            shape = RoundedCornerShape(50),
                            color = if (memoRecording) Coral.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f),
                            contentColor = if (memoRecording) Coral else MaterialTheme.colorScheme.onSurface
                        ) {
                            Row(
                                Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    if (memoRecording) Icons.Rounded.Stop else Icons.Rounded.GraphicEq,
                                    contentDescription = null,
                                    tint = if (memoRecording) Coral else Violet,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    if (memoRecording) t("Arrêter le mémo") else t("Enregistrer un mémo vocal"),
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }
            }

            // --- Upcoming preview -------------------------------------------
            if (active.isNotEmpty()) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(t("À venir"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    Surface(
                        onClick = onOpenReminders,
                        shape = RoundedCornerShape(50),
                        color = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.primary
                    ) {
                        Row(
                            Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(t("Tout voir"), style = MaterialTheme.typography.labelLarge)
                            Icon(Icons.Rounded.ChevronRight, contentDescription = null, modifier = Modifier.size(17.dp))
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    active.take(3).forEach { r ->
                        UpcomingRow(vm, r, onClick = onOpenReminders)
                    }
                }
            }

            Spacer(Modifier.height(28.dp))
        }
    }
}

// ---------------------------------------------------------------------------
// Pieces
// ---------------------------------------------------------------------------

@Composable
private fun WakePill(enabled: Boolean, hasMic: Boolean, onClick: () -> Unit) {
    val active = enabled && hasMic
    val tint = when {
        active -> Mint
        enabled -> Amber
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (active) Mint.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface,
        border = if (active) null else androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        contentColor = tint
    ) {
        Row(
            Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(8.dp).clip(CircleShape).background(tint))
            Spacer(Modifier.width(6.dp))
            Text(
                when {
                    active -> t("Écoute active")
                    enabled -> t("Micro requis")
                    else -> t("Écoute off")
                },
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun HeroNextCard(reminder: ReminderEntity?, vm: MainViewModel, onOpenReminders: () -> Unit) {
    val brush = remember { Brush.linearGradient(listOf(Color(0xFF7C6BFF), Color(0xFF5A47E8), Color(0xFF3B2BB8))) }
    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(brush)
            .clickable(enabled = reminder != null) { onOpenReminders() }
            .drawBehind {
                drawCircle(Color.White.copy(alpha = 0.08f), radius = size.width * 0.55f, center = Offset(size.width * 0.98f, size.height * 0.05f))
                drawCircle(Color(0xFFFF9A7A).copy(alpha = 0.20f), radius = size.width * 0.38f, center = Offset(size.width * 0.10f, size.height * 1.05f))
            }
    ) {
        Column(Modifier.padding(22.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.16f),
                    contentColor = Color.White,
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.NotificationsActive, contentDescription = null, modifier = Modifier.size(17.dp))
                    }
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    t("PROCHAIN RAPPEL"),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.85f),
                    letterSpacing = 1.2.sp
                )
                Spacer(Modifier.weight(1f))
                if (reminder != null) {
                    Text(
                        countdownText(reminder.effectiveAt()),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.18f))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            if (reminder != null) {
                val z = vm.InstantZoned(reminder)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        "%02d:%02d".format(z.hour, z.minute),
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        dayLabel(z.toLocalDate()),
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White.copy(alpha = 0.82f),
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    reminder.text,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HeroTag(deliveryLabel(reminder.deliveryMode), deliveryIcon(reminder.deliveryMode))
                    if (reminder.isRecurring()) HeroTag(vm.labelRecurrence(reminder), Icons.Rounded.Repeat)
                    if (!reminder.audioPath.isNullOrBlank()) HeroTag(t("Mémo"), Icons.Rounded.GraphicEq)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = Color.White.copy(alpha = 0.85f))
                }
            } else {
                Text(t("Rien de prévu"), style = MaterialTheme.typography.headlineSmall, color = Color.White)
                Spacer(Modifier.height(6.dp))
                Text(
                    t("Dites simplement « rappelle-moi d'appeler maman demain à 18 h » ou touchez le micro."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.86f)
                )
                Spacer(Modifier.height(14.dp))
                Surface(
                    onClick = onOpenReminders,
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    contentColor = VioletDeep
                ) {
                    Row(
                        Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(t("Créer un rappel"), style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroTag(text: String, icon: ImageVector) {
    Surface(shape = RoundedCornerShape(50), color = Color.White.copy(alpha = 0.16f), contentColor = Color.White) {
        Row(Modifier.padding(horizontal = 9.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(13.dp))
            Spacer(Modifier.width(4.dp))
            Text(text, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
private fun ChatBubble(msg: ChatMsg) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.mine) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!msg.mine) {
            BrandMark(size = 24.dp, contentDescription = null)
            Spacer(Modifier.width(6.dp))
        }
        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (msg.mine) 18.dp else 6.dp,
                bottomEnd = if (msg.mine) 6.dp else 18.dp
            ),
            color = if (msg.mine) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f),
            contentColor = if (msg.mine) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.widthIn(max = 290.dp)
        ) {
            Text(
                msg.text,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun MicButton(listening: Boolean, onClick: () -> Unit) {
    val scale = if (listening) {
        val transition = rememberInfiniteTransition(label = "micPulse")
        val pulse by transition.animateFloat(
            initialValue = 1f,
            targetValue = 1.07f,
            animationSpec = infiniteRepeatable(tween(560), RepeatMode.Reverse),
            label = "micScale"
        )
        pulse
    } else 1f
    val brush = if (listening) Brush.linearGradient(listOf(Coral, CoralDeep))
    else Brush.linearGradient(listOf(Color(0xFF8575FF), VioletDeep))
    Box(
        Modifier
            .size(90.dp)
            .scale(scale)
            .clip(CircleShape)
            .background(brush)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Rounded.Mic,
            contentDescription = t("Parler à Ami"),
            tint = Color.White,
            modifier = Modifier.size(38.dp)
        )
    }
}

@Composable
private fun PulseRings(color: Color) {
    val transition = rememberInfiniteTransition(label = "rings")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = LinearEasing)),
        label = "ringProgress"
    )
    Canvas(Modifier.size(150.dp)) {
        val base = size.minDimension / 2f
        for (offset in listOf(0f, 0.5f)) {
            val p = (progress + offset) % 1f
            drawCircle(
                color = color.copy(alpha = (1f - p) * 0.35f),
                radius = base * (0.62f + 0.38f * p),
                style = Stroke(width = 3.dp.toPx())
            )
        }
    }
}

@Composable
private fun SpeakingBars(color: Color) {
    val transition = rememberInfiniteTransition(label = "bars")
    val h1 by transition.animateFloat(0.35f, 1f, infiniteRepeatable(tween(420), RepeatMode.Reverse), label = "b1")
    val h2 by transition.animateFloat(0.85f, 0.3f, infiniteRepeatable(tween(520), RepeatMode.Reverse), label = "b2")
    val h3 by transition.animateFloat(0.5f, 0.95f, infiniteRepeatable(tween(460), RepeatMode.Reverse), label = "b3")
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        modifier = Modifier.height(18.dp)
    ) {
        listOf(h1, h2, h3).forEach { factor ->
            Box(
                Modifier
                    .width(3.5.dp)
                    .height((16 * factor).dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(color)
            )
        }
    }
}

@Composable
private fun ListeningDots(color: Color) {
    val transition = rememberInfiniteTransition(label = "dots")
    val a1 by transition.animateFloat(0.25f, 1f, infiniteRepeatable(tween(500), RepeatMode.Reverse), label = "d1")
    val a2 by transition.animateFloat(0.25f, 1f, infiniteRepeatable(tween(500, delayMillis = 150), RepeatMode.Reverse), label = "d2")
    val a3 by transition.animateFloat(0.25f, 1f, infiniteRepeatable(tween(500, delayMillis = 300), RepeatMode.Reverse), label = "d3")
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        listOf(a1, a2, a3).forEach { alpha ->
            Box(Modifier.size(7.dp).clip(CircleShape).background(color.copy(alpha = alpha)))
        }
    }
}

@Composable
private fun RecordingPulse(color: Color) {
    val transition = rememberInfiniteTransition(label = "rec")
    val alpha by transition.animateFloat(0.3f, 1f, infiniteRepeatable(tween(700), RepeatMode.Reverse), label = "recAlpha")
    Box(Modifier.size(12.dp).clip(CircleShape).background(color.copy(alpha = alpha)))
}

@Composable
private fun UpcomingRow(vm: MainViewModel, r: ReminderEntity, onClick: () -> Unit) {
    val z = vm.InstantZoned(r)
    AmiCard(modifier = Modifier.fillMaxWidth(), onClick = onClick, shape = RoundedCornerShape(22.dp)) {
        Row(
            Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.width(56.dp)) {
                Text(
                    "%02d:%02d".format(z.hour, z.minute),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    dayLabel(z.toLocalDate()),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Box(
                Modifier
                    .padding(horizontal = 10.dp)
                    .width(1.dp)
                    .height(38.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(r.text, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(3.dp))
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
            Spacer(Modifier.width(8.dp))
            IconBadge(deliveryIcon(r.deliveryMode), deliveryTint(r.deliveryMode), size = 36.dp, iconSize = 18.dp)
        }
    }
}

private fun countdownText(targetMs: Long): String {
    val diff = targetMs - System.currentTimeMillis()
    if (diff <= 0) return t("maintenant")
    val minutes = diff / 60_000L
    return when {
        minutes < 1 -> t("dans < 1 min")
        minutes < 60 -> tf("dans $minutes min", "in $minutes min", "خلال $minutes د")
        minutes < 24 * 60 -> {
            val h = minutes / 60
            val m = minutes % 60
            if (m == 0L) tf("dans $h h", "in $h h", "خلال $h س") else tf("dans $h h $m", "in $h h $m min", "خلال $h س $m د")
        }
        else -> tf("dans ${minutes / (24 * 60)} j", "in ${minutes / (24 * 60)} d", "خلال ${minutes / (24 * 60)} ي")
    }
}
