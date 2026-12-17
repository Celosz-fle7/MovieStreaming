package com.streaming.platform.tv.navigation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

data class TvNavItem(val route: String, val label: String, val icon: ImageVector)

val tvSidebarItems = listOf(
    TvNavItem(TvRoute.HOME, "Home", Icons.Filled.Home),
    TvNavItem(TvRoute.DISCOVER, "Discover", Icons.Filled.Explore),
    TvNavItem(TvRoute.SEARCH, "Search", Icons.Filled.Search),
    TvNavItem(TvRoute.MY_LIST, "My List", Icons.Filled.Star),
    TvNavItem(TvRoute.DOWNLOADS, "Downloads", Icons.Filled.Download),
    TvNavItem(TvRoute.UPDATE_CENTER, "Update Center", Icons.Filled.Refresh),
    TvNavItem(TvRoute.SETTINGS, "Settings", Icons.Filled.Settings),
    TvNavItem(TvRoute.PROFILE, "Profile", Icons.Filled.Person),
    TvNavItem(TvRoute.HELP, "Help Center", Icons.Filled.Info)
)

@Composable
fun TvMainSidebar(
    selectedRoute: String,
    sidebarState: TvSidebarState = rememberTvSidebarState(),
    onNavigate: (String) -> Unit
) {
    val width by animateDpAsState(
        targetValue = if (sidebarState.expanded) 240.dp else 84.dp,
        label = "sidebarWidth"
    )
    Surface(
        modifier = Modifier.width(width).fillMaxHeight(),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(vertical = 20.dp),
            horizontalAlignment = if (sidebarState.expanded) Alignment.Start else Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = if (sidebarState.expanded) 20.dp else 0.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (sidebarState.expanded) Arrangement.SpaceBetween else Arrangement.Center
            ) {
                if (sidebarState.expanded) {
                    Text(
                        text = "StreamingVOD",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                }
                IconButton(onClick = { sidebarState.expanded = !sidebarState.expanded }) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = if (sidebarState.expanded) "Collapse sidebar" else "Expand sidebar",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                tvSidebarItems.forEach { item ->
                    TvSidebarItem(
                        label = item.label,
                        icon = item.icon,
                        selected = selectedRoute == item.route,
                        expanded = sidebarState.expanded,
                        onClick = {
                            sidebarState.selectedRoute = item.route
                            onNavigate(item.route)
                        }
                    )
                }
            }
            if (sidebarState.expanded) {
                Text(
                    text = "Version 1.0.0",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
    }
}
