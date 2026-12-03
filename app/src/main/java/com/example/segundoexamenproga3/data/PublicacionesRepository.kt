package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.local.PublicacionDao
import com.example.segundoexamenproga3.data.remote.JsonPlaceholderService
import com.example.segundoexamenproga3.data.remote.RetrofitClient
import com.example.segundoexamenproga3.model.Publicacion
import com.example.segundoexamenproga3.util.Resultado
import com.example.segundoexamenproga3.util.llamarApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Repositorio de publicaciones: consume JSONPlaceholder y guarda en Room. */
class PublicacionesRepository(
    private val publicacionDao: PublicacionDao,
    private val api: JsonPlaceholderService = RetrofitClient.publicacionesApi
) {

    fun observarPublicaciones(): Flow<List<Publicacion>> =
        publicacionDao.observarTodas().map { entidades -> entidades.map { it.aModelo() } }

    suspend fun hayPublicacionesGuardadas(): Boolean = publicacionDao.contar() > 0

    /** Descarga las publicaciones y las GUARDA en Room. Devuelve cuantas llegaron. */
    suspend fun actualizarPublicaciones(): Resultado<Int> = llamarApi {
        val nuevas = api.obtenerPublicaciones().map { it.aModelo() }
        publicacionDao.insertarTodas(nuevas.map { it.aEntidad() })
        nuevas.size
    }
}
