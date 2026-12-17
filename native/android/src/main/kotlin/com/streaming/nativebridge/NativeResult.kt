package com.streaming.nativebridge

sealed interface NativeResult<out T> {
    data class Success<T>(val data: T) : NativeResult<T>
    data class Failure(val message: String) : NativeResult<Nothing>
}
