package com.example.segundoexamenproga3.data.remote

import retrofit2.http.GET

interface DummyJsonService {

    /** GET https://dummyjson.com/products */
    @GET("products")
    suspend fun obtenerProductos(): ProductosResponse
}
