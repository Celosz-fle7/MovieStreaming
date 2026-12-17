package com.streaming.feature.settings.presentation.application

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.settings.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationSettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(topBar = { TopAppBar(title = { Text("Application Settings") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            SettingsBanner(title = "Application", subtitle = "Notifications, privacy, cache and permissions", icon = Icons.Filled.Settings)
            SettingsSection("Notifications & Background") {
            var notifications by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Notifications", description = "New content and download alerts", checked = notifications, onCheckedChange = { notifications = it })
            var background_sync by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Background Sync", description = "Sync catalog and history", checked = background_sync, onCheckedChange = { background_sync = it })
            var startup_auto_login by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Startup Auto Login", description = "Restore last session on launch", checked = startup_auto_login, onCheckedChange = { startup_auto_login = it })
            }
            SettingsSection("Privacy") {
            var privacy_analytics by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Privacy Analytics", description = "Share anonymous usage analytics", checked = privacy_analytics, onCheckedChange = { privacy_analytics = it })
            var cache_enabled by remember { mutableStateOf(true) }
            SettingsToggleRow(title = "Cache Enabled", description = "Keep catalog cache for offline browsing", checked = cache_enabled, onCheckedChange = { cache_enabled = it })
            }
            SettingsSection("Permissions") {
                SettingsActionRow(title = "Notification permission", value = "Granted")
                SettingsActionRow(title = "Storage access", value = "Manage")
            }
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}
