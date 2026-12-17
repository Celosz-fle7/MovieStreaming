package com.streaming.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.streaming.core.designsystem.theme.Spacing

private val posterPalettes = listOf(
    listOf(Color(0xFF2A1E5C), Color(0xFF0C0C15)),
    listOf(Color(0xFF3A1B4D), Color(0xFF100A17)),
    listOf(Color(0xFF12324A), Color(0xFF08131C)),
    listOf(Color(0xFF4A1B2A), Color(0xFF170A10)),
    listOf(Color(0xFF1B3A34), Color(0xFF0A1412)),
    listOf(Color(0xFF3E2A12), Color(0xFF160F08)),
    listOf(Color(0xFF1E2A52), Color(0xFF0A0D1A)),
    listOf(Color(0xFF4A1F5C), Color(0xFF150A1C))
)

private fun paletteFor(title: String): List<Color> =
    posterPalettes[(title.hashCode() and 0x7fffffff) % posterPalettes.size]

@Composable
fun MoviePoster(
    title: String,
    modifier: Modifier = Modifier,
    width: Dp = 124.dp,
    height: Dp = 186.dp,
    badge: String? = null,
    imageUrl: String = "",
    cornerRadius: Dp = 16.dp,
    scrim: Boolean = true
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(shape)
            .background(Brush.linearGradient(paletteFor(title)))
    ) {
        if (imageUrl.isNotBlank()) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .crossfade(220)
                    .build(),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                text = title.take(1).uppercase(),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Black,
                color = Color.White.copy(alpha = 0.14f),
                modifier = Modifier.align(Alignment.Center)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(Spacing.sm)
            )
        }
        if (scrim) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.55f)
                            )
                        )
                    )
            )
        }
        if (badge != null) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(Spacing.sm)
                    .background(Color.Black.copy(alpha = 0.58f), RoundedCornerShape(8.dp))
                    .padding(horizontal = Spacing.sm, vertical = 3.dp)
            )
        }
    }
}
