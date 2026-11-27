package com.example.musicgaming.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.musicgaming.ui.menu.MenuScreen
import com.example.musicgaming.ui.musica.MusicaScreen
import com.example.musicgaming.ui.juegos.JuegosScreen

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    Surface(Modifier.fillMaxSize()) {
        NavHost(navController = nav, startDestination = "menu") {
            composable("menu") {
                MenuScreen(onMusica = { nav.navigate("musica") }, onJuegos = { nav.navigate("juegos") })
            }
            composable("musica") { MusicaScreen(onVolver = { nav.popBackStack() }) }
            composable("juegos") { JuegosScreen(onVolver = { nav.popBackStack() }) }
        }
    }
}
