package com.streaming.feature.splash.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class SplashState(val ready: Boolean = false) : MviState
sealed interface SplashIntent : MviIntent { data object Initialize : SplashIntent }
sealed interface SplashEffect : MviEffect { data class Navigate(val route: String) : SplashEffect }
