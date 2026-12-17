package com.streaming.platform.phone.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

data class PhoneBottomDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomDestinations = listOf(
    PhoneBottomDestination(PhoneRoute.HOME, "Home", Icons.Filled.Home),
    PhoneBottomDestination(PhoneRoute.DISCOVER, "Discover", Icons.Filled.Explore),
    PhoneBottomDestination(PhoneRoute.MY_LIST, "My List", Icons.Filled.Star),
    PhoneBottomDestination(PhoneRoute.DOWNLOADS, "Downloads", Icons.Filled.Download),
    PhoneBottomDestination(PhoneRoute.SETTINGS, "Settings", Icons.Filled.Settings)
)

@Composable
fun PhoneBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        bottomDestinations.forEach { destination ->
            NavigationBarItem(
                selected = currentRoute == destination.route,
                onClick = { onNavigate(destination.route) },
                icon = { Icon(destination.icon, contentDescription = destination.label) },
                label = { Text(destination.label) }
            )
        }
    }
}
