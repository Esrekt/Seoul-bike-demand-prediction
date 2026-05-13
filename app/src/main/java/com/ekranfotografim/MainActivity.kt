package com.ekranfotografim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ekranfotografim.navigation.AppNavHost
import com.ekranfotografim.ui.theme.EkranFotografimTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EkranFotografimTheme { AppNavHost() }
        }
    }
}
