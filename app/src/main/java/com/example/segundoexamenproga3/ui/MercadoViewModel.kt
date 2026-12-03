package com.example.segundoexamenproga3.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.segundoexamenproga3.data.MercadoRepository
import com.example.segundoexamenproga3.data.local.AppDatabase
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.TipoCambio
import com.example.segundoexamenproga3.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Todo lo que la pantalla del mercado necesita para dibujarse.
data class MercadoUiState(
    val productos: List<Producto> = emptyList(),
    val tiposCambio: List<TipoCambio> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

// AndroidViewModel: da acceso al contexto de la app, necesario para abrir la base de datos.
class MercadoViewModel(application: Application) : AndroidViewModel(application) {

    private val baseDeDatos = AppDatabase.obtener(application)
    private val repositorio = MercadoRepository(baseDeDatos.productoDao(), baseDeDatos.tipoCambioDao())

    // Estado de la conexion: solo este ViewModel lo cambia.
    private val cargando = MutableStateFlow(false)
    private val error = MutableStateFlow<String?>(null)

    // Lo que ve la pantalla = datos guardados en Room + estado de la conexion.
    val uiState: StateFlow<MercadoUiState> = combine(
        repositorio.observarProductos(),
        repositorio.observarTiposCambio(),
        cargando,
        error
    ) { productos, tiposCambio, cargando, error ->
        MercadoUiState(productos, tiposCambio, cargando, error)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MercadoUiState(cargando = true)
    )

    init {
        viewModelScope.launch {
            // Si Room ya tiene datos se muestran al instante y NO se llama a la API.
            if (!repositorio.hayProductosGuardados()) actualizar()
        }
    }

    /** Descarga productos y tipos de cambio. Tambien sirve como "Reintentar". */
    fun actualizar() {
        if (cargando.value) return
        cargando.value = true
        error.value = null
        viewModelScope.launch {
            val resultadoProductos = repositorio.actualizarProductos()
            val resultadoCambio = repositorio.actualizarTiposCambio()
            // Si alguna de las dos llamadas fallo, se muestra su mensaje.
            error.value = (resultadoProductos as? Resultado.Error)?.mensaje
                ?: (resultadoCambio as? Resultado.Error)?.mensaje
            cargando.value = false
        }
    }
}
