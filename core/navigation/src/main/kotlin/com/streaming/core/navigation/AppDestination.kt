package com.streaming.core.navigation

sealed class AppDestination(val route: String) {
    data object Splash : AppDestination("splash")
    data object Onboarding : AppDestination("onboarding")
    data object Auth : AppDestination("auth")
    data object Home : AppDestination("home")
    data object Discover : AppDestination("discover")
    data object Search : AppDestination("search")
    data object Catalog : AppDestination("catalog")
    data object Detail : AppDestination("detail/{contentId}") {
        fun createRoute(contentId: String) = "detail/$contentId"
    }
    data object Player : AppDestination("player/{contentId}") {
        fun createRoute(contentId: String) = "player/$contentId"
    }
    data object MyList : AppDestination("mylist")
    data object ContinueWatching : AppDestination("continue-watching")
    data object Downloads : AppDestination("downloads")
    data object LiveTv : AppDestination("live-tv")
    data object UpdateCenter : AppDestination("update-center")
    data object Settings : AppDestination("settings")
    data object SettingsAppearance : AppDestination("settings/appearance")
    data object SettingsPlayer : AppDestination("settings/player")
    data object SettingsApplication : AppDestination("settings/application")
    data object SettingsData : AppDestination("settings/data-management")
    data object SettingsProvider : AppDestination("settings/provider")
    data object SettingsCatalog : AppDestination("settings/catalog")
    data object SettingsGenre : AppDestination("settings/genre")
    data object SettingsFilter : AppDestination("settings/filter")
    data object Account : AppDestination("settings/account")
    data object Profile : AppDestination("profile")
    data object Subscription : AppDestination("subscription")
    data object ParentalControl : AppDestination("parental-control")
    data object HelpCenter : AppDestination("help-center")
    data object Notifications : AppDestination("notifications")
}
