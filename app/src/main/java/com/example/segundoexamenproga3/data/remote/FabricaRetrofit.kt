package com.example.segundoexamenproga3.data.remote

import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Crea instancias de Retrofit que comparten el mismo cliente HTTP (MANUAL-RETROFIT, paso 7).
object FabricaRetrofit {

    private val clienteHttp: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS) // tiempo maximo para conectarse
            .readTimeout(15, TimeUnit.SECONDS)    // tiempo maximo esperando la respuesta
            .build()
    }

    /** `baseUrl` debe terminar en "/". */
    fun crear(baseUrl: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(clienteHttp)
            .addConverterFactory(GsonConverterFactory.create()) // Gson: JSON <-> objetos Kotlin
            .build()
}
