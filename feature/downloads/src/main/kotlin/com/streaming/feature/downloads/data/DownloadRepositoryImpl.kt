package com.streaming.feature.downloads.data

import com.streaming.feature.downloads.presentation.DownloadItem

class DownloadRepositoryImpl {
    suspend fun list(): List<DownloadItem> = emptyList()
}
