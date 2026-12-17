package com.streaming.feature.player.data

class PlaybackRemoteDataSource {
    suspend fun fetchManifest(contentId: String): String = "placeholder://$contentId"
}
