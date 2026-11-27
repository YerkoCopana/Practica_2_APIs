package com.example.musicgaming.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL_ITUNES = "https://itunes.apple.com/"
    private const val BASE_URL_JUEGOS = "https://www.freetogame.com/api/"

    private fun crearRetrofit(url: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    val itunesApi: ItunesApiService by lazy {
        crearRetrofit(BASE_URL_ITUNES).create(ItunesApiService::class.java)
    }
    val juegosApi: FreeToGameApiService by lazy {
        crearRetrofit(BASE_URL_JUEGOS).create(FreeToGameApiService::class.java)
    }
}
