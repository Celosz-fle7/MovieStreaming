package com.streaming.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.Spacing
import androidx.compose.material3.Card

data class ContentItem(
    val id: String,
    val title: String,
    val subtitle: String = "",
    val badge: String? = null
)

@Composable
fun ContentRow(
    title: String,
    items: List<ContentItem>,
    onItemClick: (ContentItem) -> Unit = {},
    modifier: Modifier = Modifier,
    posterWidth: Int = 118,
    posterHeight: Int = 172
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = Spacing.lg)
        )
        Spacer(modifier = Modifier.height(Spacing.sm))
        LazyRow(
            contentPadding = PaddingValues(horizontal = Spacing.lg),
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            items(items, key = { it.id }) { item ->
                MovieCard(
                    title = item.title,
                    subtitle = item.subtitle,
                    badge = item.badge,
                    onClick = { onItemClick(item) },
                    width = posterWidth.dp,
                    height = posterHeight.dp
                )
            }
        }
    }
}
