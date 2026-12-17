package com.streaming.platform.tv.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class TvNavItem(val route: String, val label: String)

val tvSidebarItems = listOf(
    TvNavItem(TvRoute.HOME, "Home"),
    TvNavItem(TvRoute.SEARCH, "Search"),
    TvNavItem(TvRoute.UPDATE_CENTER, "Update Center"),
    TvNavItem(TvRoute.SETTINGS, "Settings"),
    TvNavItem(TvRoute.PROFILE, "Profile"),
    TvNavItem(TvRoute.HELP, "Help Center")
)

@Composable
fun TvMainSidebar(
    selectedRoute: String,
    onNavigate: (String) -> Unit
) {
    Surface(modifier = Modifier.width(240.dp).fillMaxHeight()) {
        Column(modifier = Modifier.padding(vertical = 24.dp)) {
            Text(
                text = "StreamingVOD",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            tvSidebarItems.forEach { item ->
                val icon = when (item.route) {
                    TvRoute.HOME -> Icons.Filled.Home
                    TvRoute.SEARCH -> Icons.Filled.Search
                    TvRoute.UPDATE_CENTER -> Icons.Filled.Refresh
                    TvRoute.SETTINGS -> Icons.Filled.Settings
                    TvRoute.PROFILE -> Icons.Filled.Person
                    else -> Icons.Filled.Info
                }
                TvSidebarItem(
                    label = item.label,
                    icon = icon,
                    selected = selectedRoute == item.route,
                    onClick = { onNavigate(item.route) }
                )
            }
        }
    }
}
