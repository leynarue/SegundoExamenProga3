package com.example.segundoexamenproga3.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PublicacionDao {

    @Query("SELECT * FROM publicaciones ORDER BY id ASC")
    fun observarTodas(): Flow<List<PublicacionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(publicaciones: List<PublicacionEntity>)

    @Query("SELECT COUNT(*) FROM publicaciones")
    suspend fun contar(): Int
}
