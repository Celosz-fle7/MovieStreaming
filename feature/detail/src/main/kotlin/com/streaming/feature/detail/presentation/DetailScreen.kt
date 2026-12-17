package com.streaming.feature.detail.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.components.MoviePoster
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun DetailScreen(
    contentId: String = "sample-1",
    onPlay: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    var inList by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.lg)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.lg)) {
            MoviePoster(title = "Night Horizon", width = 128.dp, height = 190.dp, badge = "4K")
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                Text(text = "Night Horizon", style = MaterialTheme.typography.headlineMedium)
                Text(text = "2026 · Action · 1h 52m · ★ 8.4", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = "Cast: Sample Actor, Sample Actress", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            AppButton(text = "Play", onClick = { onPlay(contentId) }, modifier = Modifier.weight(1f))
            OutlinedButton(onClick = { inList = !inList }, modifier = Modifier.weight(1f)) {
                Text(if (inList) "In My List" else "+ My List")
            }
        }
        Text(text = "Synopsis", style = MaterialTheme.typography.titleLarge)
        Text(
            text = "Placeholder synopsis for this title. The final metadata will come from the API contract once connected.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = "Episodes", style = MaterialTheme.typography.titleLarge)
        listOf("Episode 1 - Beginning", "Episode 2 - The Signal", "Episode 3 - Crossing").forEachIndexed { i, ep ->
            OutlinedButton(onClick = { onPlay(contentId) }, modifier = Modifier.fillMaxWidth()) {
                Text(text = ep, modifier = Modifier.align(Alignment.CenterStart))
            }
        }
        TextButton(onClick = onBack) { Text("Back") }
    }
}
