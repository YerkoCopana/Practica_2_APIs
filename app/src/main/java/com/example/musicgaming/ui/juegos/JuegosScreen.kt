package com.example.musicgaming.ui.juegos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@Composable
fun JuegosScreen(onVolver: () -> Unit, vm: JuegosViewModel = viewModel()) {
    var consulta by rememberSaveable { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onVolver) { Text("Volver") }
        Text("Buscar videojuegos", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = consulta, onValueChange = { consulta = it },
            label = { Text("Nombre del videojuego") }, singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { vm.buscar(consulta) },
            enabled = !vm.cargando, modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) { Text("Buscar juego") }
        if (vm.cargando) CircularProgressIndicator()
        if (vm.error.isNotEmpty()) Text(vm.error, color = MaterialTheme.colorScheme.error)
        vm.juego?.let { juego ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AsyncImage(
                        model = juego.imagen,
                        contentDescription = "Imagen del videojuego",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().height(160.dp)
                    )
                    Text(juego.nombre ?: "Sin nombre", style = MaterialTheme.typography.titleLarge)
                    Text("Género: " + (juego.genero ?: "Sin dato"))
                    Text("Plataforma: " + (juego.plataforma ?: "Sin dato"))
                    Text("Datos de FreeToGame", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
