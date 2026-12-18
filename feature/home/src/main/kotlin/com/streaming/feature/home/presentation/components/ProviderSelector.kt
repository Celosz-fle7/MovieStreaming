package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.feature.home.presentation.HomeProvider

@Composable
fun ProviderSelector(
    providers: List<HomeProvider>,
    selectedProviderId: String,
    onSelect: (String) -> Unit,
    compact: Boolean = false
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = Spacing.xl),
        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        items(providers, key = { it.id }) { provider ->
            val selected = provider.id == selectedProviderId
            val interactionSource = remember { MutableInteractionSource() }
            val focused by interactionSource.collectIsFocusedAsState()
            val shape = RoundedCornerShape(14.dp)
            val borderColor = when {
                focused -> FocusGlowIndigo
                selected -> PrimaryDark
                else -> OutlineDark
            }
            val borderWidth = if (selected || focused) 1.5.dp else 1.dp

            Row(
                modifier = Modifier
                    .height(if (compact) 40.dp else 44.dp)
                    .then(
                        if (selected || focused) {
                            Modifier.shadow(
                                elevation = 8.dp,
                                shape = shape,
                                ambientColor = FocusGlowIndigo.copy(alpha = 0.45f),
                                spotColor = PrimaryDark.copy(alpha = 0.55f)
                            )
                        } else Modifier
                    )
                    .clip(shape)
                    .background(
                        if (selected) Color(0xFF1A2438) else SurfaceDark
                    )
                    .border(borderWidth, borderColor, shape)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = { onSelect(provider.id) }
                    )
                    .padding(horizontal = if (compact) 14.dp else 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (provider.imageUrl.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .size(if (compact) 20.dp else 22.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black.copy(alpha = 0.35f))
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(provider.imageUrl)
                                .crossfade(200)
                                .build(),
                            contentDescription = provider.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                    }
                }
                Text(
                    text = if (provider.id == "nf") "NETFLIX" else provider.name,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (selected || focused) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}
