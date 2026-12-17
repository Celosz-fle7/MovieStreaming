package com.streaming.core.mvi

typealias StateReducer<S> = (S, MviIntent) -> S
