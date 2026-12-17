package com.streaming.core.mvi

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

fun <S : MviState> StateFlow<S>.select(selector: (S) -> Any): Flow<Any> = map(selector)
