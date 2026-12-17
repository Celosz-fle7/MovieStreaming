package com.streaming.core.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.Flow

interface NavigationCoordinator {
    val commands: Flow<NavigationCommand>
    fun navigate(route: String)
    fun back()
}

class DefaultNavigationCoordinator : NavigationCoordinator {
    private val _commands = MutableSharedFlow<NavigationCommand>(extraBufferCapacity = 8)
    override val commands: SharedFlow<NavigationCommand> = _commands.asSharedFlow()

    override fun navigate(route: String) {
        _commands.tryEmit(NavigationCommand.Navigate(route))
    }

    override fun back() {
        _commands.tryEmit(NavigationCommand.NavigateBack)
    }
}
