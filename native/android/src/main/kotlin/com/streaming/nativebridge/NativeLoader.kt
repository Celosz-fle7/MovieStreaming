package com.streaming.nativebridge

object NativeLoader {
    fun load(): Boolean = runCatching {
        System.loadLibrary("jni_bridge")
        true
    }.getOrDefault(false)
}
