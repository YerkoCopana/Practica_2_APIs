package com.example.musicgaming.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MusicGamingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFD5B4FF),
            onPrimary = Color(0xFF351D60),
            secondary = Color(0xFF86E6A6),
            onSecondary = Color(0xFF123F25),
            background = Color(0xFF12121C),
            surface = Color(0xFF12121C),
            surfaceVariant = Color(0xFF292938)
        ),
        content = content
    )
}
