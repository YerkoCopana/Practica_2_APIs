package com.example.musicgaming.data

import com.example.musicgaming.data.remote.RetrofitClient
import com.example.musicgaming.model.Juego

class JuegosRepository {
    suspend fun buscar(consulta: String): Juego? =
        RetrofitClient.juegosApi.obtenerJuegos().firstOrNull {
            it.nombre?.contains(consulta.trim(), ignoreCase = true) == true
        }
}
