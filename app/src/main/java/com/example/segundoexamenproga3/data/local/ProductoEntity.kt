package com.example.segundoexamenproga3.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabla "productos": cada propiedad es una columna y cada objeto es una fila.
@Entity(tableName = "productos")
data class ProductoEntity(
    @PrimaryKey val id: Int,   // el id de DummyJSON ya es unico
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precio: Double,        // precio en USD
    val imagenUrl: String
)
