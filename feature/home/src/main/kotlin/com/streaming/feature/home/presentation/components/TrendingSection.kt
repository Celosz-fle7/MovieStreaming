package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.components.SectionHeader
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun TrendingSection(
    items: List<ContentItem>,
    onItemClick: (ContentItem) -> Unit = {},
    onSeeAll: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader(title = "Trending Saat Ini", onAction = onSeeAll)
        Spacer(modifier = Modifier.height(Spacing.md))
        LazyRow(
            contentPadding = PaddingValues(horizontal = Spacing.xl),
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            itemsIndexed(items, key = { _, item -> item.id }) { index, item ->
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                        modifier = Modifier.padding(bottom = 40.dp, end = 2.dp)
                    )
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
}
