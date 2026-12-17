package com.streaming.core.network.client

import com.streaming.core.network.interceptor.AuthInterceptor
import com.streaming.core.network.interceptor.HeaderInterceptor
import com.streaming.core.network.interceptor.RequestIdInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiClient(
    private val retrofit: Retrofit
) {
    fun <T> create(service: Class<T>): T = retrofit.create(service)

    companion object {
        fun create(
            baseUrl: String,
            tokenProvider: () -> String? = { null }
        ): ApiClient {
            val okHttpClient = OkHttpConfig.build(
                tokenProvider = tokenProvider
            )
            val retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return ApiClient(retrofit)
        }
    }
}
