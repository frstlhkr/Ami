package com.ami.assistant.ui.screens

import com.ami.assistant.ui.components.t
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ami.assistant.data.HistoryEntity
import com.ami.assistant.data.Outcome
import com.ami.assistant.ui.MainViewModel
import com.ami.assistant.ui.components.AmiCard
import com.ami.assistant.ui.components.EmptyState
import com.ami.assistant.ui.components.GroupLabel
import com.ami.assistant.ui.components.IconBadge
import com.ami.assistant.ui.components.StatTile
import com.ami.assistant.ui.components.deliveryIcon
import com.ami.assistant.ui.components.deliveryLabel
import com.ami.assistant.ui.components.deliveryTint
import com.ami.assistant.ui.components.dayLabel
import com.ami.assistant.ui.components.outcomeColor
import com.ami.assistant.ui.components.outcomeIcon
import com.ami.assistant.ui.components.outcomeLabel
import com.ami.assistant.ui.theme.Amber
import com.ami.assistant.ui.theme.Mint
import java.time.Instant
import java.time.ZoneId

@Composable
fun HistoryScreen(vm: MainViewModel) {
    val history by vm.history.collectAsState()
    var confirmClear by remember { mutableStateOf(false) }

    val zone = ZoneId.systemDefault()
    val groups = remember(history) {
        history.groupBy { Instant.ofEpochMilli(it.eventAt).atZone(zone).toLocalDate() }
            .toList()
            .sortedByDescending { it.first }
    }
    val doneCount = history.count { it.outcome == Outcome.DONE || it.outcome == Outcome.DELIVERED }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().statusBarsPadding()) {
            Row(
                Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(t("Historique"), style = MaterialTheme.typography.headlineMedium)
                    Text(
                        t("Le journal de vos rappels"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (history.isNotEmpty()) {
                    Surface(
                        onClick = { confirmClear = true },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.DeleteSweep, contentDescription = t("Effacer l'historique"), modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }

            if (history.isEmpty()) {
                Column(
                    Modifier.fillMaxSize().padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    AmiCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp)) {
                        EmptyState(
                            icon = Icons.Rounded.History,
                            title = t("Aucun événement pour l'instant"),
                            message = t("Quand un rappel est livré, reporté ou terminé, il apparaît ici avec son heure exacte.")
                        )
                    }
                }
            } else {
                LazyColumn(
                    Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item(key = "stats", contentType = "stats") {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatTile("${history.size}", t("Événements"), Icons.Rounded.History, MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                            StatTile("$doneCount", t("Aboutis"), Icons.Rounded.History, Mint, Modifier.weight(1f))
                            val snoozed = history.count { it.outcome == Outcome.SNOOZED }
                            StatTile("$snoozed", t("Reports"), Icons.Rounded.History, Amber, Modifier.weight(1f))
                        }
                    }
                    groups.forEach { (date, events) ->
                        item(key = "h-$date", contentType = "header") {
                            GroupLabel(dayLabel(date))
                        }
                        item(key = "c-$date", contentType = "group") {
                            AmiCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
                                Column(Modifier.padding(horizontal = 14.dp, vertical = 4.dp)) {
                                    events.forEachIndexed { index, event ->
                                        HistoryRow(event)
                                        if (index != events.lastIndex) {
                                            androidx.compose.material3.HorizontalDivider(
                                                modifier = Modifier.padding(start = 54.dp),
                                                thickness = 1.dp,
                                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text(t("Effacer l'historique ?")) },
            text = { Text(t("Les rappels à venir et vos réglages ne sont pas touchés.")) },
            confirmButton = {
                TextButton(onClick = {
                    vm.clearHistory()
                    confirmClear = false
                }) { Text(t("Effacer"), color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text(t("Annuler")) } }
        )
    }
}

@Composable
private fun HistoryRow(event: HistoryEntity) {
    val z = Instant.ofEpochMilli(event.eventAt).atZone(ZoneId.systemDefault())
    val tint = outcomeColor(event.outcome)
    Row(
        Modifier.fillMaxWidth().padding(vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(outcomeIcon(event.outcome), tint, size = 40.dp, iconSize = 19.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                event.text,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "${outcomeLabel(event.outcome)} · %02d:%02d".format(z.hour, z.minute),
                    style = MaterialTheme.typography.bodySmall,
                    color = tint,
                    maxLines = 1
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    deliveryIcon(event.deliveryMode),
                    contentDescription = null,
                    tint = deliveryTint(event.deliveryMode),
                    modifier = Modifier.size(13.dp)
                )
                Spacer(Modifier.width(3.dp))
                Text(
                    deliveryLabel(event.deliveryMode),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}
