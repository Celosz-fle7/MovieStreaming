package com.streaming.feature.settings.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class SettingsCategory(val id: String, val title: String, val subtitle: String, val route: String)

data class SettingsHomeState(
    val categories: List<SettingsCategory> = listOf(
        SettingsCategory("appearance", "Appearance", "Theme, language, poster layout, animation", "settings/appearance"),
        SettingsCategory("player", "Player", "Quality, audio, subtitle, autoplay, PiP", "settings/player"),
        SettingsCategory("application", "Application", "Notifications, privacy, cache, permissions", "settings/application"),
        SettingsCategory("data", "Data Management", "Storage, downloads, data usage, sync", "settings/data-management"),
        SettingsCategory("provider", "Provider", "Active provider, priority, status, sync", "settings/provider"),
        SettingsCategory("catalog", "Catalog", "Movies, series, episodes, metadata", "settings/catalog"),
        SettingsCategory("genre", "Genre & Categories", "Favorite genres, categories, subcategories", "settings/genre"),
        SettingsCategory("filter", "Advanced Filters", "Year, country, rating, quality, sorting", "settings/filter"),
        SettingsCategory("update", "Update Aplikasi", "Cek pembaruan, versi terpasang dan changelog", "update-center")
    ),
    val accountEntryTitle: String = "Account & Profile"
) : MviState

sealed interface SettingsHomeIntent : MviIntent {
    data class OpenCategory(val route: String) : SettingsHomeIntent
    data object OpenAccount : SettingsHomeIntent
}

sealed interface SettingsHomeEffect : MviEffect {
    data class Navigate(val route: String) : SettingsHomeEffect
}
