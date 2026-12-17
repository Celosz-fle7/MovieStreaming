package com.streaming.feature.home.presentation.components

import androidx.compose.runtime.Composable
import com.streaming.core.designsystem.components.ContentItem

@Composable
fun RecommendedSection(
    items: List<ContentItem> = emptyList(),
    onItemClick: (ContentItem) -> Unit = {},
    onSeeAll: () -> Unit = {}
) {
    MovieCarousel(title = "Rekomendasi Untukmu", items = items, onItemClick = onItemClick, onSeeAll = onSeeAll)
}
