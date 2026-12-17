package com.streaming.feature.settings.presentation.player

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class PlayerSettingsState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface PlayerSettingsIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : PlayerSettingsIntent }
