package com.streaming.feature.updatecenter.domain

class StartAppUpdateUseCase {
    fun invoke(apkUrl: String): Boolean = apkUrl.isNotBlank()
}
