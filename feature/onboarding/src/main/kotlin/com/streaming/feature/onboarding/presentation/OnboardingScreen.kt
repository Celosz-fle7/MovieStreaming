package com.streaming.feature.onboarding.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.theme.Spacing

private val pages = listOf(
    "Discover Movies & Series" to "Browse trending titles, categories and providers.",
    "Watch on Phone or TV" to "One account, seamless experience on both devices.",
    "Download & Watch Offline" to "Save content and continue watching anywhere."
)

@Composable
fun OnboardingScreen(onFinished: () -> Unit = {}) {
    var index by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(Spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = pages[index].first, style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(Spacing.md))
        Text(text = pages[index].second, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(Spacing.xxl))
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            pages.indices.forEach { i ->
                Text(text = if (i == index) "●" else "○", style = MaterialTheme.typography.titleLarge)
            }
        }
        Spacer(modifier = Modifier.height(Spacing.lg))
        AppButton(
            text = if (index == pages.lastIndex) "Get Started" else "Next",
            onClick = { if (index == pages.lastIndex) onFinished() else index++ }
        )
        Spacer(modifier = Modifier.height(Spacing.sm))
        TextButton(onClick = onFinished) { Text("Skip") }
    }
}
