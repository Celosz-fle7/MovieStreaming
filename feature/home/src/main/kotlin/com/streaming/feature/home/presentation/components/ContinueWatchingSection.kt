package com.streaming.feature.home.presentation.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.ContentItem

@Composable
fun ContinueWatchingSection(
    items: List<ContentItem> = emptyList(),
    onItemClick: (ContentItem) -> Unit = {}
) {
    MovieCarousel(title = "Continue Watching", items = items, onItemClick = onItemClick)
}
