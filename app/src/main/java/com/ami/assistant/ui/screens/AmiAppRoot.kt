package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.theme.Coral

@Composable
fun AmiAppRoot(
    vm: MainViewModel,
    initialRoute: String?,
    onMicClick: () -> Unit,
    onRequestMic: () -> Boolean
) {
    val onboardingDone by vm.onboardingState.collectAsState()
    if (!onboardingDone) {
        OnboardingScreen(vm, onRequestMic)
        return
    }

    var tab by remember { mutableIntStateOf(0) }
    var settingsRoute by remember { mutableStateOf<String?>(null) }
    val firedCount = vm.firedReminders.collectAsState().value.size

    // Handle external routes (shortcuts, tiles, notifications) and live route changes.
    LaunchedEffect(initialRoute) {
        when {
            initialRoute == null -> Unit
            initialRoute == "reminders" -> tab = 1
            initialRoute == "history" -> tab = 2
            initialRoute.startsWith("settings") -> {
                tab = 3
                settingsRoute = initialRoute.removePrefix("settings").removePrefix("/").ifBlank { "home" }
            }
            else -> tab = 0
        }
    }

    BackHandler(enabled = tab != 0) {
        if (tab == 3 && !settingsRoute.isNullOrBlank() && settingsRoute != "home") {
            settingsRoute = null
        } else {
            tab = 0
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            Box(
                Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                BottomPillNav(
                    tab = tab,
                    firedCount = firedCount,
                    onSelect = { index ->
                        if (index == 3) settingsRoute = null
                        tab = index
                    }
                )
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            Crossfade(targetState = tab, label = "tab") { current ->
                when (current) {
                    0 -> HomeScreen(
                        vm = vm,
                        onMicClick = onMicClick,
                        onRequestMic = onRequestMic,
                        onOpenReminders = { tab = 1 },
                        onOpenSettings = { route ->
                            settingsRoute = route ?: "home"
                            tab = 3
                        }
                    )
                    1 -> RemindersScreen(vm)
                    2 -> HistoryScreen(vm)
                    else -> SettingsScreen(
                        vm = vm,
                        onRequestMic = onRequestMic,
                        initialSection = settingsRoute,
                        onBackToHub = { settingsRoute = null }
                    )
                }
            }
        }
    }
}

@Composable
private fun BottomPillNav(
    tab: Int,
    firedCount: Int,
    onSelect: (Int) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(34.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        shadowElevation = 14.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem(0, tab == 0, t("Accueil"), Icons.Rounded.Home, 0, Modifier.weight(1f)) { onSelect(0) }
            NavItem(1, tab == 1, t("Rappels"), Icons.Rounded.Notifications, if (firedCount > 0) firedCount else 0, Modifier.weight(1f)) { onSelect(1) }
            NavItem(2, tab == 2, t("Historique"), Icons.Rounded.History, 0, Modifier.weight(1f)) { onSelect(2) }
            NavItem(3, tab == 3, t("Réglages"), Icons.Rounded.Settings, 0, Modifier.weight(1f)) { onSelect(3) }
        }
    }
}

private fun navBadgeCount(badge: Int): Int = if (badge < 0) (-badge).coerceAtMost(9) else badge

@Composable
private fun NavItem(
    index: Int,
    selected: Boolean,
    label: String,
    icon: ImageVector,
    badge: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val tint by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        label = "navTint"
    )
    val pillColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        label = "navPill"
    )
    val pillWidth by animateDpAsState(
        targetValue = if (selected) 58.dp else 40.dp,
        animationSpec = spring(dampingRatio = 0.75f, stiffness = 500f),
        label = "navWidth"
    )
    Column(
        modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.TopEnd) {
            Box(
                Modifier
                    .width(pillWidth)
                    .height(32.dp)
                    .clip(CircleShape)
                    .background(pillColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = label,
                    tint = tint,
                    modifier = Modifier.size(21.dp)
                )
            }
            if (badge != 0) {
                val negative = badge < 0
                val count = navBadgeCount(badge)
                Box(
                    Modifier
                        .padding(top = 0.dp, end = 2.dp)
                        .height(17.dp)
                        .clip(CircleShape)
                        .background(if (negative) MaterialTheme.colorScheme.primary else Coral)
                        .padding(horizontal = 5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "$count",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(Modifier.height(3.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = tint,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            maxLines = 1
        )
    }
}
