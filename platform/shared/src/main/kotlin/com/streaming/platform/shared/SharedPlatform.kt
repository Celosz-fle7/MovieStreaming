package com.streaming.platform.shared

enum class DevicePlatform { PHONE, TV }

data class PlatformInfo(
    val platform: DevicePlatform,
    val applications: List<String>
)

object SharedPlatform {
    fun allPlatforms(): List<DevicePlatform> = DevicePlatform.entries
}
