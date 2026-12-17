package com.streaming.feature.drawer.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class DrawerMenuItem(val id: String, val label: String, val route: String, val badge: String? = null)

data class DrawerState(
    val items: List<DrawerMenuItem> = listOf(
        DrawerMenuItem("home", "Home", "home"),
        DrawerMenuItem("discover", "Discover", "discover"),
        DrawerMenuItem("mylist", "My List", "mylist"),
        DrawerMenuItem("downloads", "Downloads", "downloads"),
        DrawerMenuItem("live", "Live TV", "live-tv"),
        DrawerMenuItem("update", "Update Center", "update-center", "1"),
        DrawerMenuItem("settings", "Settings", "settings"),
        DrawerMenuItem("profile", "Profile", "profile"),
        DrawerMenuItem("help", "Help Center", "help-center")
    ),
    val activeProfileName: String = "Main Profile",
    val versionName: String = "1.0.0",
    val hasUpdate: Boolean = true
) : MviState

sealed interface DrawerIntent : MviIntent {
    data class Select(val route: String) : DrawerIntent
    data object Close : DrawerIntent
    data class SwitchProfile(val profileId: String) : DrawerIntent
}

sealed interface DrawerEffect : MviEffect {
    data class Navigate(val route: String) : DrawerEffect
}
