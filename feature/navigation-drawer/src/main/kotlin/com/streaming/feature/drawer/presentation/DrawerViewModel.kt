package com.streaming.feature.drawer.presentation

import com.streaming.core.mvi.MviViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class DrawerViewModel : MviViewModel<DrawerState, DrawerIntent, DrawerEffect>(DrawerState()) {
    val isOpen = MutableStateFlow(false)

    override fun reduce(state: DrawerState, intent: DrawerIntent): DrawerState = when (intent) {
        is DrawerIntent.Select -> {
            sendEffect(DrawerEffect.Navigate(intent.route))
            state
        }
        DrawerIntent.Close -> {
            isOpen.value = false
            state
        }
        is DrawerIntent.SwitchProfile -> state.copy(activeProfileName = "Profile ${intent.profileId}")
    }
}
