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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.theme.AccentPink
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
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
    onOpenDetail: (String) -> Unit = onOpenContent
) {
    val viewModel = remember { HomeViewModel() }
    val state by viewModel.state.collectAsState()
    val sections = state.sectionsByTab[state.selectedTabId].orEmpty()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF221846), BackgroundDark)
                    )
                )
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(Spacing.xl)
        ) {
            item(key = "header") {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = Spacing.xl),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "STREAM",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "VOD",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = PrimaryDark,
                                letterSpacing = 1.sp
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        HeaderIconButton(
                            icon = Icons.Filled.Search,
                            contentDescription = "Cari",
                            onClick = onOpenSearch
                        )
                        Spacer(modifier = Modifier.width(Spacing.sm))
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(PrimaryDark, AccentPink)))
                                .border(1.5.dp, Color.White.copy(alpha = 0.28f), CircleShape)
                                .clickable(onClick = onOpenDrawer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "A",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(Spacing.lg))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = Spacing.xl),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Selamat menonton,",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Alex Pratama",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                        }
                        Text(
                            text = "PREMIUM",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier
                                .background(PrimaryDark.copy(alpha = 0.22f), RoundedCornerShape(50))
                                .border(1.dp, PrimaryDark.copy(alpha = 0.55f), RoundedCornerShape(50))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(Spacing.md))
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
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(Spacing.sm))
                        Text(
                            text = "Cari film, serial, genre...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Filled.Tune,
                            contentDescription = "Filter",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            if (state.providers.isNotEmpty()) {
                item(key = "providers") {
                    ProviderSelector(
                        providers = state.providers,
                        selectedProviderId = state.selectedProviderId,
                        onSelect = { viewModel.dispatch(HomeIntent.SelectProvider(it)) }
                    )
                }
            }
            item(key = "tabs") {
                HomeTabs(
                    tabs = state.tabs,
                    selectedTabId = state.selectedTabId,
                    onSelect = { viewModel.dispatch(HomeIntent.SelectTab(it)) }
                )
            }
            if (state.heroItems.isNotEmpty()) {
                item(key = "hero") {
                    HeroCarousel(
                        items = state.heroItems,
                        onOpenContent = onOpenDetail
                    )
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
                        when {
                            section.layout == HomeSectionLayout.LANDSCAPE -> {
                                ContinueWatchingSection(
                                    items = section.items,
                                    onItemClick = { onOpenDetail(it.id) },
                                    onSeeAll = { onOpenCatalog(section.title) }
                                )
                            }
                            section.title.startsWith("Trending") -> {
                                TrendingSection(
                                    items = content,
                                    onItemClick = { onOpenDetail(it.id) },
                                    onSeeAll = { onOpenCatalog(section.title) }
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

@Composable
private fun HeaderIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.08f))
            .border(1.dp, Color.White.copy(alpha = 0.12f), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = Color.White,
            modifier = Modifier.size(20.dp)
        )
    }
}
