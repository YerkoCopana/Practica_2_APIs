package com.example.musicgaming.ui.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuScreen(onMusica: () -> Unit, onJuegos: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Music & Gaming", style = MaterialTheme.typography.headlineLarge)
        Text("Explora música y videojuegos")
        Card(onClick = onMusica, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Música", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text("iTunes · Canciones y artistas")
            }
        }
        Card(onClick = onJuegos, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Videojuegos", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.secondary)
                Text("FreeToGame · Juegos gratuitos")
            }
        }
    }
}
