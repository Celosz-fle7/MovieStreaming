package com.streaming.core.image

interface ImageLoader {
    fun preload(url: String)
    fun clearCache()
}

class PlaceholderImageLoader : ImageLoader {
    private val preloaded = mutableSetOf<String>()
    override fun preload(url: String) { preloaded.add(url) }
    override fun clearCache() { preloaded.clear() }
}
