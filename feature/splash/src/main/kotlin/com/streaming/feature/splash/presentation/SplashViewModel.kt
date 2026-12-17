package com.streaming.feature.splash.presentation

import com.streaming.core.mvi.MviViewModel

class SplashViewModel : MviViewModel<SplashState, SplashIntent, SplashEffect>(SplashState()) {
    override fun reduce(state: SplashState, intent: SplashIntent): SplashState = state.copy(ready = true)
}
