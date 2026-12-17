package com.streaming.core.navigation

sealed interface NavigationEvent {
    data class ToRoute(val route: String) : NavigationEvent
    data object Back : NavigationEvent
}
