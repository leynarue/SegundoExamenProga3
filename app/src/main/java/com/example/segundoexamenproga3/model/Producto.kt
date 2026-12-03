package com.example.segundoexamenproga3.model

// Modelo del dominio: lo que la app entiende (nombres en espanol, sin detalles de la API).
data class Producto(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precio: Double,   // precio en USD
    val imagenUrl: String
)
