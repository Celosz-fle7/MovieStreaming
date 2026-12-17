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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.AppShapes
import com.streaming.core.designsystem.theme.Spacing

private val posterPalettes = listOf(
    listOf(Color(0xFFB71C1C), Color(0xFF4A0E0E)),
    listOf(Color(0xFF1A237E), Color(0xFF0D1030)),
    listOf(Color(0xFF00695C), Color(0xFF03211D)),
    listOf(Color(0xFF6A1B9A), Color(0xFF22092E)),
    listOf(Color(0xFFE65100), Color(0xFF3A1500)),
    listOf(Color(0xFF37474F), Color(0xFF11181C)),
    listOf(Color(0xFF283593), Color(0xFF0E1233)),
    listOf(Color(0xFFAD1457), Color(0xFF36061D))
)

@Composable
fun MoviePoster(
    title: String,
    modifier: Modifier = Modifier,
    width: Dp = 118.dp,
    height: Dp = 172.dp,
    badge: String? = null
) {
    val palette = posterPalettes[(title.hashCode() and 0x7fffffff) % posterPalettes.size]
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(AppShapes.medium)
            .background(
                Brush.linearGradient(
                    colors = palette + Color(0xFF0B0B0F)
                )
            )
    ) {
        Text(
            text = title.take(1).uppercase(),
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Black,
            color = Color.White.copy(alpha = 0.12f),
            modifier = Modifier
                .align(Alignment.Center)
                .size(width = width * 0.7f, height = height * 0.55f)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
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
