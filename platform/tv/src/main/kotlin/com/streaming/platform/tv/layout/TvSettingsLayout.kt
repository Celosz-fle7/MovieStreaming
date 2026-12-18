package com.streaming.platform.tv.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.BackgroundDark
import com.streaming.core.designsystem.theme.BackgroundElevatedDark
import com.streaming.core.designsystem.theme.FocusGlowIndigo
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.Spacing
import com.streaming.feature.settings.presentation.SettingsHomeScreen
import com.streaming.feature.settings.presentation.account.AccountHomeScreen
import com.streaming.feature.settings.presentation.appearance.AppearanceScreen
import com.streaming.feature.settings.presentation.application.ApplicationSettingsScreen
import com.streaming.feature.settings.presentation.catalog.CatalogSettingsScreen
import com.streaming.feature.settings.presentation.datamanagement.DataSettingsScreen
import com.streaming.feature.settings.presentation.filter.FilterSettingsScreen
import com.streaming.feature.settings.presentation.genre.GenreSettingsScreen
import com.streaming.feature.settings.presentation.player.PlayerSettingsScreen
import com.streaming.feature.settings.presentation.provider.ProviderSettingsScreen
import com.streaming.feature.updatecenter.presentation.UpdateCenterScreen

private data class TvSettingsCategory(val id: String, val label: String, val icon: ImageVector)

private val tvSettingsCategories = listOf(
    TvSettingsCategory("account", "Account & Profile", Icons.Filled.Person),
    TvSettingsCategory("appearance", "Appearance", Icons.Filled.Palette),
    TvSettingsCategory("player", "Player", Icons.Filled.PlayArrow),
    TvSettingsCategory("application", "Application", Icons.Filled.Info),
    TvSettingsCategory("data", "Data & Storage", Icons.Filled.Storage),
    TvSettingsCategory("provider", "Provider", Icons.Filled.Cloud),
    TvSettingsCategory("catalog", "Catalog", Icons.Filled.Movie),
    TvSettingsCategory("genre", "Genre", Icons.Filled.Category),
    TvSettingsCategory("filter", "Filter", Icons.Filled.Tune),
    TvSettingsCategory("update", "Update Aplikasi", Icons.Filled.Refresh)
)

@Composable
fun TvSettingsLayout(
    onNavigate: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    var selectedId by remember { mutableStateOf("appearance") }
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        // Zone A: Settings Category Sidebar Zone
        Surface(
            modifier = Modifier
                .width(260.dp)
                .fillMaxHeight()
                .focusGroup(),
            color = BackgroundElevatedDark,
            tonalElevation = 1.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(vertical = Spacing.xl)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryDark,
                    modifier = Modifier.padding(horizontal = Spacing.xl, vertical = Spacing.sm)
                )
                tvSettingsCategories.forEach { category ->
                    TvSettingsCategoryRow(
                        category = category,
                        selected = selectedId == category.id,
                        onClick = {
                            // Switch right-side pane in-place; do NOT navigate to unregistered settings/* routes
                            selectedId = category.id
                        }
                    )
                }
            }
        }
        // Boundary divider between Settings Sidebar Zone and Detail Pane Zone
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(OutlineDark)
        )
        // Zone B: Settings Right-Side Content Zone
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(BackgroundDark)
                .focusGroup()
        ) {
            when (selectedId) {
                "account" -> AccountHomeScreen(
                    onOpenSection = { onNavigate("settings/account/$it") },
                    onBack = onBack
                )
                "appearance" -> AppearanceScreen(onBack = onBack)
                "player" -> PlayerSettingsScreen(onBack = onBack)
                "application" -> ApplicationSettingsScreen(onBack = onBack)
                "data" -> DataSettingsScreen(onBack = onBack)
                "provider" -> ProviderSettingsScreen(onBack = onBack)
                "catalog" -> CatalogSettingsScreen(onBack = onBack)
                "genre" -> GenreSettingsScreen(onBack = onBack)
                "filter" -> FilterSettingsScreen(onBack = onBack)
                "update" -> UpdateCenterScreen(onBack = onBack)
                else -> SettingsHomeScreen(onNavigate = onNavigate, onBack = onBack)
            }
        }
    }
}

@Composable
private fun TvSettingsCategoryRow(
    category: TvSettingsCategory,
    selected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    val background = when {
        selected -> PrimaryDark
        focused -> PrimaryDark.copy(alpha = 0.25f)
        else -> Color.Transparent
    }
    val borderColor = if (focused) FocusGlowIndigo else Color.Transparent
    val contentColor = if (selected || focused) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 3.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(background)
            .border(1.5.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.label,
            tint = contentColor
        )
        Text(
            text = category.label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = contentColor,
            modifier = Modifier.padding(start = 12.dp),
            maxLines = 1
        )
    }
}
