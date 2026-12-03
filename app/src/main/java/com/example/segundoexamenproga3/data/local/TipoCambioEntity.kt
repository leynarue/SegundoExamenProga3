package com.example.segundoexamenproga3.data.local

import androidx.room.Entity

// Tabla "tipos_cambio". Clave primaria compuesta (monedaBase, monedaCotizada):
// hay una sola fila por par de monedas (USD-EUR y USD-BOB) y al actualizar se reemplaza.
@Entity(tableName = "tipos_cambio", primaryKeys = ["monedaBase", "monedaCotizada"])
data class TipoCambioEntity(
    val monedaBase: String,      // siempre "USD"
    val monedaCotizada: String,  // "EUR" o "BOB"
    val tasa: Double,            // 1 USD = tasa monedaCotizada
    val fecha: String            // fecha de la cotizacion
)
