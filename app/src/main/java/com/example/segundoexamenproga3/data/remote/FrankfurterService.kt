package com.example.segundoexamenproga3.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface FrankfurterService {

    /** GET https://api.frankfurter.dev/v2/rates?base=USD&quotes=EUR,BOB */
    @GET("v2/rates")
    suspend fun obtenerTiposCambio(
        @Query("base") base: String,
        @Query("quotes") quotes: String
    ): List<TipoCambioDto>
}
