package com.streaming.feature.player.data

import com.streaming.core.common.result.AppResult

class PlaybackRepositoryImpl {
    suspend fun startSession(contentId: String): AppResult<String> =
        AppResult.Success("placeholder-manifest-$contentId")
}
