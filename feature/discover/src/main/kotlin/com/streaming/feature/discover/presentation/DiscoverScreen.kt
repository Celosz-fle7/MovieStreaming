package com.streaming.feature.discover.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items as rowItems
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.MovieCard
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.core.network.newtv.NewTvShelf

private data class DiscoverCardItem(
    val id: String,
    val title: String,
    val imageUrl: String
)

@Composable
fun DiscoverScreen(
    onOpenContent: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val client = remember { NewTvClient() }
    var shelves by remember { mutableStateOf<List<NewTvShelf>>(emptyList()) }
    var posterTemplate by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }
    var loading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        NewTvSession.init(context)
        val activeToken = NewTvSession.token
        if (activeToken.isNullOrBlank()) {
            loading = false
            errorMessage = "Sesi provider belum aktif. Buka tab Home terlebih dahulu."
            return@LaunchedEffect
        }
        loading = true
        errorMessage = null
        val feed = runCatching {
            client.fetchMain(NewTvSession.ott, "home", activeToken)
        }.getOrNull()
        if (feed == null || feed.shelves.isEmpty()) {
            errorMessage = "Katalog belum tersedia saat ini."
            shelves = emptyList()
        } else {
            posterTemplate = feed.imgCdnV.orEmpty()
            shelves = feed.shelves.filter { it.ids.isNotEmpty() }
            if (selectedCategory == "Semua" && shelves.isNotEmpty()) {
                selectedCategory = "Semua"
            }
        }
        loading = false
    }

    val categories = remember(shelves) {
        listOf("Semua") + shelves.map { it.category }.filter { it.isNotBlank() }.distinct()
    }

    val items = remember(shelves, selectedCategory, posterTemplate) {
        val ids = if (selectedCategory == "Semua") {
            shelves.flatMap { it.ids }.distinct()
        } else {
            shelves.filter { it.category == selectedCategory }.flatMap { it.ids }.distinct()
        }
        ids.map { id ->
            DiscoverCardItem(
                id = id,
                title = "",
                imageUrl = client.posterUrl(posterTemplate, id)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = Spacing.xl, vertical = Spacing.md),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Jelajahi",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Temukan film dan serial terbaru dari provider aktif.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (categories.size > 1) {
            Spacer(modifier = Modifier.height(Spacing.sm))
            LazyRow(
                contentPadding = PaddingValues(horizontal = Spacing.xl),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                rowItems(categories, key = { it }) { category ->
                    val selected = category == selectedCategory
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (selected) PrimaryDark else MaterialTheme.colorScheme.surfaceVariant
                            )
                            .clickable { selectedCategory = category }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = category,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(Spacing.md))
        when {
            loading -> {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = PrimaryDark)
                }
            }
            items.isEmpty() -> {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm),
                        modifier = Modifier.padding(horizontal = Spacing.xl)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Explore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "Belum Ada Konten",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = errorMessage ?: "Katalog belum tersedia.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            else -> {
                Text(
                    text = "${items.size} judul · $selectedCategory",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = Spacing.xl)
                )
                Spacer(modifier = Modifier.height(Spacing.sm))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentPadding = PaddingValues(start = Spacing.lg, end = Spacing.lg, bottom = Spacing.xl, top = Spacing.xs),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    gridItems(items, key = { it.id }) { item ->
                        MovieCard(
                            title = item.title,
                            subtitle = "",
                            badge = null,
                            imageUrl = item.imageUrl,
                            rating = "",
                            width = 100.dp,
                            height = 150.dp,
                            onClick = { onOpenContent(item.id) }
                        )
                    }
                }
            }
        }
    }
}
