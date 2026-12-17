package com.streaming.feature.notifications.presentation

import com.streaming.core.mvi.MviViewModel

class NotificationViewModel : MviViewModel<NotificationState, NotificationIntent, NotificationEffect>(
    NotificationState(
        items = listOf(
            AppNotification("1", "New Release", "A new title was added to your favorite genre."),
            AppNotification("2", "Download Complete", "Night Horizon is ready to watch offline.")
        )
    )
) {
    override fun reduce(state: NotificationState, intent: NotificationIntent): NotificationState =
        when (intent) {
            is NotificationIntent.MarkRead -> state.copy(items = state.items.map { if (it.id == intent.id) it.copy(read = true) else it })
        }
}
