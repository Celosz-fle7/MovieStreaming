package com.streaming.feature.downloads.presentation

import com.streaming.core.mvi.MviViewModel

class DownloadViewModel : MviViewModel<DownloadState, DownloadIntent, DownloadEffect>(
    DownloadState(items = listOf(DownloadItem("d1", "Night Horizon", 45, "downloading"), DownloadItem("d2", "Silent City", 100, "completed")))
) {
    override fun reduce(state: DownloadState, intent: DownloadIntent): DownloadState = when (intent) {
        DownloadIntent.Load -> state.copy(loading = false)
        is DownloadIntent.Start -> state.copy(items = state.items + DownloadItem(intent.id, intent.title, 0, "queued"))
        is DownloadIntent.Pause -> state.copy(items = state.items.map { if (it.id == intent.id) it.copy(state = "paused") else it })
        is DownloadIntent.Delete -> state.copy(items = state.items.filterNot { it.id == intent.id })
    }
}
