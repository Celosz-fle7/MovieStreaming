package com.streaming.feature.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.ContentRow
import com.streaming.core.designsystem.components.LoadingShimmer

@Composable
fun HeroBanner(title: String, subtitle: String, onPlay: () -> Unit = {}) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = title, style = MaterialTheme.typography.headlineLarge)
        Text(text = subtitle, style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onPlay) { Text("Play") }
    }
}

@Composable
fun MovieCarousel(title: String, items: List<ContentItem>, onItemClick: (ContentItem) -> Unit = {}) {
    ContentRow(title = title, items = items, onItemClick = onItemClick)
}

@Composable
fun TrendingSection(items: List<ContentItem> = emptyList()) { MovieCarousel("Trending", items) }

@Composable
fun ContinueWatchingSection(items: List<ContentItem> = emptyList()) { MovieCarousel("Continue Watching", items) }

@Composable
fun RecommendedSection(items: List<ContentItem> = emptyList()) { MovieCarousel("Recommended", items) }

@Composable
fun NewReleaseSection(items: List<ContentItem> = emptyList()) { MovieCarousel("New Releases", items) }

@Composable
fun HomeLoading() { LoadingShimmer() }
