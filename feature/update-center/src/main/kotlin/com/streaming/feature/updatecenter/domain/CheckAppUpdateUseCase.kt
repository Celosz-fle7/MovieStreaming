package com.streaming.feature.updatecenter.domain

import com.streaming.feature.updatecenter.presentation.VersionInfo
class CheckAppUpdateUseCase {
    operator fun invoke(): VersionInfo = VersionInfo(versionCode = 1, versionName = "1.0.0", releaseNotes = listOf("Placeholder release"))
}
