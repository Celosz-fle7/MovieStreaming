package com.streaming.platform.phone.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

data class PhoneBottomDestination(val route: String, val label: String)

private val bottomDestinations = listOf(
    PhoneBottomDestination(PhoneRoute.HOME, "Home"),
    PhoneBottomDestination(PhoneRoute.SEARCH, "Search"),
    PhoneBottomDestination(PhoneRoute.MY_LIST, "My List"),
    PhoneBottomDestination(PhoneRoute.SETTINGS, "Settings")
)

@Composable
fun PhoneBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        bottomDestinations.forEachIndexed { index, destination ->
            val icon = when (index) {
                0 -> Icons.Filled.Home
                1 -> Icons.Filled.Search
                2 -> Icons.Filled.Star
                else -> Icons.Filled.Settings
            }
            NavigationBarItem(
                selected = currentRoute == destination.route,
                onClick = { onNavigate(destination.route) },
                icon = { Icon(icon, contentDescription = destination.label) },
                label = { Text(destination.label) }
            )
        }
    }
}
