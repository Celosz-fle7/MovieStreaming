package com.streaming.feature.settings.presentation.genre

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class GenreState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface GenreIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : GenreIntent }
