package com.example.musicgaming.ui.juegos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.musicgaming.data.JuegosRepository
import com.example.musicgaming.model.Juego
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class JuegosViewModel : ViewModel() {
    private val repository = JuegosRepository()
    var juego by mutableStateOf<Juego?>(null)
        private set
    var cargando by mutableStateOf(false)
        private set
    var error by mutableStateOf("")
        private set

    fun buscar(consulta: String) {
        if (cargando) return
        if (consulta.isBlank()) {
            error = "Escribe el nombre de un juego."
            juego = null
            return
        }
        cargando = true
        error = ""
        juego = null
        viewModelScope.launch {
            try {
                juego = repository.buscar(consulta)
                if (juego == null) error = "No se encontró el juego."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                error = "No se pudo conectar con FreeToGame."
            } finally {
                cargando = false
            }
        }
    }
}
