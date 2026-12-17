package com.streaming.feature.continuewatching.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.*
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun ContinueWatchingScreen(onOpenContent: (String) -> Unit = {}, onBack: () -> Unit = {}) {
    var selected by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        Text(text = "Continue Watching", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "Placeholder screen. API contract will be connected later.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        AppButton(text = if (selected) "Selected" else "Select", onClick = { selected = true })
        AppButton(text = "Open Sample Content", onClick = { onOpenContent("sample-1") })
    }
}
