package com.ami.assistant.ui.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CreateReminderScreen() {
    var title by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("Aujourd'hui") }
    var selectedTime by remember { mutableStateOf("08:00") }
    var deliveryMode by remember { mutableStateOf("SPOKEN") }
    var reminderType by remember { mutableStateOf("Unique") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Nouveau rappel",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = title,
            onValueChange = { title = it },
            label = { Text("Que dois-je vous rappeler ?") },
            placeholder = { Text("ex: Rappeler d'appeler maman") },
            singleLine = false,
            maxLines = 3,
            textStyle = MaterialTheme.typography.bodyLarge,
            labelPosition = TextFieldLabelPosition.Top,
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                unfocusedIndicatorColor = MaterialTheme.colorScheme.outlineVariant
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DateSelector(date = selectedDate, onDateSelected = { selectedDate = it }, label = "Date")
            TimeSelector(time = selectedTime, onTimeSelected = { selectedTime = it }, label = "Heure")
        }

        SectionHeader(title = "Type de rappel")
        PickerSelector(
            label = "Récurrence",
            items = listOf("Unique", "Quotidienne", "Hebdomadaire", "Mensuelle", "Annuelle"),
            selected = reminderType,
            onItemSelected = { reminderType = it }
        )

        SectionHeader(title = "Comment vous prévenir ?")
        DeliveryModeSelector(
            modes = listOf("SPOKEN", "CALL", "NOTIFICATION"),
            selected = deliveryMode,
            onModeSelected = { deliveryMode = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            OutlinedButton(onClick = { /* Cancel */ }) {
                Text(text = "Annuler")
            }
            Spacer(modifier = Modifier.width(8.dp))
            FilledTonalButton(
                onClick = { /* Confirm */ },
                modifier = Modifier.width(120.dp)
            ) {
                Text(text = "Créer le rappel")
            }
        }
    }
}

@Composable
fun DateSelector(date: String, onDateSelected: (String) -> Unit, label: String) {
    Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = date, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
fun TimeSelector(time: String, onTimeSelected: (String) -> Unit, label: String) {
    Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = time, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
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
fun PickerSelector(label: String, items: List<String>, selected: String, onItemSelected: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            SelectionControl(text = item, selected = item == selected, onClick = { onItemSelected(item) })
        }
    }
}

@Composable
fun DeliveryModeSelector(modes: List<String>, selected: String, onModeSelected: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        modes.forEach { mode ->
            ModeChip(text = mode, selected = mode == selected, onClick = { onModeSelected(mode) })
        }
    }
}

@Composable
fun ModeChip(text: String, selected: Boolean, onClick: () -> Unit) {
    SelectionControl(text = text, selected = selected, onClick = onClick)
}

@Composable
fun SelectionControl(text: String, selected: Boolean, onClick: () -> Unit) {
    val colors = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
    TextButton(
        onClick = onClick,
        colors = TextButtonDefaults.textButtonColors(containerColor = colors),
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (selected) androidx.compose.material3.Icons.Default.RadioButtonChecked else androidx.compose.material3.Icons.Default.RadioButtonUnchecked,
                contentDescription = if (selected) "Sélectionné" else "Non sélectionné",
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
