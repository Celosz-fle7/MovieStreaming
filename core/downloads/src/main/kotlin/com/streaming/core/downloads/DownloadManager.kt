package com.streaming.core.downloads

data class DownloadRequest(
    val id: String,
    val contentId: String,
    val url: String,
    val title: String,
    val quality: String = "auto"
)

interface DownloadManager {
    fun enqueue(request: DownloadRequest)
    fun pause(id: String)
    fun resume(id: String)
    fun delete(id: String)
}
