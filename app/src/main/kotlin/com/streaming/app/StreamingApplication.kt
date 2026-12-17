package com.streaming.app

import android.app.Application
import com.streaming.app.di.AppModule
import com.streaming.core.network.newtv.NewTvSession

class StreamingApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppModule.init(this)
        NewTvSession.attach(this)
    }
}
