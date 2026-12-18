package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.components.SectionHeader
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.Spacing

@Composable
fun TrendingSection(
    items: List<ContentItem>,
    title: String = "Top 10 Hari Ini",
    onItemClick: (ContentItem) -> Unit = {},
    onSeeAll: () -> Unit = {},
    actionLabel: String = "See All"
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader(
            title = title,
            actionLabel = actionLabel,
            onAction = onSeeAll
        )
        Spacer(modifier = Modifier.height(Spacing.md))
        LazyRow(
            contentPadding = PaddingValues(horizontal = Spacing.xl),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            itemsIndexed(items.take(10), key = { _, item -> item.id }) { index, item ->
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 68.sp,
                            fontWeight = FontWeight.Black,
                            drawStyle = Stroke(
                                miter = 10f,
                                width = 3.5f,
                                join = StrokeJoin.Round
                            )
                        ),
                        color = if (index == 0) Color.White else FocusGlowIndigo.copy(alpha = 0.85f),
                        modifier = Modifier
                            .offset(x = 10.dp)
                            .zIndex(0f)
                            .padding(bottom = 34.dp)
                    )
                    MovieCard(
                        title = item.title,
                        subtitle = item.subtitle,
                        badge = item.badge,
                        imageUrl = item.imageUrl,
                        rating = item.rating,
                        onClick = { onItemClick(item) },
                        modifier = Modifier.zIndex(1f)
                    )
                }
            }
        }
    }
}
