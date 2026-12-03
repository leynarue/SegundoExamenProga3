package com.example.segundoexamenproga3.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    // Flow: Room vuelve a emitir la lista cada vez que la tabla cambia.
    @Query("SELECT * FROM productos ORDER BY id ASC")
    fun observarTodos(): Flow<List<ProductoEntity>>

    // REPLACE: si ya existe un producto con ese id, se reemplaza por el nuevo.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(productos: List<ProductoEntity>)

    @Query("SELECT COUNT(*) FROM productos")
    suspend fun contar(): Int
}
