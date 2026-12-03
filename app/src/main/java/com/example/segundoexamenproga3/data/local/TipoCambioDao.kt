package com.example.segundoexamenproga3.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TipoCambioDao {

    @Query("SELECT * FROM tipos_cambio ORDER BY monedaCotizada ASC")
    fun observarTodos(): Flow<List<TipoCambioEntity>>

    // Con la clave compuesta, REPLACE deja siempre la cotizacion mas reciente de cada par.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(tipos: List<TipoCambioEntity>)
}
