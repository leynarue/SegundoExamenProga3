package com.example.segundoexamenproga3.data.remote

import retrofit2.http.GET

interface JsonPlaceholderService {

    /** GET https://jsonplaceholder.typicode.com/posts */
    @GET("posts")
    suspend fun obtenerPublicaciones(): List<PublicacionDto>
}
