package com.ami.assistant.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.Start
    ) {
        Text(
            text = "Réglages",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        SectionHeader(title = "Langue et voix")
        SettingsRow(
            icon = androidx.compose.material3.Icons.Default.Language,
            title = "Langue de l'application",
            subtitle = "Français",
            onClick = { /* open language */ }
        )
        SettingsRow(
            icon = androidx.compose.material3.Icons.Default.VoiceOverSilver,
            title = "Synthèse vocale",
            subtitle = "Configuration de la voix TTS",
            onClick = { /* open tts */ }
        )

        SectionHeader(title = "Activation vocale")
        SettingsRow(
            icon = androidx.compose.material3.Icons.Default.MicNone,
            title = "Écoute en arrière-plan",
            subtitle = "Dites « hey ami » pour activer",
            onClick = { /* open wake word */ }
        )

        SectionHeader(title = "Livraison des rappels")
        SettingsRow(
            icon = androidx.compose.material3.Icons.Default.Notifications,
            title = "Mode de livraison par défaut",
            subtitle = "Parlé",
            onClick = { /* open delivery */ }
        )

        SectionHeader(title = "Diagnostic")
        SettingsRow(
            icon = androidx.compose.material3.Icons.Default.Build,
            title = "Vérifier le système",
            subtitle = "Permissions, alarmes, microphone",
            onClick = { /* open diagnostic */ }
        )
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun SettingsRow(
    icon: androidx.compose.material3.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    ListItem(
        modifier = Modifier.fillMaxWidth(),
        leadingContent = {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        headlineContent = {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
        },
        supportingContent = {
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium)
        },
        onClick = onClick,
        colors = ListItemDefaults.listItemColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}
