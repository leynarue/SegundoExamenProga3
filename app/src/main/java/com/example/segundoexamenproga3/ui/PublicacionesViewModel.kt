package com.example.segundoexamenproga3.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundoexamenproga3.data.PublicacionesRepository
import com.example.segundoexamenproga3.data.local.AppDatabase
import com.example.segundoexamenproga3.model.Publicacion
import com.example.segundoexamenproga3.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PublicacionesUiState(
    val publicaciones: List<Publicacion> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

class PublicacionesViewModel(application: Application) : AndroidViewModel(application) {

    private val baseDeDatos = AppDatabase.obtener(application)
    private val repositorio = PublicacionesRepository(baseDeDatos.publicacionDao())

    private val cargando = MutableStateFlow(false)
    private val error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<PublicacionesUiState> = combine(
        repositorio.observarPublicaciones(),
        cargando,
        error
    ) { publicaciones, cargando, error ->
        PublicacionesUiState(publicaciones, cargando, error)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PublicacionesUiState(cargando = true)
    )

    init {
        viewModelScope.launch {
            // Si Room ya tiene publicaciones se muestran sin llamar a la API.
            if (!repositorio.hayPublicacionesGuardadas()) actualizar()
        }
    }

    /** Descarga las publicaciones. Tambien sirve como "Reintentar". */
    fun actualizar() {
        if (cargando.value) return
        cargando.value = true
        error.value = null
        viewModelScope.launch {
            val resultado = repositorio.actualizarPublicaciones()
            error.value = (resultado as? Resultado.Error)?.mensaje
            cargando.value = false
        }
    }
}
