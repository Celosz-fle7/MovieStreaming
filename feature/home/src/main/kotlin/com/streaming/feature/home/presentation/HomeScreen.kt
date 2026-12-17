package com.streaming.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppIconButton
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.home.presentation.components.HeroBanner
import com.streaming.feature.home.presentation.components.HomeLoading
import com.streaming.feature.home.presentation.components.MovieCarousel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenContent: (String) -> Unit = {},
    onOpenDrawer: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenProviders: () -> Unit = {},
    onOpenDetail: (String) -> Unit = onOpenContent
) {
    val viewModel = remember { HomeViewModel() }
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) { viewModel.dispatch(HomeIntent.Load) }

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
                    AppIconButton(icon = Icons.Filled.Search, contentDescription = "Search", onClick = onOpenSearch)
                    AppIconButton(icon = Icons.Filled.Person, contentDescription = "Menu & profile", onClick = onOpenDrawer)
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
            verticalArrangement = Arrangement.spacedBy(Spacing.xl)
        ) {
            item {
                HeroBanner(
                    title = state.heroTitle,
                    subtitle = state.heroSubtitle,
                    onPlay = { onOpenContent("featured-1") }
                )
            }
            if (state.loading && state.sections.isEmpty()) {
                item { HomeLoading() }
            }
            items(state.sections.size) { index ->
                val section = state.sections[index]
                MovieCarousel(
                    title = section.title,
                    items = section.items.map { ContentItem(it.id, it.title, it.subtitle, it.badge) },
                    onItemClick = { onOpenDetail(it.id) }
                )
            }
        }
    }
}
