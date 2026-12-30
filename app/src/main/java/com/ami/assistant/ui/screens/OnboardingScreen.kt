package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.BatterySaver
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.components.BrandMark
import com.ami.assistant.ui.components.IconBadge
import com.ami.assistant.ui.theme.Amber
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Mint
import com.ami.assistant.ui.theme.Violet
import com.ami.assistant.ui.theme.VioletNight
import kotlinx.coroutines.launch

private val OnboardBg = listOf(Color(0xFF1B1259), Color(0xFF3525B0), Color(0xFF5A45E8))
private val WarmMark = listOf(Color(0xFFFFB36B), Color(0xFFFF8A63), Color(0xFFF25B7E))

@Composable
fun OnboardingScreen(vm: MainViewModel, onRequestMic: () -> Boolean) {
    val pager = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()
    val checks = rememberSystemChecks()
    val context = LocalContext.current

    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(OnboardBg))
            .drawBehind {
                drawCircle(Color(0xFF9A7BFF).copy(alpha = 0.35f), radius = size.width * 0.7f, center = Offset(size.width * 0.05f, size.height * 0.02f))
                drawCircle(Color(0xFFFF8A6B).copy(alpha = 0.28f), radius = size.width * 0.6f, center = Offset(size.width * 1.02f, size.height * 0.98f))
                drawCircle(Color.White.copy(alpha = 0.06f), radius = size.width * 0.45f, center = Offset(size.width * 0.9f, size.height * 0.38f))
            }
    ) {
        Column(Modifier.fillMaxSize().systemBarsPadding()) {
            // Top bar
            Row(
                Modifier.fillMaxWidth().padding(start = 22.dp, end = 14.dp, top = 8.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BrandMark(
                    size = 38.dp,
                    gradient = listOf(Color.White.copy(alpha = 0.24f), Color.White.copy(alpha = 0.10f))
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "Ami",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = { vm.finishOnboarding() }) {
                    Text(t("Passer"), color = Color.White.copy(alpha = 0.82f), style = MaterialTheme.typography.labelLarge)
                }
            }

            HorizontalPager(
                state = pager,
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) { page ->
                when (page) {
                    0 -> WelcomePage(vm)
                    1 -> PermissionPage(checks, onRequestMic, context)
                    else -> WakePage(vm, checks, onRequestMic)
                }
            }

            // Dots
            Row(
                Modifier.fillMaxWidth().padding(top = 6.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0..2) {
                    val active = pager.currentPage == i
                    val w by animateColorAsState(
                        if (active) Color.White else Color.White.copy(alpha = 0.35f),
                        label = "dotColor"
                    )
                    Box(
                        Modifier
                            .padding(horizontal = 4.dp)
                            .size(width = if (active) 28.dp else 9.dp, height = 9.dp)
                            .clip(RoundedCornerShape(50))
                            .background(w)
                    )
                }
            }
            Spacer(Modifier.height(16.dp))

            // Bottom actions
            val page = pager.currentPage
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 22.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (page > 0) {
                    Surface(
                        onClick = { scope.launch { pager.animateScrollToPage(page - 1) } },
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.16f),
                        contentColor = Color.White,
                        modifier = Modifier.weight(1f).height(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(t("Précédent"), style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
                Button(
                    onClick = {
                        if (page < 2) scope.launch { pager.animateScrollToPage(page + 1) }
                        else vm.finishOnboarding()
                    },
                    modifier = Modifier.weight(if (page > 0) 1.7f else 1f).height(56.dp),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = VioletNight
                    )
                ) {
                    Text(
                        if (page < 2) t("Continuer") else t("C'est parti !"),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    if (page == 2) {
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(19.dp))
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
        }
    }
}

// ---------------------------------------------------------------------------
// Page 1 — Welcome + language
// ---------------------------------------------------------------------------

@Composable
private fun WelcomePage(vm: MainViewModel) {
    val language by vm.languageState.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))
        BrandMark(size = 104.dp, gradient = WarmMark)
        Spacer(Modifier.height(18.dp))
        Text(
            t("Bienvenue dans Ami"),
            style = MaterialTheme.typography.displaySmall,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            t("Votre ami de rappels, 100 % hors ligne. Parlez-lui, il s'occupe du reste."),
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White.copy(alpha = 0.86f),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(20.dp))
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White.copy(alpha = 0.10f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    t("CHOISISSEZ VOTRE LANGUE"),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f),
                    letterSpacing = 1.1.sp,
                    modifier = Modifier.padding(start = 4.dp, bottom = 10.dp)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LangPill("Français", language == "fr", Modifier.weight(1f)) { vm.setLanguage("fr") }
                    LangPill("English", language == "en", Modifier.weight(1f)) { vm.setLanguage("en") }
                    LangPill("العربية", language == "ar", Modifier.weight(1f)) { vm.setLanguage("ar") }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        FeatureRow(Icons.Rounded.Mic, t("Parlez ou écrivez"), t("« Rappelle-moi d'appeler maman demain à 18 h » — Ami comprend et programme."))
        Spacer(Modifier.height(10.dp))
        FeatureRow(Icons.Rounded.NotificationsActive, t("À l'heure, toujours"), t("Notification, voix ou faux appel : vos rappels arrivent même téléphone verrouillé."))
        Spacer(Modifier.height(10.dp))
        FeatureRow(Icons.Rounded.Lock, t("Rien ne quitte votre téléphone"), t("Aucun compte, aucune publicité, aucune donnée envoyée sur internet."))
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun LangPill(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val bg by animateColorAsState(if (selected) Color.White else Color.White.copy(alpha = 0.08f), label = "langBg")
    val fg by animateColorAsState(if (selected) VioletNight else Color.White, label = "langFg")
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = bg,
        contentColor = fg,
        border = if (selected) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
        modifier = modifier
    ) {
        Box(Modifier.padding(vertical = 10.dp, horizontal = 6.dp), contentAlignment = Alignment.Center) {
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun FeatureRow(icon: ImageVector, title: String, text: String) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            IconBadge(icon, Color.White, size = 42.dp, iconSize = 21.dp, background = Color.White.copy(alpha = 0.14f))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = Color.White)
                Spacer(Modifier.height(2.dp))
                Text(text, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.76f))
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Page 2 — Permissions
// ---------------------------------------------------------------------------

@Composable
private fun PermissionPage(checks: SystemChecks, onRequestMic: () -> Boolean, context: Context) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))
        Text(
            t("Autorisez l'essentiel"),
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            t("Quelques accès pour des rappels fiables. Vous pourrez tout ajuster plus tard."),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.82f),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(18.dp))

        PermCard(
            icon = Icons.Rounded.Mic,
            title = t("Microphone"),
            desc = t("Pour parler à Ami et enregistrer des mémos vocaux."),
            ok = checks.mic
        ) { if (!checks.mic) onRequestMic() else openAppSettings(context) }
        Spacer(Modifier.height(10.dp))
        PermCard(
            icon = Icons.Rounded.Notifications,
            title = t("Notifications"),
            desc = t("Pour recevoir vos rappels à l'heure dite."),
            ok = checks.notif
        ) { openAppSettings(context) }
        Spacer(Modifier.height(10.dp))
        PermCard(
            icon = Icons.Rounded.Alarm,
            title = t("Alarmes exactes"),
            desc = t("Pour des rappels à la minute près, sans retard."),
            ok = checks.exact
        ) { openExactAlarmSettings(context) }
        Spacer(Modifier.height(10.dp))
        PermCard(
            icon = Icons.Rounded.BatterySaver,
            title = t("Batterie non bridée"),
            desc = t("Pour que l'écoute « salut ami » ne soit pas coupée en arrière-plan."),
            ok = checks.battery
        ) { openBatterySettings(context) }

        Spacer(Modifier.height(14.dp))
        Text(
            t("Vous pourrez tout ajuster plus tard dans Réglages → Diagnostic et fiabilité."),
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.7f),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun PermCard(icon: ImageVector, title: String, desc: String, ok: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = if (ok) 0.14f else 0.10f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = if (ok) 0.22f else 0.12f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            IconBadge(
                icon,
                if (ok) Mint else Color.White,
                size = 42.dp,
                iconSize = 21.dp,
                background = if (ok) Mint.copy(alpha = 0.20f) else Color.White.copy(alpha = 0.14f)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = Color.White)
                Spacer(Modifier.height(2.dp))
                Text(desc, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.74f))
            }
            Spacer(Modifier.width(8.dp))
            if (ok) {
                Box(
                    Modifier.size(34.dp).clip(CircleShape).background(Mint.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Check, contentDescription = t("Autorisé"), tint = Mint, modifier = Modifier.size(18.dp))
                }
            } else {
                Surface(
                    onClick = onClick,
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    contentColor = VioletNight
                ) {
                    Text(
                        t("Autoriser"),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Page 3 — Wake word
// ---------------------------------------------------------------------------

@Composable
private fun WakePage(vm: MainViewModel, checks: SystemChecks, onRequestMic: () -> Boolean) {
    val wakeEnabled by vm.wakeEnabledState.collectAsState()
    val wakePhrase by vm.wakePhraseState.collectAsState()
    val context = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))
        BrandMark(size = 80.dp, gradient = listOf(Color.White.copy(alpha = 0.24f), Color.White.copy(alpha = 0.10f)))
        Spacer(Modifier.height(16.dp))
        Text(
            t("Réveillez Ami à la voix"),
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            t("Dites simplement votre phrase à tout moment — même application fermée."),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.82f),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(18.dp))
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White.copy(alpha = 0.12f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                Modifier.padding(horizontal = 18.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    t("VOTRE PHRASE DE RÉVEIL"),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.68f),
                    letterSpacing = 1.1.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "« $wakePhrase »",
                    style = MaterialTheme.typography.displaySmall,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(Modifier.height(14.dp))
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White.copy(alpha = 0.10f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconBadge(
                    Icons.Rounded.RecordVoiceOver,
                    Color.White,
                    size = 42.dp,
                    iconSize = 21.dp,
                    background = Color.White.copy(alpha = 0.14f)
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(t("Écoute en arrière-plan"), style = MaterialTheme.typography.titleMedium, color = Color.White)
                    Text(
                        if (wakeEnabled && checks.mic) t("Activée — Ami vous écoute en veille")
                        else if (wakeEnabled) t("Autorisez le microphone pour l'activer")
                        else t("Vous pourrez l'activer plus tard"),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.74f)
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(
                    checked = wakeEnabled,
                    onCheckedChange = { v ->
                        if (v && !checks.mic) {
                            onRequestMic()
                            vm.setWakeEnabled(true)
                        } else vm.setWakeEnabled(v)
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = VioletNight,
                        checkedTrackColor = Color.White,
                        checkedBorderColor = Color.Transparent,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color.White.copy(alpha = 0.18f),
                        uncheckedBorderColor = Color.White.copy(alpha = 0.5f)
                    )
                )
            }
        }

        if (wakeEnabled && !checks.mic) {
            Spacer(Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Amber.copy(alpha = 0.20f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Mic, contentDescription = null, tint = Amber, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(
                        t("Le microphone n'est pas encore autorisé."),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = { onRequestMic() }) {
                        Text(t("Autoriser"), color = Color.White, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White.copy(alpha = 0.08f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                IconBadge(Icons.Rounded.RecordVoiceOver, Coral, size = 38.dp, iconSize = 19.dp, background = Color.White.copy(alpha = 0.12f))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(t("Toujours à portée de main"), style = MaterialTheme.typography.titleSmall, color = Color.White)
                    Spacer(Modifier.height(3.dp))
                    Text(
                        t("Reconnaissance 100 % sur l'appareil, sans modèle à télécharger. La tuile « Parler à Ami », la notification d'écoute et l'icône de l'app restent toujours disponibles."),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.74f)
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Suppress("unused")
private fun unusedHeartbeat(): Int = 0
