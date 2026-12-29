package com.ami.assistant.ui.reminders

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RemindersScreen(modifier: Modifier = Modifier) {
    val reminders = remember { mutableStateListOf<ReminderItem>() }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Mes Rappels",
            style = MaterialTheme.typography.h4,
            color = MaterialTheme.colorScheme.onSurface
        )

        HorizontalFilter(
            items = listOf("Tous", "Aujourd'hui", "Récurrents"),
            onFilterSelected = { /* filter */ }
        )

        if (reminders.isEmpty()) {
            EmptyStateReminders()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reminders) { reminder ->
                    ReminderCard(
                        reminder = reminder,
                        onToggleDone = { /* toggle */ },
                        onDelete = { /* delete */ }
                    )
                }
            }
        }
    }
}

@Composable
fun HorizontalFilter(items: List<String>, onFilterSelected: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items.forEachIndexed { index, item ->
            FilterChip(
                text = item,
                selected = index == 0,
                onClick = { onFilterSelected(item) }
            )
        }
    }
}

@Composable
fun FilterChip(text: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        modifier = Modifier.wrapContentWidth(),
        onCheckedChange = { isSelected -> if (isSelected) onClick() },
        checked = selected,
        label = { Text(text, style = MaterialTheme.typography.labelLarge) }
    )
}

@Composable
fun ReminderCard(
    reminder: ReminderItem,
    onToggleDone: () -> Unit,
    onDelete: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = reminder.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (reminder.isDone) {
                Icon(
                    imageVector = androidx.compose.material3.Icons.Default.CheckCircle,
                    contentDescription = "Terminé",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp, 24.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = reminder.datetime,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = reminder.deliveryMode,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onToggleDone) {
                Text(text = if (reminder.isDone) "Annuler" else "Terminé")
            }
            TextButton(onClick = onDelete) {
                Text(text = "Supprimer", style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.error))
            }
        }
    }
}

@Composable
fun EmptyStateReminders() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = androidx.compose.material3.Icons.Default.Schedule,
            contentDescription = "Aucun rappel",
            modifier = Modifier.size(64.dp, 64.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Aucun rappel pour l'instant",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Créez votre premier rappel avec le bouton microphone ou les puces rapides.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.TextAlign.Center
        )
    }
}

data class ReminderItem(
    val title: String,
    val datetime: String,
    val deliveryMode: String,
    val isDone: Boolean = false
)
