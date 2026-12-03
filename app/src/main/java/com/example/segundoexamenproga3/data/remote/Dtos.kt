package com.example.segundoexamenproga3.data.remote

// DTO = la forma exacta del JSON de cada API. Gson ignora los campos que no declaramos.

// GET https://dummyjson.com/products  ->  { "products": [ ... ] }
data class ProductosResponse(
    val products: List<ProductoDto>
)

data class ProductoDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,      // precio en USD
    val thumbnail: String   // url de la imagen pequena
)

// GET https://api.frankfurter.dev/v2/rates?base=USD&quotes=EUR,BOB
// Frankfurter v2 responde con una LISTA: [ { "date", "base", "quote", "rate" }, ... ]
data class TipoCambioDto(
    val date: String,   // fecha de la cotizacion
    val base: String,   // moneda base: "USD"
    val quote: String,  // moneda cotizada: "EUR" o "BOB"
    val rate: Double    // 1 USD = rate de la moneda cotizada
)

// GET https://jsonplaceholder.typicode.com/posts  ->  [ { "userId", "id", "title", "body" }, ... ]
data class PublicacionDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)
