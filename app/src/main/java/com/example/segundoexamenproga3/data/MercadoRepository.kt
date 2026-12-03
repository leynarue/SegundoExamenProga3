package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.local.ProductoDao
import com.example.segundoexamenproga3.data.local.TipoCambioDao
import com.example.segundoexamenproga3.data.remote.DummyJsonService
import com.example.segundoexamenproga3.data.remote.FrankfurterService
import com.example.segundoexamenproga3.data.remote.RetrofitClient
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.TipoCambio
import com.example.segundoexamenproga3.util.Resultado
import com.example.segundoexamenproga3.util.llamarApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Repositorio del mercado: consume DummyJSON (productos) y Frankfurter (tipos de cambio)
 * y guarda ambos en Room.
 *
 * Fuente unica de verdad: la pantalla siempre lee de Room; la API solo sirve para llenar Room.
 */
class MercadoRepository(
    private val productoDao: ProductoDao,
    private val tipoCambioDao: TipoCambioDao,
    private val productosApi: DummyJsonService = RetrofitClient.productosApi,
    private val cambioApi: FrankfurterService = RetrofitClient.cambioApi
) {

    // Lo guardado en Room, con o sin internet. Se vuelve a emitir cuando la tabla cambia.
    fun observarProductos(): Flow<List<Producto>> =
        productoDao.observarTodos().map { entidades -> entidades.map { it.aModelo() } }

    fun observarTiposCambio(): Flow<List<TipoCambio>> =
        tipoCambioDao.observarTodos().map { entidades -> entidades.map { it.aModelo() } }

    suspend fun hayProductosGuardados(): Boolean = productoDao.contar() > 0

    /** Descarga los productos y los GUARDA en Room. Devuelve cuantos llegaron. */
    suspend fun actualizarProductos(): Resultado<Int> = llamarApi {
        val nuevos = productosApi.obtenerProductos().products.map { it.aModelo() }
        productoDao.insertarTodos(nuevos.map { it.aEntidad() })
        nuevos.size
    }

    /** Descarga las cotizaciones USD -> EUR y USD -> BOB y las GUARDA en Room. */
    suspend fun actualizarTiposCambio(): Resultado<Int> = llamarApi {
        val nuevos = cambioApi.obtenerTiposCambio(base = "USD", quotes = "EUR,BOB").map { it.aModelo() }
        tipoCambioDao.insertarTodos(nuevos.map { it.aEntidad() })
        nuevos.size
    }
}
