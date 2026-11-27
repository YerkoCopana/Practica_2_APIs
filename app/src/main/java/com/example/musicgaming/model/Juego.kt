package com.example.musicgaming.model

import com.google.gson.annotations.SerializedName

data class Juego(
    @SerializedName("title") val nombre: String?,
    @SerializedName("thumbnail") val imagen: String?,
    @SerializedName("genre") val genero: String?,
    @SerializedName("platform") val plataforma: String?
)
