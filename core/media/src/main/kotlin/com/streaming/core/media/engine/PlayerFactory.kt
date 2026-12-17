package com.streaming.core.media.engine

import android.content.Context

object PlayerFactory {
    fun create(context: Context): Media3Engine = Media3Engine(context)
}
