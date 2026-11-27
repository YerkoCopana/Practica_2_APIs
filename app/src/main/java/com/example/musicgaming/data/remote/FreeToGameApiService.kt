package com.example.musicgaming.data.remote

import com.example.musicgaming.model.Juego
import retrofit2.http.GET

interface FreeToGameApiService {
    @GET("games")
    suspend fun obtenerJuegos(): List<Juego>
}
