package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.components.SectionHeader
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun MovieCarousel(
    title: String,
    items: List<ContentItem>,
    onItemClick: (ContentItem) -> Unit = {},
    onSeeAll: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader(
            title = title,
            onAction = onSeeAll
        )
        Spacer(modifier = Modifier.height(Spacing.md))
        LazyRow(
            contentPadding = PaddingValues(horizontal = Spacing.xl),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            items(items, key = { it.id }) { item ->
                MovieCard(
                    title = item.title,
                    subtitle = item.subtitle,
                    badge = item.badge,
                    imageUrl = item.imageUrl,
                    rating = item.rating,
                    onClick = { onItemClick(item) }
                )
            }
        }
    }
}
