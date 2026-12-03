package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.remote.DummyJsonService
import com.example.segundoexamenproga3.data.remote.FrankfurterService
import com.example.segundoexamenproga3.data.remote.RetrofitClient
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.TipoCambio
import com.example.segundoexamenproga3.util.Resultado
import com.example.segundoexamenproga3.util.llamarApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Repositorio del mercado: consume DummyJSON (productos) y Frankfurter (tipos de cambio).
 * Es la unica clase que llama a estas dos APIs.
 */
class MercadoRepository(
    private val productosApi: DummyJsonService = RetrofitClient.productosApi,
    private val cambioApi: FrankfurterService = RetrofitClient.cambioApi
) {

    // Checkpoint 2: los datos descargados se guardan solo en memoria.
    // En el Checkpoint 3 estas listas se reemplazan por las tablas de Room.
    private val productos = MutableStateFlow<List<Producto>>(emptyList())
    private val tiposCambio = MutableStateFlow<List<TipoCambio>>(emptyList())

    fun observarProductos(): Flow<List<Producto>> = productos

    fun observarTiposCambio(): Flow<List<TipoCambio>> = tiposCambio

    suspend fun hayProductosGuardados(): Boolean = productos.value.isNotEmpty()

    /** Descarga los productos y los guarda. Devuelve cuantos llegaron. */
    suspend fun actualizarProductos(): Resultado<Int> = llamarApi {
        val nuevos = productosApi.obtenerProductos().products.map { it.aModelo() }
        productos.value = nuevos
        nuevos.size
    }

    /** Descarga las cotizaciones USD -> EUR y USD -> BOB y las guarda. */
    suspend fun actualizarTiposCambio(): Resultado<Int> = llamarApi {
        val nuevos = cambioApi.obtenerTiposCambio(base = "USD", quotes = "EUR,BOB").map { it.aModelo() }
        tiposCambio.value = nuevos
        nuevos.size
    }
}
