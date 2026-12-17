package com.streaming.core.mvi

interface MviReducer<S : MviState, I : MviIntent> {
    fun reduce(state: S, intent: I): S
}
