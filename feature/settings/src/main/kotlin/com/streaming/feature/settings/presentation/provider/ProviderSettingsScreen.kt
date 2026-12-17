package com.streaming.feature.settings.presentation.provider

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.settings.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProviderSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Provider Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            var activeProvider by remember { mutableStateOf("Provider Alpha") }
            SettingsBanner(title = "Provider", subtitle = "Active provider, priority, status and synchronization", icon = Icons.Filled.Cloud)
            SettingsSection("Active Provider") {
                listOf(
                    Triple("Provider Alpha", "Online · Priority 1", "Synced 2 min ago"),
                    Triple("Provider Beta", "Online · Priority 2", "Synced 10 min ago"),
                    Triple("Provider Gamma", "Standby · Priority 3", "Never synced")
                ).forEach { (name, status, sync) ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(Spacing.sm),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        RadioButton(selected = activeProvider == name, onClick = { activeProvider = name })
                        Column(modifier = Modifier.weight(1f)) {
                            Text(name, style = MaterialTheme.typography.bodyLarge)
                            Text(status, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(sync, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        TextButton(onClick = {}) { Text("Sync") }
                    }
                }
            }
            SettingsSection("Provider Preferences") {
            var auto_sync_provider by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Auto Sync Provider", description = "Refresh provider catalog periodically", checked = auto_sync_provider, onCheckedChange = { auto_sync_provider = it })
            var prefer_fastest_provider by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Prefer Fastest Provider", description = "Pick fastest source when multiple available", checked = prefer_fastest_provider, onCheckedChange = { prefer_fastest_provider = it })
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
