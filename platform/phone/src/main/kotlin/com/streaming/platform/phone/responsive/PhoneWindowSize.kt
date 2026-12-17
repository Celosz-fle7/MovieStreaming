package com.streaming.platform.phone.responsive

enum class PhoneWindowSize { COMPACT, MEDIUM, EXPANDED }

fun phoneWindowSize(widthDp: Int): PhoneWindowSize = when {
    widthDp < 600 -> PhoneWindowSize.COMPACT
    widthDp < 840 -> PhoneWindowSize.MEDIUM
    else -> PhoneWindowSize.EXPANDED
}