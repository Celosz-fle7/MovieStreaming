package com.streaming.core.media.drm

data class DrmConfig(
    val scheme: String,
    val licenseUrl: String,
    val headers: Map<String, String> = emptyMap()
)

class DrmManager {
    fun buildConfig(scheme: String?, licenseUrl: String?): DrmConfig? {
        if (scheme.isNullOrBlank() || licenseUrl.isNullOrBlank()) return null
        return DrmConfig(scheme = scheme, licenseUrl = licenseUrl)
    }
}
