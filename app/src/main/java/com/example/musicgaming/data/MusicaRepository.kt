package com.example.musicgaming.data

import com.example.musicgaming.data.remote.RetrofitClient
import com.example.musicgaming.model.Cancion

class MusicaRepository {
    suspend fun buscar(consulta: String): Cancion? =
        RetrofitClient.itunesApi.buscarCanciones(consulta.trim()).canciones?.firstOrNull()
}
