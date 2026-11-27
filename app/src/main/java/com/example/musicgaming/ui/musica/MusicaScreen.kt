package com.example.musicgaming.ui.musica

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@Composable
fun MusicaScreen(onVolver: () -> Unit, vm: MusicaViewModel = viewModel()) {
    var consulta by rememberSaveable { mutableStateOf("") }
    val uriHandler = LocalUriHandler.current
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onVolver) { Text("Volver") }
        Text("Buscar música", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = consulta, onValueChange = { consulta = it },
            label = { Text("Canción o artista") }, singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { vm.buscar(consulta) },
            enabled = !vm.cargando, modifier = Modifier.fillMaxWidth()
        ) { Text("Buscar canción") }
        if (vm.cargando) CircularProgressIndicator()
        if (vm.error.isNotEmpty()) Text(vm.error, color = MaterialTheme.colorScheme.error)
        vm.cancion?.let { cancion ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AsyncImage(
                        model = cancion.portada?.replace("http://", "https://"),
                        contentDescription = "Portada de la canción",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().height(160.dp)
                    )
                    Text(cancion.nombre ?: "Sin nombre", style = MaterialTheme.typography.titleLarge)
                    Text("Artista: " + (cancion.artista ?: "Sin dato"))
                    Text("Álbum: " + (cancion.album ?: "Sin dato"))
                    cancion.enlace?.takeIf { it.startsWith("https://") }?.let { enlace ->
                        TextButton(onClick = { uriHandler.openUri(enlace) }) { Text("Ver en iTunes") }
                    }
                    Text("Datos y portada de iTunes", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
