package com.streaming.core.navigation

sealed interface NavigationCommand {
    data class Navigate(val route: String) : NavigationCommand
    data object NavigateBack : NavigationCommand
    data object NavigateHome : NavigationCommand
    data class OpenDrawer(val open: Boolean) : NavigationCommand
}
