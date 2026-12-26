package com.streaming.platform.tv.navigation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.BackgroundElevatedDark
import com.streaming.core.designsystem.theme.OutlineDark
import com.streaming.core.designsystem.theme.PrimaryDark

data class TvNavItem(val route: String, val label: String, val icon: ImageVector)

// TV Sidebar with Phone parity: Home, Search, Discover, Daftar Saya, Update Center, Settings, Profile, Help Center
val tvSidebarItems = listOf(
    TvNavItem(TvRoute.HOME, "Home", Icons.Filled.Home),
    TvNavItem(TvRoute.SEARCH, "Search", Icons.Filled.Search),
    TvNavItem(TvRoute.DISCOVER, "Discover", Icons.Filled.Explore),
    TvNavItem(TvRoute.MY_LIST, "Daftar Saya", Icons.Filled.Bookmark),
    TvNavItem(TvRoute.UPDATE_CENTER, "Update Center", Icons.Filled.Refresh),
    TvNavItem(TvRoute.SETTINGS, "Settings", Icons.Filled.Settings),
    TvNavItem(TvRoute.PROFILE, "Profile", Icons.Filled.Person),
    TvNavItem(TvRoute.HELP, "Help Center", Icons.Filled.HelpOutline)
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
    Row(modifier = Modifier.fillMaxHeight()) {
        Surface(
            modifier = Modifier
                .width(width)
                .fillMaxHeight()
                .focusGroup(),
            color = BackgroundElevatedDark,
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
                        Row(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "STREAM",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                maxLines = 1
                            )
                            Text(
                                text = "VOD",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = PrimaryDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    IconButton(onClick = { sidebarState.expanded = !sidebarState.expanded }) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = if (sidebarState.expanded) "Collapse sidebar" else "Expand sidebar",
                            tint = PrimaryDark
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                // Scrollable menu list so no item is clipped on smaller TV screens
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .focusGroup()
                ) {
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
                        text = "StreamingVOD TV",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                    )
                }
            }
        }
        // Clear visual boundary between Sidebar Zone and Content Zone
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(OutlineDark)
        )
    }
}
