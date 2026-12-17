package com.streaming.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.AppShapes
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun MoviePoster(
    title: String,
    modifier: Modifier = Modifier,
    width: Dp = 118.dp,
    height: Dp = 172.dp,
    badge: String? = null
) {
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(AppShapes.medium)
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.surfaceVariant,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(Spacing.sm)
        )
        if (badge != null) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(Spacing.xs)
                    .background(MaterialTheme.colorScheme.primary, AppShapes.small)
                    .padding(horizontal = Spacing.xs, vertical = Spacing.xxs)
            )
        }
    }
}
