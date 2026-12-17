package com.streaming.feature.home.presentation.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.ContentItem

@Composable
fun TrendingSection(
    items: List<ContentItem> = emptyList(),
    onItemClick: (ContentItem) -> Unit = {}
) {
    MovieCarousel(title = "Trending Now", items = items, onItemClick = onItemClick)
}
