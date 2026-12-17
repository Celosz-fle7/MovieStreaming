package com.streaming.feature.updatecenter.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun UpdateCenterScreen(onBack: () -> Unit = {}) {
    val viewModel = remember { UpdateViewModel() }
    val state by viewModel.state.collectAsState()
    val latest = state.latest
    LaunchedEffect(Unit) { viewModel.dispatch(UpdateIntent.Check) }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.lg)
    ) {
        Text(text = "Update Center", style = MaterialTheme.typography.headlineMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(Spacing.lg)) {
                Text(text = "Installed Version", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = "${state.currentVersionName} (${state.currentVersionCode})", style = MaterialTheme.typography.titleLarge)
            }
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(Spacing.lg), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                Text(text = "Latest Version", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = latest?.versionName ?: "-", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = if (state.updateAvailable) "Update available" else "You are up to date",
                    color = if (state.updateAvailable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (state.updateAvailable) {
                    AppButton(text = "Update Now", onClick = { viewModel.dispatch(UpdateIntent.StartUpdate) })
                }
            }
        }
        Text(text = "Release Notes", style = MaterialTheme.typography.titleLarge)
        (latest?.releaseNotes ?: emptyList()).forEach { note ->
            Text(text = "• $note", style = MaterialTheme.typography.bodyMedium)
        }
        Text(text = "Version History", style = MaterialTheme.typography.titleLarge)
        state.history.forEach { entry ->
            Text(text = entry, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (latest?.maintenance == true) {
            Text(
                text = latest.maintenanceMessage.ifBlank { "Maintenance in progress" },
                color = MaterialTheme.colorScheme.error
            )
        }
        OutlinedButton(onClick = { viewModel.dispatch(UpdateIntent.Check) }) { Text("Check Again") }
        TextButton(onClick = onBack) { Text("Back") }
    }
}
