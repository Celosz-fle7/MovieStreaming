package com.streaming.core.network.client

import com.streaming.core.network.interceptor.AuthInterceptor
import com.streaming.core.network.interceptor.HeaderInterceptor
import com.streaming.core.network.interceptor.RequestIdInterceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

object OkHttpConfig {
    fun build(
        tokenProvider: () -> String? = { null }
    ): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(HeaderInterceptor())
        .addInterceptor(RequestIdInterceptor())
        .addInterceptor(AuthInterceptor(tokenProvider))
        .build()
}
