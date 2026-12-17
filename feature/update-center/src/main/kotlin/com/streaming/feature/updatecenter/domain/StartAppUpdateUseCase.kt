package com.streaming.feature.updatecenter.domain

class StartAppUpdateUseCase {
    operator fun invoke(apkUrl: String): Boolean = apkUrl.isNotBlank()
}
