package com.example.musicgaming.model

import com.google.gson.annotations.SerializedName

data class Cancion(
    @SerializedName("trackName") val nombre: String?,
    @SerializedName("artistName") val artista: String?,
    @SerializedName("collectionName") val album: String?,
    @SerializedName("artworkUrl100") val portada: String?,
    @SerializedName("trackViewUrl") val enlace: String?
)

data class CancionesRespuesta(
    @SerializedName("results") val canciones: List<Cancion>?
)
