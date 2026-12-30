package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
import com.ami.assistant.ui.components.tf
import android.Manifest
import android.app.AlarmManager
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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BatterySaver
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.ami.assistant.BuildConfig
import com.ami.assistant.data.BackupJson
import com.ami.assistant.data.Delivery
import com.ami.assistant.domain.MessageFormatter
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.components.AmiCard
import com.ami.assistant.ui.components.AmiSwitch
import com.ami.assistant.ui.components.AmiSwitchRow
import com.ami.assistant.ui.components.BrandMark
import com.ami.assistant.ui.components.DetailTopBar
import com.ami.assistant.ui.components.GroupCard
import com.ami.assistant.ui.components.GroupLabel
import com.ami.assistant.ui.components.IconBadge
import com.ami.assistant.ui.components.PillChip
import com.ami.assistant.ui.components.PrimaryButton
import com.ami.assistant.ui.components.RowDivider
import com.ami.assistant.ui.components.SecondaryButton
import com.ami.assistant.ui.components.SegmentedPills
import com.ami.assistant.ui.components.SettingRow
import com.ami.assistant.ui.components.deliveryLabel
import com.ami.assistant.ui.theme.Amber
import com.ami.assistant.ui.theme.BrandGradient
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Mint
import com.ami.assistant.ui.theme.Paper
import com.ami.assistant.ui.theme.RoseDanger
import com.ami.assistant.ui.theme.Violet
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalTime

private enum class Section { HOME, WAKE, VOICE, DELIVERY, MEMO, APPEARANCE, DIAGNOSTICS, DATA, ABOUT }

private fun parseSection(route: String?): Section {
    val r = route?.lowercase().orEmpty()
    return when {
        r.isBlank() || r == "settings" || r == "home" -> Section.HOME
        "wake" in r -> Section.WAKE
        "voice" in r || "language" in r -> Section.VOICE
        "deliver" in r || "period" in r -> Section.DELIVERY
        "memo" in r -> Section.MEMO
        "appear" in r || "theme" in r -> Section.APPEARANCE
        "diagn" in r -> Section.DIAGNOSTICS
        "privacy" in r || "data" in r -> Section.DATA
        "about" in r -> Section.ABOUT
        else -> Section.HOME
    }
}

internal data class SystemChecks(
    val mic: Boolean,
    val notif: Boolean,
    val exact: Boolean,
    val fullScreen: Boolean,
    val battery: Boolean,
    val onDevice: Boolean
) {
    val okCount: Int get() = listOf(mic, notif, exact, fullScreen, battery, onDevice).count { it }
    val total: Int get() = 6
}

private fun computeChecks(context: Context): SystemChecks {
    val mic = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    val am = context.getSystemService(AlarmManager::class.java)
    val exact = if (Build.VERSION.SDK_INT >= 31) am?.canScheduleExactAlarms() ?: false else true
    val notif = NotificationManagerCompat.from(context).areNotificationsEnabled()
    val fullScreen = if (Build.VERSION.SDK_INT >= 34) {
        context.getSystemService(NotificationManager::class.java)?.canUseFullScreenIntent() ?: false
    } else true
    val battery = (context.getSystemService(Context.POWER_SERVICE) as? PowerManager)
        ?.isIgnoringBatteryOptimizations(context.packageName) ?: true
    val onDevice = Build.VERSION.SDK_INT >= 31 && SpeechRecognizer.isOnDeviceRecognitionAvailable(context)
    return SystemChecks(mic, notif, exact, fullScreen, battery, onDevice)
}

@Composable
internal fun rememberSystemChecks(): SystemChecks {
    val context = LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { refresh++ }
    return remember(refresh) { computeChecks(context) }
}

// ---------------------------------------------------------------------------
// Settings root: hub + sub-screens
// ---------------------------------------------------------------------------

@Composable
fun SettingsScreen(
    vm: MainViewModel,
    onRequestMic: () -> Boolean,
    initialSection: String? = null,
    onBackToHub: () -> Unit = {}
) {
    var section by remember { mutableStateOf(parseSection(initialSection)) }
    LaunchedEffect(initialSection) {
        if (!initialSection.isNullOrBlank()) section = parseSection(initialSection)
    }
    val checks = rememberSystemChecks()
    val context = LocalContext.current

    BackHandler(enabled = section != Section.HOME) {
        section = Section.HOME
        onBackToHub()
    }

    when (section) {
        Section.HOME -> SettingsHub(vm, checks) { section = it }
        Section.WAKE -> WakeSettingsPage(vm, onRequestMic, checks) { section = Section.HOME; onBackToHub() }
        Section.VOICE -> VoiceSettingsPage(vm) { section = Section.HOME; onBackToHub() }
        Section.DELIVERY -> DeliverySettingsPage(vm) { section = Section.HOME; onBackToHub() }
        Section.MEMO -> MemoSettingsPage(vm) { section = Section.HOME; onBackToHub() }
        Section.APPEARANCE -> AppearanceSettingsPage(vm) { section = Section.HOME; onBackToHub() }
        Section.DIAGNOSTICS -> DiagnosticsPage(checks, onRequestMic) { section = Section.HOME; onBackToHub() }
        Section.DATA -> DataSettingsPage(vm) { section = Section.HOME; onBackToHub() }
        Section.ABOUT -> AboutPage(vm) { section = Section.HOME; onBackToHub() }
    }
}

