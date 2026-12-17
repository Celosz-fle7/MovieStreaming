package com.streaming.app

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.streaming.core.designsystem.theme.AppTheme
import com.streaming.platform.phone.navigation.PhoneAppRoot
import com.streaming.platform.tv.navigation.TvAppRoot

class MainActivity : ComponentActivity() {

    private val viewModel: MainActivityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val isTv = (resources.configuration.uiMode and Configuration.UI_MODE_TYPE_MASK) ==
            Configuration.UI_MODE_TYPE_TELEVISION
        setContent {
            val state by viewModel.state.collectAsStateWithLifecycle()
            AppTheme(darkTheme = state.darkTheme) {
                if (isTv) {
                    TvAppRoot()
                } else {
                    PhoneAppRoot()
                }
            }
        }
    }
}
