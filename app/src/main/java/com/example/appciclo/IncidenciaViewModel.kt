
package com.example.appciclo

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class IncidenciaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase
        .getDatabase(application)
        .incidenciaDao()
    val incidencias = dao.listar()

    var titulo by mutableStateOf("")
        private set

    var descripcion by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Media")
        private set

    fun actualizarTitulo(valor: String) {
        titulo = valor
    }

    fun actualizarDescripcion(valor: String) {
        descripcion = valor
    }

    fun actualizarPrioridad(valor: String) {
        prioridad = valor
    }

    fun guardarIncidencia() {
        if (titulo.isBlank() || descripcion.isBlank()) return

        viewModelScope.launch {
            dao.insertar(
                Incidencia(
                    titulo = titulo,
                    descripcion = descripcion,
                    prioridad = prioridad
                )
            )

            titulo = ""
            descripcion = ""
            prioridad = "Media"
        }
    }
}
