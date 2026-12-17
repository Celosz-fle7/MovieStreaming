package com.streaming.app

import android.app.Application
import com.streaming.app.di.AppModule

class StreamingApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppModule.init(this)
    }
}
