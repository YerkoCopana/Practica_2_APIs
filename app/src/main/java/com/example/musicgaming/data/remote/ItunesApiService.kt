package com.example.musicgaming.data.remote

import com.example.musicgaming.model.CancionesRespuesta
import retrofit2.http.GET
import retrofit2.http.Query

interface ItunesApiService {
    @GET("search")
    suspend fun buscarCanciones(
        @Query("term") consulta: String,
        @Query("media") media: String = "music",
        @Query("entity") entidad: String = "song",
        @Query("limit") limite: Int = 1,
        @Query("explicit") explicito: String = "No"
    ): CancionesRespuesta
}
