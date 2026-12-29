package com.ami.assistant.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ami.assistant.ui.theme.AmiTheme
import com.ami.assistant.ui.reminders.RemindersScreen
import com.ami.assistant.ui.settings.SettingsScreen
import com.ami.assistant.ui.create.CreateReminderScreen
import com.ami.assistant.diagnostic.DiagnosticScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AmiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AmiNavigation()
                }
            }
        }
    }
}

@Composable
fun AmiNavigation() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomNavigation = {
            AmiBottomNavigation(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* open voice input */ },
                modifier = Modifier.align(Alignment.BottomEnd)
            ) {
                Icon(
                    imageVector = androidx.compose.material3.Icons.Default.Microphone,
                    contentDescription = "Parler à Ami",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        content = { paddingValues ->
            when (selectedTab) {
                0 -> HomeScreen(modifier = Modifier.padding(paddingValues))
                1 -> RemindersScreen(modifier = Modifier.padding(paddingValues))
                2 -> RemindersScreen(modifier = Modifier.padding(paddingValues))
                3 -> SettingsScreen(modifier = Modifier.padding(paddingValues))
                else -> HomeScreen(modifier = Modifier.padding(paddingValues))
            }
        }
    )
}

@Composable
fun AmiBottomNavigation(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    BottomNavigation(modifier = Modifier.fillMaxWidth()) {
        val items = listOf(
            BottomNavigationItemData(androidx.compose.material3.Icons.Default.Home, "Accueil", selectedTab == 0),
            BottomNavigationItemData(androidx.compose.material3.Icons.Default.Schedule, "Rappels", selectedTab == 1),
            BottomNavigationItemData(androidx.compose.material3.Icons.Default.History, "Historique", selectedTab == 2),
            BottomNavigationItemData(androidx.compose.material3.Icons.Default.Settings, "Réglages", selectedTab == 3)
        )

        items.forEachIndexed { index, item ->
            BottomNavigationItem(
                icon = { Icon(imageVector = item.icon, contentDescription = item.label, tint = MaterialTheme.colorScheme.onSurface) },
                label = { Text(text = item.label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface) },
                selected = item.selected,
                onClick = { onTabSelected(index) },
                selectedContentColor = MaterialTheme.colorScheme.primary,
                unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private data class BottomNavigationItemData(
    val icon: androidx.compose.material3.ImageVector,
    val label: String,
    val selected: Boolean
)
