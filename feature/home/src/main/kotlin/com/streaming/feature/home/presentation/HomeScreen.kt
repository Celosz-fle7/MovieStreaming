package com.streaming.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.feature.home.presentation.components.ContinueWatchingSection
import com.streaming.feature.home.presentation.components.HeroCarousel
import com.streaming.feature.home.presentation.components.HomeLoading
import com.streaming.feature.home.presentation.components.HomeTabs
import com.streaming.feature.home.presentation.components.MovieCarousel
import com.streaming.feature.home.presentation.components.ProviderSelector
import com.streaming.feature.home.presentation.components.TrendingSection

@Composable
fun HomeScreen(
    onOpenContent: (String) -> Unit = {},
    onOpenDrawer: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenProviders: () -> Unit = {},
    onOpenCatalog: (String) -> Unit = {},
    onOpenDetail: (String) -> Unit = onOpenContent,
    showHeroBanner: Boolean = false,
    isTv: Boolean = false,
    selectedTabOverride: String? = null
) {
    val viewModel = remember { HomeViewModel() }
    val state by viewModel.state.collectAsState()
    LaunchedEffect(selectedTabOverride) {
        if (selectedTabOverride != null && selectedTabOverride != state.selectedTabId) {
            viewModel.dispatch(HomeIntent.SelectTab(selectedTabOverride))
        }
    }
    val sections = state.sectionsByTab[state.selectedTabId].orEmpty()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(top = Spacing.md, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            if (isTv) {
                // Android TV Home: Hero Carousel Banner -> Provider & Category row -> Top 10 & Genre rows
                if (showHeroBanner && state.heroItems.isNotEmpty()) {
                    item(key = "tv-hero") {
                        HeroCarousel(
                            items = state.heroItems,
                            onOpenContent = onOpenDetail
                        )
                    }
                }
                item(key = "tv-provider-category") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        if (state.providers.isNotEmpty()) {
                            Column(modifier = Modifier.weight(1.35f)) {
                                ProviderSelector(
                                    providers = state.providers,
                                    selectedProviderId = state.selectedProviderId,
                                    onSelect = { viewModel.dispatch(HomeIntent.SelectProvider(it)) },
                                    compact = true
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(26.dp)
                                .background(OutlineDark)
                        )
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = Spacing.xl),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            Text(
                                text = "CATEGORY",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            HomeTabs(
                                tabs = state.tabs,
                                selectedTabId = state.selectedTabId,
                                onSelect = { viewModel.dispatch(HomeIntent.SelectTab(it)) },
                                horizontalPadding = false
                            )
                        }
                    }
                }
            } else {
                // Android Mobile Home (Locked — NO hero banner):
                // 1) Rounded pill search bar with magnifying glass, filter, and mic
                // 2) Provider row (Netflix, Prime Video, Disney+ Hotstar)
                // 3) Category tabs (All, TV Series, Movie)
                item(key = "mobile-search-bar") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = Spacing.xl)
                            .height(50.dp)
                            .clip(RoundedCornerShape(50))
                            .background(SurfaceDark)
                            .border(1.dp, OutlineDark, RoundedCornerShape(50))
                            .clickable(onClick = onOpenSearch)
                            .padding(horizontal = Spacing.lg),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Cari",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(Spacing.sm))
                        Text(
                            text = "Cari film, serial, anime...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Filled.Tune,
                            contentDescription = "Filter",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(20.dp)
                                .clickable(onClick = onOpenProviders)
                        )
                        Spacer(modifier = Modifier.width(Spacing.sm))
                        Icon(
                            imageVector = Icons.Filled.Mic,
                            contentDescription = "Cari suara",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                if (state.providers.isNotEmpty()) {
                    item(key = "mobile-providers") {
                        ProviderSelector(
                            providers = state.providers,
                            selectedProviderId = state.selectedProviderId,
                            onSelect = { viewModel.dispatch(HomeIntent.SelectProvider(it)) }
                        )
                    }
                }

            }

            when {
                state.loading && sections.isEmpty() -> {
                    item(key = "loading") { HomeLoading() }
                }
                state.error != null && sections.isEmpty() -> {
                    item(key = "error") {
                        Text(
                            text = state.error ?: "Gagal memuat beranda",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = Spacing.xl)
                        )
                    }
                }
                else -> {
                    items(sections, key = { it.title }) { section ->
                        val content = section.items.map { item ->
                            ContentItem(
                                id = item.id,
                                title = item.title,
                                subtitle = item.subtitle,
                                badge = item.badge,
                                imageUrl = item.imageUrl,
                                rating = item.rating.ifBlank { null }
                            )
                        }
                        val isTop10OrTrending = section.title.contains("Top 10", ignoreCase = true) ||
                            section.title.startsWith("Trending", ignoreCase = true)
                        when {
                            section.layout == HomeSectionLayout.LANDSCAPE -> {
                                ContinueWatchingSection(
                                    items = section.items,
                                    onItemClick = { onOpenDetail(it.id) },
                                    onSeeAll = { onOpenCatalog(section.title) }
                                )
                            }
                            isTop10OrTrending -> {
                                TrendingSection(
                                    title = section.title,
                                    items = content,
                                    onItemClick = { onOpenDetail(it.id) },
                                    onSeeAll = { onOpenCatalog(section.title) },
                                    actionLabel = "See All"
                                )
                            }
                            else -> {
                                MovieCarousel(
                                    title = section.title,
                                    items = content,
                                    onItemClick = { onOpenDetail(it.id) },
                                    onSeeAll = { onOpenCatalog(section.title) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
