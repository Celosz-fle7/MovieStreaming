package com.streaming.core.mvi

data class ShowMessageEffect(val message: String) : MviEffect
data class NavigateEffect(val route: String) : MviEffect
