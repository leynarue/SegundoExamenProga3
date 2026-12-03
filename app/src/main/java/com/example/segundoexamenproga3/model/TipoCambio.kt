package com.example.segundoexamenproga3.model

data class TipoCambio(
    val monedaBase: String,      // siempre "USD"
    val monedaCotizada: String,  // "EUR" o "BOB"
    val tasa: Double,            // 1 USD = tasa monedaCotizada
    val fecha: String
) {
    /** Convierte un monto en USD a la moneda cotizada. */
    fun convertir(montoUsd: Double): Double = montoUsd * tasa
}
