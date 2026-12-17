package com.streaming.core.mvi

fun interface IntentHandler<I : MviIntent> {
    fun handle(intent: I)
}
