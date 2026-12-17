package com.streaming.feature.mylist.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.components.MoviePoster
import com.streaming.core.designsystem.theme.Spacing

private data class SavedItem(val id: String, val title: String, val subtitle: String = "", val badge: String? = null)
private data class HistoryItem(val id: String, val title: String, val episode: String, val progress: Float)

private val savedItems = listOf(
    SavedItem("s1", "Night Horizon", "Movie", "4K"),
    SavedItem("s2", "Silent City", "Series", "E1"),
    SavedItem("s3", "Echo Valley", "Movie"),
    SavedItem("s4", "Last Signal", "Series", "NEW"),
    SavedItem("s5", "The Long Road", "Movie", "HD"),
    SavedItem("s6", "Paper Moon", "Movie")
)
private val favoriteItems = listOf(
    SavedItem("f1", "Blue Harbor", "Drama", "★ 8.1"),
    SavedItem("f2", "Static", "Mystery", "★ 7.9"),
    SavedItem("f3", "Midnight Run", "Action", "★ 8.4"),
    SavedItem("f4", "Open Water", "Thriller", "★ 7.6")
)
private val historyItems = listOf(
    HistoryItem("c1", "Night Horizon", "Episode 4 · 45 min left", 0.35f),
    HistoryItem("c2", "Silent City", "Chapter Two · 12 min left", 0.72f),
    HistoryItem("c3", "Echo Valley", "Episode 1 · 20 min left", 0.55f),
    HistoryItem("c4", "Fresh Start", "Episode 2 · 8 min left", 0.88f)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyListScreen(
    onOpenContent: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val tabs = listOf("Daftar Saya", "Riwayat", "Favorit Saya")
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My List") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
            when (selectedTab) {
                0 -> SavedGrid(items = savedItems, onOpenContent = onOpenContent)
                1 -> HistoryList(items = historyItems, onOpenContent = onOpenContent)
                else -> SavedGrid(items = favoriteItems, onOpenContent = onOpenContent, showHeart = true)
            }
        }
    }
}

@Composable
private fun SavedGrid(
    items: List<SavedItem>,
    onOpenContent: (String) -> Unit,
    showHeart: Boolean = false
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        items(items.chunked(3)) { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                rowItems.forEach { item ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box {
                            MovieCard(
                                title = item.title,
                                subtitle = item.subtitle,
                                badge = if (showHeart) "♥" else item.badge,
                                onClick = { onOpenContent(item.id) },
                                width = 104.dp,
                                height = 150.dp
                            )
                        }
                    }
                }
                repeat(3 - rowItems.size) { Spacer(modifier = Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun HistoryList(
    items: List<HistoryItem>,
    onOpenContent: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        items(items, key = { it.id }) { item ->
            Card(
                onClick = { onOpenContent(item.id) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(Spacing.sm),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    Box {
                        MoviePoster(title = item.title, width = 96.dp, height = 64.dp)
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            tint = androidx.compose.ui.graphics.Color.White,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = item.episode,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LinearProgressIndicator(
                            progress = item.progress,
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp))
                        )
                    }
                }
            }
        }
    }
}
