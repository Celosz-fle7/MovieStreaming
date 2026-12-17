package com.streaming.core.network.interceptor

import okhttp3.Interceptor
import okhttp3.Response
import java.util.UUID

class RequestIdInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .header("X-Request-Id", UUID.randomUUID().toString())
            .build()
        return chain.proceed(request)
    }
}
