package com.streaming.core.network.interceptor

import okhttp3.Interceptor
import okhttp3.Response

class HeaderInterceptor(
    private val appVersion: String = "1.0.0"
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .header("Accept", "application/json")
            .header("X-App-Version", appVersion)
            .header("X-Platform", "android")
            .build()
        return chain.proceed(request)
    }
}
