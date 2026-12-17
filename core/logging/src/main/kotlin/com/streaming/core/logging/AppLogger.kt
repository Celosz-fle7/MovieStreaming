package com.streaming.core.logging

import android.util.Log

object AppLogger {
    private const val DEFAULT_TAG = "StreamingVOD"
    fun info(tag: String = DEFAULT_TAG, message: String) { Log.i(tag, message) }
    fun warn(tag: String = DEFAULT_TAG, message: String) { Log.w(tag, message) }
    fun error(tag: String = DEFAULT_TAG, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.e(tag, message, throwable) else Log.e(tag, message)
    }
}
