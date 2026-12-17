package com.streaming.core.contract.response

data class ProfileResponse(
    val id: String = "",
    val accountId: String = "",
    val name: String = "",
    val avatarUrl: String? = null,
    val isKids: Boolean = false,
    val language: String = "id",
    val maturityRating: String = "all"
)

data class SubscriptionResponse(
    val planCode: String = "free",
    val planName: String = "Free",
    val active: Boolean = true,
    val expiresAt: String? = null,
    val features: List<String> = emptyList()
)

data class PlanResponse(
    val code: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val currency: String = "IDR",
    val durationDays: Int = 30,
    val features: List<String> = emptyList()
)

data class UpdateInfoResponse(
    val versionCode: Int = 1,
    val versionName: String = "1.0.0",
    val minimumSupportedVersionCode: Int = 1,
    val mandatory: Boolean = false,
    val apkUrl: String = "",
    val releaseNotes: List<String> = emptyList(),
    val maintenance: Boolean = false,
    val maintenanceMessage: String = ""
)

data class NotificationResponse(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val type: String = "info",
    val read: Boolean = false,
    val createdAt: String? = null
)

data class ProviderResponse(
    val id: String = "",
    val name: String = "",
    val enabled: Boolean = true,
    val priority: Int = 0,
    val status: String = "unknown",
    val lastSyncAt: String? = null
)

data class DownloadItemResponse(
    val id: String = "",
    val contentId: String = "",
    val title: String = "",
    val state: String = "queued",
    val progress: Int = 0,
    val quality: String = "auto",
    val sizeBytes: Long = 0L
)
