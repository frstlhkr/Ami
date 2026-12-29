package com.ami.assistant.diagnostic

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DiagnosticScreen() {
    val checks = listOf(
        DiagnosticItem("Microphone", "Vérifier l'accès au microphone", true),
        DiagnosticItem("Notifications", "Vérifier les notifications", true),
        DiagnosticItem("Alarmes exactes", "Vérifier si les alarmes exactes sont autorisées", false),
        DiagnosticItem("Modèles Vosk", "Modèles hors ligne disponibles", true),
        DiagnosticItem("Optimisation batterie", "Vérifier si Ami est exemptée", false)
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.Start
    ) {
        Text(
            text = "Diagnostic",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = "Vérifiez que tous les éléments fonctionnent correctement pour garantir le bon déclenchement de vos rappels.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyColumn(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(checks) { item ->
                DiagnosticRow(
                    item = item,
                    onFixClick = { /* fix */ }
                )
            }
        }
    }
}

@Composable
fun DiagnosticRow(item: DiagnosticItem, onFixClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onFixClick),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            modifier = Modifier.size(24.dp, 24.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            if (item.isOk) {
                Icon(
                    imageVector = androidx.compose.material3.Icons.Default.CheckCircle,
                    contentDescription = "OK",
                    tint = MaterialTheme.colorScheme.primary
                )
            } else {
                Icon(
                    imageVector = androidx.compose.material3.Icons.Default.Warning,
                    contentDescription = "Attention",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }

        TextButton(onClick = onFixClick) {
            Text(text = "Réparer", style = MaterialTheme.typography.labelLarge)
        }
    }
}

data class DiagnosticItem(
    val title: String,
    val description: String,
    val isOk: Boolean
)
