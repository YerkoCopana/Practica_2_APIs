package com.example.musicgaming.ui.musica

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.musicgaming.data.MusicaRepository
import com.example.musicgaming.model.Cancion
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class MusicaViewModel : ViewModel() {
    private val repository = MusicaRepository()
    var cancion by mutableStateOf<Cancion?>(null)
        private set
    var cargando by mutableStateOf(false)
        private set
    var error by mutableStateOf("")
        private set

    fun buscar(consulta: String) {
        if (cargando) return
        if (consulta.isBlank()) {
            error = "Escribe una canción o artista."
            cancion = null
            return
        }
        cargando = true
        error = ""
        cancion = null
        viewModelScope.launch {
            try {
                cancion = repository.buscar(consulta)
                if (cancion == null) error = "No se encontraron canciones."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                error = "No se pudo conectar con iTunes."
            } finally {
                cargando = false
            }
        }
    }
}
