package com.example.segundoexamenproga3.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabla "publicaciones".
@Entity(tableName = "publicaciones")
data class PublicacionEntity(
    @PrimaryKey val id: Int,   // el id de JSONPlaceholder ya es unico
    val usuarioId: Int,
    val titulo: String,
    val contenido: String
)
