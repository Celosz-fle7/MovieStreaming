package com.streaming.app.di

import android.content.Context
import com.streaming.app.AppInitializer
import com.streaming.core.datastore.AppPreferences
import com.streaming.core.network.client.ApiClient
import com.streaming.core.security.SecurityManager

object AppModule {
    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
        AppInitializer.initialize()
    }

    fun apiClient(): ApiClient = ApiClient.create(placeholderBaseUrl())

    fun appPreferences(): AppPreferences {
        val ctx = requireNotNull(appContext) { "AppModule not initialized" }
        return AppPreferences(ctx)
    }

    fun securityManager(): SecurityManager {
        val ctx = requireNotNull(appContext) { "AppModule not initialized" }
        return SecurityManager(ctx)
    }

    private fun placeholderBaseUrl(): String = "https://api.placeholder.streamingvod.invalid/"
}
