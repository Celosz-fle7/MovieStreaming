package com.streaming.feature.updatecenter.domain

import com.streaming.feature.updatecenter.presentation.VersionInfo
class GetLatestVersionUseCase {
    operator fun invoke(): VersionInfo = VersionInfo()
}
