package com.streaming.feature.notifications.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(onBack: () -> Unit = {}) {
    val viewModel = remember { NotificationViewModel() }
    val state by viewModel.state.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(Spacing.lg)) {
        Text(text = "Notifications", style = MaterialTheme.typography.headlineMedium)
        state.items.forEach { item ->
            Card(
                onClick = { viewModel.dispatch(NotificationIntent.MarkRead(item.id)) },
                modifier = Modifier.fillMaxWidth().padding(vertical = Spacing.xs)
            ) {
                Column(modifier = Modifier.padding(Spacing.md)) {
                    Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                    Text(text = item.message, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        TextButton(onClick = onBack) { Text("Back") }
    }
}