@Composable
private fun SettingsHub(vm: MainViewModel, checks: SystemChecks, onOpen: (Section) -> Unit) {
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val delivery by vm.deliveryState.collectAsState()
    val snooze by vm.snoozeState.collectAsState()
    val language by vm.languageState.collectAsState()
    val theme by vm.themeState.collectAsState()
    val dynamic by vm.dynamicState.collectAsState()
    val style by vm.styleState.collectAsState()
    val rate by vm.rateState.collectAsState()
    val memoIntro by vm.memoIntroState.collectAsState()
    val memoAutoStop by vm.memoAutoStopState.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(10.dp))
        Text(t("Réglages"), style = MaterialTheme.typography.headlineMedium)
        Text(
            t("Votre assistant, vos règles."),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(16.dp))

        // Brand hero
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(Brush.linearGradient(BrandGradient))
                .drawBehind {
                    drawCircle(Color.White.copy(alpha = 0.08f), radius = size.width * 0.5f, center = Offset(size.width * 0.95f, size.height * 0.0f))
                    drawCircle(Color(0xFFFF9A7A).copy(alpha = 0.22f), radius = size.width * 0.34f, center = Offset(size.width * 0.06f, size.height * 1.1f))
                }
        ) {
            Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                BrandMark(size = 56.dp, gradient = listOf(Color.White.copy(alpha = 0.26f), Color.White.copy(alpha = 0.12f)))
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("Ami", style = MaterialTheme.typography.titleLarge, color = Color.White)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        t("Votre ami de rappels · 100 % hors ligne"),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.86f)
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))
        GroupLabel(t("Assistant"))
        GroupCard {
            SettingRow(
                icon = Icons.Rounded.RecordVoiceOver,
                tint = Violet,
                title = t("Réveil vocal"),
                subtitle = if (wakeEnabled) tf("Écoute active · « $wakePhrase »", "Listening on · « $wakePhrase »", "الاستماع مفعّل · « $wakePhrase »") else tf("Désactivé · phrase « $wakePhrase »", "Off · phrase « $wakePhrase »", "متوقف · العبارة « $wakePhrase »"),
                onClick = { onOpen(Section.WAKE) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.Translate,
                tint = Coral,
                title = t("Voix et langue"),
                subtitle = "${languageName(language)} · ${styleName(style)} · ${"%.1f".format(rate)}×",
                onClick = { onOpen(Section.VOICE) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.NotificationsActive,
                tint = Amber,
                title = t("Livraison et périodes"),
                subtitle = deliveryLabel(delivery) + tf(" · snooze $snooze min", " · snooze $snooze min", " · تأجيل $snooze د"),
                onClick = { onOpen(Section.DELIVERY) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.GraphicEq,
                tint = Mint,
                title = t("Mémo vocal"),
                subtitle = tf("Intro ${onOff(memoIntro)} · arrêt auto ${onOff(memoAutoStop)}", "Intro ${onOff(memoIntro)} · auto-stop ${onOff(memoAutoStop)}", "المقدمة ${onOff(memoIntro)} · إيقاف تلقائي ${onOff(memoAutoStop)}"),
                onClick = { onOpen(Section.MEMO) }
            )
        }

        Spacer(Modifier.height(12.dp))
        GroupLabel(t("Application"))
        GroupCard {
            SettingRow(
                icon = Icons.Rounded.Palette,
                tint = Violet,
                title = t("Apparence"),
                subtitle = themeName(theme) + if (dynamic) tf(" · couleurs dynamiques", " · dynamic colors", " · ألوان ديناميكية") else "",
                onClick = { onOpen(Section.APPEARANCE) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.HealthAndSafety,
                tint = if (checks.okCount == checks.total) Mint else Coral,
                title = t("Diagnostic et fiabilité"),
                subtitle = tf("${checks.okCount}/${checks.total} vérifications OK", "${checks.okCount}/${checks.total} checks OK", "${checks.okCount}/${checks.total} فحوصات ناجحة"),
                onClick = { onOpen(Section.DIAGNOSTICS) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.Lock,
                tint = Mint,
                title = t("Données et confidentialité"),
                subtitle = t("Exporter, importer, effacer"),
                onClick = { onOpen(Section.DATA) }
            )
            RowDivider()
            SettingRow(
                icon = Icons.Rounded.Info,
                tint = Amber,
                title = t("À propos"),
                subtitle = "Ami ${BuildConfig.VERSION_NAME}",
                onClick = { onOpen(Section.ABOUT) }
            )
        }

        Spacer(Modifier.height(20.dp))
        Text(
            t("Tout reste sur votre téléphone. Aucun compte, aucune publicité."),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 6.dp, bottom = 28.dp)
        )
    }
}

// ---------------------------------------------------------------------------
// Hub / shared pieces
// ---------------------------------------------------------------------------

@Composable
private fun SettingsPage(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        DetailTopBar(title, onBack)
        Column(
            Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = content
        )
    }
}

@Composable
private fun AmiTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        singleLine = singleLine,
        textStyle = MaterialTheme.typography.bodyMedium,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
private fun InfoCard(icon: ImageVector, text: String, tint: Color = Amber, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = tint.copy(alpha = 0.11f),
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun StatusPill(ok: Boolean) {
    val tint = if (ok) Mint else RoseDanger
    Surface(shape = RoundedCornerShape(50), color = tint.copy(alpha = 0.14f), contentColor = tint) {
        Row(Modifier.padding(horizontal = 9.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (ok) Icons.Rounded.Check else Icons.Rounded.Close,
                contentDescription = null,
                modifier = Modifier.size(13.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(if (ok) "OK" else t("À régler"), style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun CheckRow(
    icon: ImageVector,
    tint: Color,
    title: String,
    subtitle: String,
    ok: Boolean,
    onClick: (() -> Unit)? = null
) {
    Row(
        Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(icon, tint, size = 40.dp, iconSize = 19.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.width(8.dp))
        StatusPill(ok)
    }
}

@Composable
private fun CounterStepper(
    label: String,
    valueText: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Surface(
            onClick = onMinus,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(38.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("−", style = MaterialTheme.typography.titleMedium)
            }
        }
        Text(
            valueText,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(78.dp)
        )
        Surface(
            onClick = onPlus,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(38.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("+", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

private fun languageName(code: String): String = when (code) {
    "en" -> "English"
    "ar" -> "العربية"
    else -> "Français"
}

private fun styleName(style: String): String = when (style) {
    "SHORT" -> t("Court")
    "CUSTOM" -> t("Personnalisé")
    else -> t("Amical")
}

private fun themeName(mode: Int): String = when (mode) {
    1 -> t("Thème clair")
    2 -> t("Thème sombre")
    else -> t("Thème système")
}

private fun onOff(v: Boolean): String = if (v) tf("activé", "on", "مفعّل") else tf("désactivé", "off", "متوقف")

// ---------------------------------------------------------------------------
// Wake
// ---------------------------------------------------------------------------

@Composable
private fun WakeSettingsPage(vm: MainViewModel, onRequestMic: () -> Boolean, checks: SystemChecks, onBack: () -> Unit) {
    val context = LocalContext.current
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val beep by vm.beepState.collectAsState()
    var phraseInput by remember(wakePhrase) { mutableStateOf(wakePhrase) }

    SettingsPage(t("Réveil vocal"), onBack) {
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconBadge(Icons.Rounded.RecordVoiceOver, Violet, size = 46.dp, iconSize = 22.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(t("Écoute en arrière-plan"), style = MaterialTheme.typography.titleMedium)
                        Text(
                            when {
                                wakeEnabled && checks.mic -> t("Ami vous écoute en veille")
                                wakeEnabled -> t("Microphone requis")
                                else -> t("Désactivée")
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (wakeEnabled && checks.mic) Mint else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AmiSwitch(wakeEnabled) { v ->
                        if (v && !checks.mic) {
                            onRequestMic()
                            vm.setWakeEnabled(true)
                        } else vm.setWakeEnabled(v)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    tf("Dites simplement « $wakePhrase » pour réveiller Ami, même application fermée. La reconnaissance se fait sur votre téléphone, sans modèle à télécharger.", "Just say « $wakePhrase » to wake Ami, even with the app closed. Recognition happens on your phone, with no model to download.", "قل فقط « $wakePhrase » لإيقاظ أمي، حتى والتطبيق مغلق. يتم التعرّف على هاتفك دون تنزيل أي نموذج."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Phrase de réveil"))
        GroupCard {
            Column(Modifier.padding(vertical = 12.dp)) {
                AmiTextField(
                    value = phraseInput,
                    onValueChange = { phraseInput = it },
                    label = t("Phrase de réveil"),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PrimaryButton(
                        text = t("Enregistrer"),
                        onClick = {
                            val cleaned = phraseInput.trim().ifBlank { "salut ami" }
                            vm.setWakePhrase(cleaned)
                            Toast.makeText(context, tf("Phrase enregistrée : « $cleaned »", "Phrase saved: « $cleaned »", "تم حفظ العبارة: « $cleaned »"), Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f),
                        enabled = phraseInput.isNotBlank()
                    )
                    SecondaryButton(
                        text = t("Réinitialiser"),
                        onClick = {
                            phraseInput = "salut ami"
                            vm.setWakePhrase("salut ami")
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(8.dp))
                RowDivider()
                AmiSwitchRow(
                    title = t("Bip et vibration"),
                    checked = beep,
                    onCheckedChange = { vm.setBeep(it) },
                    subtitle = t("Quand Ami vous entend"),
                    icon = Icons.Rounded.VolumeUp,
                    iconTint = Amber
                )
            }
        }

        GroupLabel(t("Autorisations"))
        GroupCard {
            CheckRow(
                icon = Icons.Rounded.Mic,
                tint = Violet,
                title = t("Microphone"),
                subtitle = t("Pour parler à Ami et enregistrer des mémos"),
                ok = checks.mic,
                onClick = { if (!checks.mic) onRequestMic() else openAppSettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.BatterySaver,
                tint = Mint,
                title = t("Batterie non bridée"),
                subtitle = if (checks.battery) t("Ami est exempté de l'optimisation") else t("Peut couper l'écoute en arrière-plan"),
                ok = checks.battery,
                onClick = { openBatterySettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.Notifications,
                tint = Amber,
                title = t("Notifications"),
                subtitle = t("Pour la notification d'écoute et les rappels"),
                ok = checks.notif,
                onClick = { openAppSettings(context) }
            )
        }

        InfoCard(
            icon = Icons.Rounded.Lightbulb,
            text = t("Astuce fiabilité : sur Xiaomi, Samsung, Huawei, OPPO ou vivo, ajoutez Ami aux exceptions d'économie de batterie pour que l'écoute ne soit pas coupée en arrière-plan.")
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton(
                text = t("Batterie"),
                onClick = { openBatterySettings(context) },
                modifier = Modifier.weight(1f),
                icon = Icons.Rounded.BatterySaver
            )
            SecondaryButton(
                text = t("Autorisations"),
                onClick = { openAppSettings(context) },
                modifier = Modifier.weight(1f),
                icon = Icons.Rounded.Settings
            )
        }

        InfoCard(
            icon = Icons.Rounded.AutoAwesome,
            text = t("Moyens de réveil toujours disponibles : la tuile « Parler à Ami » dans les réglages rapides, la notification d'écoute, l'icône de l'application et l'assistant système."),
            tint = Violet
        )
    }
}

// ---------------------------------------------------------------------------
// Voice & language
// ---------------------------------------------------------------------------

@Composable
private fun VoiceSettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val language by vm.languageState.collectAsState()
    val rate by vm.rateState.collectAsState()
    val style by vm.styleState.collectAsState()
    val customTemplate by vm.customTemplateState.collectAsState()
    val alwaysConfirm by vm.confirmState.collectAsState()
    val repeat by vm.repeatState.collectAsState()
    var customInput by remember(customTemplate) { mutableStateOf(customTemplate) }

    val preview = runCatching {
        MessageFormatter.format("appeler maman", language, style, if (style == "CUSTOM") customInput.ifBlank { customTemplate } else customTemplate)
    }.getOrDefault("appeler maman")

    SettingsPage(t("Voix et langue"), onBack) {
        GroupLabel(t("Langue de l'assistant"))
        GroupCard {
            Column(Modifier.padding(vertical = 12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PillChip("Français", language == "fr", { vm.setLanguage("fr") }, Modifier.weight(1f))
                    PillChip("English", language == "en", { vm.setLanguage("en") }, Modifier.weight(1f))
                    PillChip("العربية", language == "ar", { vm.setLanguage("ar") }, Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    t("Langue comprise à la voix et à l'écrit, et langue de la voix d'Ami."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Voix"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    tf("Vitesse de la voix : ${"%.1f".format(rate)}×", "Voice speed: ${"%.1f".format(rate)}×", "سرعة الصوت: ${"%.1f".format(rate)}×"),
                    style = MaterialTheme.typography.titleMedium
                )
                androidx.compose.material3.Slider(
                    value = rate,
                    onValueChange = { vm.setRate(it) },
                    valueRange = 0.6f..1.6f
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(t("Lent"), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.weight(1f))
                    Text(t("Rapide"), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(12.dp))
                SecondaryButton(
                    text = t("Tester la voix"),
                    onClick = { vm.testVoice() },
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Rounded.PlayArrow
                )
                Spacer(Modifier.height(10.dp))
                CounterStepper(
                    label = t("Répéter l'annonce vocale"),
                    valueText = "×$repeat",
                    onMinus = { vm.setRepeat((repeat - 1).coerceAtLeast(1)) },
                    onPlus = { vm.setRepeat((repeat + 1).coerceAtMost(3)) }
                )
            }
        }

        GroupLabel(t("Style des messages livrés"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                SegmentedPills(
                    options = listOf(t("Amical"), t("Court"), t("Personnalisé")),
                    selectedIndex = when (style) {
                        "SHORT" -> 1
                        "CUSTOM" -> 2
                        else -> 0
                    },
                    onSelect = { index ->
                        vm.setStyle(
                            when (index) {
                                1 -> "SHORT"
                                2 -> "CUSTOM"
                                else -> "FRIENDLY"
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                if (style == "CUSTOM") {
                    Spacer(Modifier.height(12.dp))
                    AmiTextField(
                        value = customInput,
                        onValueChange = { customInput = it },
                        label = t("Modèle personnalisé — utilisez {task}"),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    PrimaryButton(
                        text = t("Enregistrer le modèle"),
                        onClick = { vm.setCustomTemplate(customInput) },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = customInput.isNotBlank()
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    t("APERÇU"),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    BrandMark(size = 26.dp)
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp, bottomStart = 6.dp, bottomEnd = 18.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ) {
                        Text(
                            "« $preview »",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        GroupLabel(t("Comportement"))
        GroupCard {
            AmiSwitchRow(
                title = t("Toujours demander confirmation"),
                checked = alwaysConfirm,
                onCheckedChange = { vm.setAlwaysConfirm(it) },
                subtitle = t("Ami demande « Confirmer ? » avant de créer un rappel"),
                icon = Icons.Rounded.Shield,
                iconTint = Mint
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Delivery & periods
// ---------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DeliverySettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val delivery by vm.deliveryState.collectAsState()
    val snooze by vm.snoozeState.collectAsState()
    val silent by vm.silentState.collectAsState()
    val followTz by vm.followTzState.collectAsState()
    val notifSound by vm.notifSoundState.collectAsState()
    val usePeriods by vm.periodsState.collectAsState()
    val morning by vm.morningState.collectAsState()
    val afternoon by vm.afternoonState.collectAsState()
    val evening by vm.eveningState.collectAsState()
    val night by vm.nightState.collectAsState()
    var picking by remember { mutableStateOf<String?>(null) }

    SettingsPage(t("Livraison et périodes"), onBack) {
        GroupLabel(t("Mode de livraison par défaut"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DeliveryChoice(t("Notification"), Icons.Rounded.Notifications, delivery == Delivery.NOTIFICATION, Mint, Modifier.weight(1f)) { vm.setDelivery(Delivery.NOTIFICATION) }
                    DeliveryChoice(t("Voix"), Icons.Rounded.VolumeUp, delivery == Delivery.SPOKEN, Violet, Modifier.weight(1f)) { vm.setDelivery(Delivery.SPOKEN) }
                    DeliveryChoice(t("Appel"), Icons.Rounded.Call, delivery == Delivery.CALL, Coral, Modifier.weight(1f)) { vm.setDelivery(Delivery.CALL) }
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    when (delivery) {
                        Delivery.CALL -> t("Ami vous appelle en plein écran, avec une sonnerie et une voix.")
                        Delivery.SPOKEN -> t("Ami annonce le rappel à voix haute.")
                        else -> t("Une notification discrète, avec le son de votre choix.")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Report et discrétion"))
        GroupCard {
            Column(Modifier.padding(vertical = 12.dp)) {
                CounterStepper(
                    label = t("Snooze par défaut"),
                    valueText = "$snooze min",
                    onMinus = { vm.setSnooze((snooze - 5).coerceAtLeast(1)) },
                    onPlus = { vm.setSnooze((snooze + 5).coerceAtMost(240)) }
                )
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(5, 10, 15, 30).forEach { m ->
                        PillChip("$m min", snooze == m, { vm.setSnooze(m) }, Modifier.weight(1f))
                    }
                }
                Spacer(Modifier.height(8.dp))
                RowDivider()
                AmiSwitchRow(
                    title = t("Respecter le mode silencieux"),
                    checked = silent,
                    onCheckedChange = { vm.setSilent(it) },
                    subtitle = t("Pas de son ni de voix quand le téléphone est en silencieux"),
                    icon = Icons.Rounded.NotificationsOff,
                    iconTint = MaterialTheme.colorScheme.primary
                )
                RowDivider()
                AmiSwitchRow(
                    title = t("Son des notifications"),
                    checked = notifSound,
                    onCheckedChange = { vm.setNotifSound(it) },
                    subtitle = t("Jouer un son pour les rappels en notification"),
                    icon = Icons.Rounded.Notifications,
                    iconTint = Amber
                )
                RowDivider()
                AmiSwitchRow(
                    title = t("Suivre le fuseau horaire"),
                    checked = followTz,
                    onCheckedChange = { vm.setFollowTz(it) },
                    subtitle = t("Les rappels récurrents s'adaptent si vous voyagez"),
                    icon = Icons.Rounded.Alarm,
                    iconTint = Mint
                )
            }
        }

        GroupLabel(t("Périodes par défaut"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(t("Utiliser ces heures"), style = MaterialTheme.typography.titleMedium)
                        Text(
                            t("Pour « ce matin », « cet après-midi », « ce soir », « cette nuit » sans heure précise."),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    AmiSwitch(usePeriods) { vm.setUsePeriods(it) }
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TimeTile(t("Matin"), morning, "08:00", Modifier.weight(1f)) { picking = "morning" }
                    TimeTile(t("Après-midi"), afternoon, "14:00", Modifier.weight(1f)) { picking = "afternoon" }
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TimeTile(t("Soir"), evening, "20:00", Modifier.weight(1f)) { picking = "evening" }
                    TimeTile(t("Nuit"), night, "22:00", Modifier.weight(1f)) { picking = "night" }
                }
            }
        }
    }

    when (picking) {
        "morning" -> PeriodPickerDialog(t("Matin"), morning, { picking = null }) { v -> vm.setMorning(v) }
        "afternoon" -> PeriodPickerDialog(t("Après-midi"), afternoon, { picking = null }) { v -> vm.setAfternoon(v) }
        "evening" -> PeriodPickerDialog(t("Soir"), evening, { picking = null }) { v -> vm.setEvening(v) }
        "night" -> PeriodPickerDialog(t("Nuit"), night, { picking = null }) { v -> vm.setNight(v) }
    }
}

@Composable
private fun DeliveryChoice(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    tint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = if (selected) tint.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        contentColor = if (selected) tint else MaterialTheme.colorScheme.onSurfaceVariant,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) tint else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
    ) {
        Column(
            Modifier.fillMaxWidth().padding(vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(22.dp))
            Spacer(Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}

@Composable
private fun TimeTile(
    label: String,
    value: String,
    fallback: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val pretty = runCatching { LocalTime.parse(value).let { "%02d:%02d".format(it.hour, it.minute) } }.getOrDefault(fallback)
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconBadge(Icons.Rounded.Alarm, MaterialTheme.colorScheme.primary, size = 34.dp, iconSize = 18.dp)
            Spacer(Modifier.width(8.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                Text(pretty, style = MaterialTheme.typography.titleMedium, maxLines = 1)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PeriodPickerDialog(
    title: String,
    initial: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    val parsed = runCatching { LocalTime.parse(initial) }.getOrDefault(LocalTime.of(8, 0))
    val state = rememberTimePickerState(initialHour = parsed.hour, initialMinute = parsed.minute, is24Hour = true)
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(30.dp), color = MaterialTheme.colorScheme.surface) {
            Column(
                Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Période · $title", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(12.dp))
                TimePicker(state)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text(t("Annuler")) }
                    Spacer(Modifier.width(4.dp))
                    Button(
                        onClick = {
                            onConfirm("%02d:%02d".format(state.hour, state.minute))
                            onDismiss()
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) { Text("OK") }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Voice memo
// ---------------------------------------------------------------------------

@Composable
private fun MemoSettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val memoIntro by vm.memoIntroState.collectAsState()
    val memoAutoStop by vm.memoAutoStopState.collectAsState()

    SettingsPage(t("Mémo vocal"), onBack) {
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconBadge(Icons.Rounded.GraphicEq, Amber, size = 46.dp, iconSize = 22.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(t("Votre voix, au bon moment"), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    t("Enregistrez un court message sur l'accueil, puis dites quand le lire. Ami le rejoue à l'heure dite, comme un rappel personnel."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Lecture"))
        GroupCard {
            AmiSwitchRow(
                title = t("Introduction vocale"),
                checked = memoIntro,
                onCheckedChange = { vm.setMemoIntro(it) },
                subtitle = t("Annoncer « Voici votre mémo vocal » avant la lecture"),
                icon = Icons.Rounded.PlayArrow,
                iconTint = Violet
            )
            RowDivider()
            AmiSwitchRow(
                title = t("Arrêt automatique"),
                checked = memoAutoStop,
                onCheckedChange = { vm.setMemoAutoStop(it) },
                subtitle = t("Arrêter l'enregistrement après quelques secondes de silence"),
                icon = Icons.Rounded.Mic,
                iconTint = Coral
            )
        }

        InfoCard(
            icon = Icons.Rounded.Lightbulb,
            text = t("Sur l'accueil, touchez « Enregistrer un mémo vocal », parlez, puis « Arrêter ». Ami vous demande alors quand le lire (par exemple « demain à 8 h »). Le mémo est stocké uniquement sur votre téléphone.")
        )
    }
}

// ---------------------------------------------------------------------------
// Appearance
// ---------------------------------------------------------------------------

@Composable
private fun AppearanceSettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val theme by vm.themeState.collectAsState()
    val dynamic by vm.dynamicState.collectAsState()

    SettingsPage(t("Apparence"), onBack) {
        GroupLabel(t("Thème"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ThemeChoice(t("Système"), theme == 0, null, Modifier.weight(1f)) { vm.setTheme(0) }
                    ThemeChoice(t("Clair"), theme == 1, false, Modifier.weight(1f)) { vm.setTheme(1) }
                    ThemeChoice(t("Sombre"), theme == 2, true, Modifier.weight(1f)) { vm.setTheme(2) }
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    t("Le thème système suit le réglage clair/sombre de votre téléphone."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Couleurs"))
        GroupCard {
            AmiSwitchRow(
                title = t("Couleurs dynamiques (Material You)"),
                checked = dynamic,
                onCheckedChange = { vm.setDynamic(it) },
                subtitle = t("Android 12+ · remplace la palette Ami par celle de votre fond d'écran"),
                icon = Icons.Rounded.Palette,
                iconTint = Violet
            )
        }

        InfoCard(
            icon = Icons.Rounded.AutoAwesome,
            text = t("La palette Ami — violet royal et corail — est pensée pour rester douce le jour et reposante la nuit. Désactivez les couleurs dynamiques pour la retrouver à chaque lancement."),
            tint = Violet
        )
    }
}

@Composable
private fun ThemeChoice(
    label: String,
    selected: Boolean,
    dark: Boolean?,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
    ) {
        Column(
            Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Mini phone preview
            val bg = when (dark) {
                true -> Color(0xFF161329)
                false -> Paper
                null -> Color(0xFF6E6A8A)
            }
            val card = when (dark) {
                true -> Color(0xFF282343)
                false -> Color.White
                null -> Color(0xFFB9B5D0)
            }
            val accent = when (dark) {
                true -> Color(0xFFB7ACFF)
                else -> Violet
            }
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(bg)
                    .padding(8.dp)
            ) {
                Column(Modifier.fillMaxSize()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(12.dp).clip(CircleShape).background(accent))
                        Spacer(Modifier.width(5.dp))
                        Box(Modifier.height(5.dp).width(28.dp).clip(RoundedCornerShape(50)).background(card))
                    }
                    Spacer(Modifier.height(7.dp))
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(18.dp)
                            .clip(RoundedCornerShape(7.dp))
                            .background(card)
                    )
                    Spacer(Modifier.height(5.dp))
                    Box(
                        Modifier
                            .fillMaxWidth(0.65f)
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(accent.copy(alpha = 0.55f))
                    )
                }
                if (selected) {
                    Box(
                        Modifier
                            .size(20.dp)
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.Check,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Diagnostics
// ---------------------------------------------------------------------------

@Composable
private fun DiagnosticsPage(checks: SystemChecks, onRequestMic: () -> Boolean, onBack: () -> Unit) {
    val context = LocalContext.current

    SettingsPage(t("Diagnostic et fiabilité"), onBack) {
        // Summary hero
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(
                    if (checks.okCount == checks.total) {
                        Brush.linearGradient(listOf(Color(0xFF22C7A0), Color(0xFF14947A), Color(0xFF0E6E66)))
                    } else {
                        Brush.linearGradient(BrandGradient)
                    }
                )
        ) {
            Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "${checks.okCount}/${checks.total}",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White
                    )
                    Text(
                        if (checks.okCount == checks.total) t("Tout est prêt pour des rappels à l'heure")
                        else t("Quelques réglages à vérifier pour une fiabilité maximale"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
                Spacer(Modifier.width(12.dp))
                IconBadge(
                    Icons.Rounded.HealthAndSafety,
                    Color.White,
                    size = 52.dp,
                    iconSize = 26.dp,
                    background = Color.White.copy(alpha = 0.18f)
                )
            }
        }

        GroupLabel(t("Vérifications"))
        GroupCard {
            CheckRow(
                icon = Icons.Rounded.Notifications,
                tint = Mint,
                title = t("Notifications"),
                subtitle = if (checks.notif) t("Activées") else t("Désactivées — touchez pour ouvrir les réglages"),
                ok = checks.notif,
                onClick = { openAppSettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.Alarm,
                tint = Amber,
                title = t("Alarmes exactes"),
                subtitle = if (checks.exact) t("Autorisées — rappels à l'heure") else t("Non autorisées — retards possibles"),
                ok = checks.exact,
                onClick = { openExactAlarmSettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.NotificationsActive,
                tint = Violet,
                title = t("Écran plein écran"),
                subtitle = if (checks.fullScreen) t("Autorisé pour les appels Ami") else t("Non autorisé (Android 14+)"),
                ok = checks.fullScreen,
                onClick = { openAppSettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.BatterySaver,
                tint = Mint,
                title = t("Économie de batterie"),
                subtitle = if (checks.battery) t("Ami exempté") else t("Peut tuer l'écoute et retarder les rappels"),
                ok = checks.battery,
                onClick = { openBatterySettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.RecordVoiceOver,
                tint = Violet,
                title = t("Reconnaissance sur l'appareil"),
                subtitle = if (checks.onDevice) t("Disponible (hors ligne)") else t("Non disponible — repli système"),
                ok = checks.onDevice,
                onClick = { openAppSettings(context) }
            )
            RowDivider()
            CheckRow(
                icon = Icons.Rounded.Mic,
                tint = Coral,
                title = t("Microphone"),
                subtitle = if (checks.mic) t("Autorisé") else t("Non autorisé — touchez pour autoriser"),
                ok = checks.mic,
                onClick = { if (!checks.mic) onRequestMic() else openAppSettings(context) }
            )
        }

        InfoCard(
            icon = Icons.Rounded.Lightbulb,
            text = t("Si un rappel arrive en retard ou si le réveil vocal ne répond plus, touchez la ligne correspondante pour ouvrir le bon réglage Android. Revenez ici : l'état se met à jour automatiquement.")
        )
    }
}

// ---------------------------------------------------------------------------
// Data & privacy
// ---------------------------------------------------------------------------

@Composable
private fun DataSettingsPage(vm: MainViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var confirmDeleteAll by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        val json = vm.pendingExportJson
        if (uri != null && json != null) {
            scope.launch {
                runCatching {
                    withContext(Dispatchers.IO) {
                        context.contentResolver.openOutputStream(uri)?.use { it.write(json.toByteArray()) }
                    }
                    Toast.makeText(context, t("Sauvegarde exportée."), Toast.LENGTH_SHORT).show()
                }.onFailure { Toast.makeText(context, t("Export impossible."), Toast.LENGTH_LONG).show() }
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
                else Toast.makeText(context, t("Fichier illisible."), Toast.LENGTH_LONG).show()
            }
        }
    }

    SettingsPage(t("Données et confidentialité"), onBack) {
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconBadge(Icons.Rounded.Lock, Mint, size = 46.dp, iconSize = 22.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(t("Vos données restent chez vous"), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    t("Rappels, mémos vocaux, historique et réglages sont stockés uniquement sur cet appareil. Aucun compte, aucun envoi sur internet."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        GroupLabel(t("Sauvegarde"))
        AmiCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    t("Exportez vos rappels en JSON pour les sauvegarder ou les transférer vers un autre téléphone. Le format reste compatible avec les sauvegardes Ami précédentes."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                PrimaryButton(
                    text = t("Exporter en JSON"),
                    onClick = {
                        scope.launch {
                            val json = BackupJson.export(vm.services.repository.allOnce())
                            vm.pendingExportJson = json
                            exportLauncher.launch("ami-backup.json")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Rounded.FileUpload
                )
                SecondaryButton(
                    text = t("Importer une sauvegarde"),
                    onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Rounded.FileDownload
                )
            }
        }

        GroupLabel(t("Zone sensible"))
        AmiCard(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
            border = false
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(t("Tout effacer"), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                Spacer(Modifier.height(4.dp))
                Text(
                    t("Supprime définitivement les rappels, l'historique, les mémos et les réglages de cet appareil."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                )
                Spacer(Modifier.height(12.dp))
                Surface(
                    onClick = { confirmDeleteAll = true },
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.padding(vertical = 14.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(t("Supprimer toutes les données"), style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }

    if (confirmDeleteAll) {
        AlertDialog(
            onDismissRequest = { confirmDeleteAll = false },
            title = { Text(t("Supprimer toutes les données ?")) },
            text = { Text(t("Rappels, historique, mémos et réglages seront effacés définitivement. Exportez d'abord une sauvegarde si besoin.")) },
            confirmButton = {
                TextButton(onClick = {
                    vm.deleteAllData()
                    confirmDeleteAll = false
                }) { Text(t("Tout supprimer"), color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmDeleteAll = false }) { Text(t("Annuler")) } }
        )
    }
}

// ---------------------------------------------------------------------------
// About
// ---------------------------------------------------------------------------

@Composable
private fun AboutPage(vm: MainViewModel, onBack: () -> Unit) {
    SettingsPage(t("À propos"), onBack) {
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(30.dp))
                .background(Brush.linearGradient(BrandGradient))
                .drawBehind {
                    drawCircle(Color.White.copy(alpha = 0.08f), radius = size.width * 0.52f, center = Offset(size.width * 0.98f, size.height * 0.1f))
                    drawCircle(Color(0xFFFF9A7A).copy(alpha = 0.24f), radius = size.width * 0.36f, center = Offset(size.width * 0.05f, size.height * 1.08f))
                }
        ) {
            Column(
                Modifier.fillMaxWidth().padding(vertical = 26.dp, horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                BrandMark(size = 78.dp, gradient = listOf(Color.White.copy(alpha = 0.26f), Color.White.copy(alpha = 0.12f)))
                Spacer(Modifier.height(14.dp))
                Text("Ami", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                Text(
                    "Version ${BuildConfig.VERSION_NAME}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.82f)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    t("Votre ami de rappels, à l'écoute jour et nuit."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center
                )
            }
        }

        GroupLabel(t("Ce que sait faire Ami"))
        GroupCard {
            AboutFeature(Icons.Rounded.RecordVoiceOver, Violet, t("Réveil vocal hors ligne"), t("Dites « salut ami » à tout moment, même application fermée."))
            RowDivider()
            AboutFeature(Icons.Rounded.Translate, Coral, "Français, English, العربية", t("Comprend vos demandes à la voix comme à l'écrit."))
            RowDivider()
            AboutFeature(Icons.Rounded.GraphicEq, Amber, t("Mémos vocaux"), t("Enregistrez votre voix et faites-la rejouer à l'heure dite."))
            RowDivider()
            AboutFeature(Icons.Rounded.Lock, Mint, t("100 % local"), t("Aucun compte, aucune publicité, aucune donnée envoyée."))
        }

        SecondaryButton(
            text = t("Revoir l'introduction"),
            onClick = { vm.replayOnboarding() },
            modifier = Modifier.fillMaxWidth(),
            icon = Icons.Rounded.RestartAlt
        )

        Text(
            t("Conçu avec soin, pour vous simplifier la vie."),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp, bottom = 8.dp)
        )
    }
}

@Composable
private fun AboutFeature(icon: ImageVector, tint: Color, title: String, text: String) {
    Row(Modifier.padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBadge(icon, tint, size = 40.dp, iconSize = 19.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

// ---------------------------------------------------------------------------
// System settings helpers
// ---------------------------------------------------------------------------

internal fun openAppSettings(context: Context) {
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    runCatching { context.startActivity(intent) }
}

internal fun openExactAlarmSettings(context: Context) {
    if (Build.VERSION.SDK_INT >= 31) {
        val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:${context.packageName}"))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (runCatching { context.startActivity(intent) }.isSuccess) return
    }
    openAppSettings(context)
}

internal fun openBatterySettings(context: Context) {
    val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:${context.packageName}"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    if (runCatching { context.startActivity(intent) }.isFailure) {
        runCatching {
            context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }
}

@Suppress("unused")
private val KeepFontWeight = FontWeight.Bold
