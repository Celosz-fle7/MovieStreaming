package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.feature.home.presentation.HomeTab

@Composable
fun HomeTabs(
    tabs: List<HomeTab>,
    selectedTabId: String,
    onSelect: (String) -> Unit,
    horizontalPadding: Boolean = true
) {
    LazyRow(
        contentPadding = if (horizontalPadding) PaddingValues(horizontal = Spacing.xl) else PaddingValues(0.dp),
        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        items(tabs, key = { it.id }) { tab ->
            val selected = tab.id == selectedTabId
            val interactionSource = remember { MutableInteractionSource() }
            val focused by interactionSource.collectIsFocusedAsState()
            val shape = RoundedCornerShape(50)
            Box(
                modifier = Modifier
                    .height(36.dp)
                    .clip(shape)
                    .background(
                        if (selected) PrimaryDark else SurfaceDark
                    )
                    .border(
                        width = if (focused) 1.5.dp else 1.dp,
                        color = when {
                            focused -> FocusGlowIndigo
                            selected -> PrimaryDark
                            else -> OutlineDark
                        },
                        shape = shape
                    )
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = { onSelect(tab.id) }
                    )
                    .padding(horizontal = Spacing.lg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tab.label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    color = if (selected || focused) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
