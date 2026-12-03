package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.remote.JsonPlaceholderService
import com.example.segundoexamenproga3.data.remote.RetrofitClient
import com.example.segundoexamenproga3.model.Publicacion
import com.example.segundoexamenproga3.util.Resultado
import com.example.segundoexamenproga3.util.llamarApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** Repositorio de publicaciones: consume JSONPlaceholder. */
class PublicacionesRepository(
    private val api: JsonPlaceholderService = RetrofitClient.publicacionesApi
) {

    // Checkpoint 2: en memoria. En el Checkpoint 3 se reemplaza por la tabla de Room.
    private val publicaciones = MutableStateFlow<List<Publicacion>>(emptyList())

    fun observarPublicaciones(): Flow<List<Publicacion>> = publicaciones

    suspend fun hayPublicacionesGuardadas(): Boolean = publicaciones.value.isNotEmpty()

    /** Descarga las publicaciones y las guarda. Devuelve cuantas llegaron. */
    suspend fun actualizarPublicaciones(): Resultado<Int> = llamarApi {
        val nuevas = api.obtenerPublicaciones().map { it.aModelo() }
        publicaciones.value = nuevas
        nuevas.size
    }
}
