package com.streaming.feature.notifications.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class AppNotification(val id: String, val title: String, val message: String, val read: Boolean = false)

data class NotificationState(val items: List<AppNotification> = emptyList()) : MviState
sealed interface NotificationIntent : MviIntent { data class MarkRead(val id: String) : NotificationIntent }
sealed interface NotificationEffect : MviEffect
