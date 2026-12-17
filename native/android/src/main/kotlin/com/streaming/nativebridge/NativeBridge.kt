package com.streaming.nativebridge

object NativeBridge {
    private val loaded: Boolean = NativeLoader.load()

    private external fun version(): String
    private external fun deviceFingerprint(input: String): String
    private external fun extractMetadataHeader(path: String): String
    private external fun processEvent(name: String, payload: String): String

    fun isLoaded(): Boolean = loaded

    fun getVersion(): String = if (loaded) runCatching { version() }.getOrDefault("unavailable") else "unavailable"

    fun fingerprint(input: String): String =
        if (loaded) runCatching { deviceFingerprint(input) }.getOrDefault("") else input.hashCode().toString()

    fun metadataHeader(path: String): String =
        if (loaded) runCatching { extractMetadataHeader(path) }.getOrDefault("") else ""

    fun event(name: String, payload: String): String =
        if (loaded) runCatching { processEvent(name, payload) }.getOrDefault("") else ""
}
