package com.example.musicgaming

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.musicgaming.ui.navigation.AppNavigation
import com.example.musicgaming.ui.theme.MusicGamingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MusicGamingTheme { AppNavigation() } }
    }
}
