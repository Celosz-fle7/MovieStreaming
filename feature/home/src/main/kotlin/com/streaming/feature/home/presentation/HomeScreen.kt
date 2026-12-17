package com.streaming.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.streaming.core.designsystem.components.AppIconButton
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.home.presentation.components.HomeLoading
import com.streaming.feature.home.presentation.components.HomeTabs
import com.streaming.feature.home.presentation.components.MovieCarousel
import com.streaming.feature.home.presentation.components.ProviderSelector

@OptIn(ExperimentalMaterial3Api::class)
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
    LaunchedEffect(Unit) { viewModel.dispatch(HomeIntent.Load) }

    val sections = state.sectionsByTab[state.selectedTabId].orEmpty()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("StreamingVOD") },
                navigationIcon = {
                    AppIconButton(
                        icon = Icons.Filled.Menu,
                        contentDescription = "Provider list",
                        onClick = onOpenProviders
                    )
                },
                actions = {
                    AppIconButton(
                        icon = Icons.Filled.Search,
                        contentDescription = "Search",
                        onClick = onOpenSearch
                    )
                    AppIconButton(
                        icon = Icons.Filled.Person,
                        contentDescription = "Menu & profile",
                        onClick = onOpenDrawer
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(top = padding.calculateTopPadding()),
            contentPadding = PaddingValues(bottom = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            item {
                if (state.providers.isNotEmpty()) {
                    ProviderSelector(
                        providers = state.providers,
                        selectedProviderId = state.selectedProviderId,
                        onSelect = { viewModel.dispatch(HomeIntent.SelectProvider(it)) }
                    )
                }
            }
            item {
                HomeTabs(
                    tabs = state.tabs,
                    selectedTabId = state.selectedTabId,
                    onSelect = { viewModel.dispatch(HomeIntent.SelectTab(it)) }
                )
            }
            when {
                state.loading && sections.isEmpty() -> {
                    item { HomeLoading() }
                }
                state.error != null && sections.isEmpty() -> {
                    item {
                        Text(
                            text = state.error ?: "Gagal memuat beranda",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = Spacing.lg)
                        )
                    }
                }
                else -> {
                    items(sections.size) { index ->
                        val section = sections[index]
                        MovieCarousel(
                            title = section.title,
                            items = section.items.map { ContentItem(it.id, it.title, it.subtitle, it.badge) },
                            onItemClick = { onOpenDetail(it.id) },
                            onSeeAll = { onOpenCatalog(section.title) }
                        )
                    }
                }
            }
        }
    }
}
