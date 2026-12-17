package com.streaming.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.components.AppButton
import com.streaming.core.designsystem.components.AppIconButton
import com.streaming.core.designsystem.components.ContentItem
import com.streaming.core.designsystem.components.ContentRow
import com.streaming.core.designsystem.components.LoadingShimmer
import com.streaming.core.designsystem.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenContent: (String) -> Unit = {},
    onOpenDrawer: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenDetail: (String) -> Unit = onOpenContent
) {
    val viewModel = remember { HomeViewModel() }
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) { viewModel.dispatch(HomeIntent.Load) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("StreamingVOD") },
                navigationIcon = {
                    AppIconButton(icon = Icons.Filled.Menu, contentDescription = "Menu", onClick = onOpenDrawer)
                },
                actions = {
                    AppIconButton(icon = Icons.Filled.Search, contentDescription = "Search", onClick = onOpenSearch)
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.xl)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.surfaceVariant,
                                    MaterialTheme.colorScheme.background
                                )
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(Spacing.lg),
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Text(text = state.heroTitle, style = MaterialTheme.typography.headlineLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(text = state.heroSubtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        AppButton(text = "Play Now", onClick = { onOpenContent("featured-1") })
                    }
                }
            }
            if (state.loading && state.sections.isEmpty()) {
                item { LoadingShimmer(modifier = Modifier.padding(horizontal = Spacing.lg)) }
            }
            items(state.sections.size) { index ->
                val section = state.sections[index]
                ContentRow(
                    title = section.title,
                    items = section.items.map { ContentItem(it.id, it.title, it.subtitle, it.badge) },
                    onItemClick = { onOpenDetail(it.id) }
                )
            }
        }
    }
}
