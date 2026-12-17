package com.streaming.core.permissions

import android.Manifest

object PermissionManager {
    val notificationPermissions: List<String> = listOf(Manifest.permission.POST_NOTIFICATIONS)
    const val STORAGE_PERMISSION = Manifest.permission.READ_MEDIA_VIDEO
}
