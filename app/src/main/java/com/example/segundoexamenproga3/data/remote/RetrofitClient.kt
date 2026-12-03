package com.example.segundoexamenproga3.data.remote

// Una sola instancia de cada servicio para toda la app (se crea la primera vez que se usa).
object RetrofitClient {

    // Las URL base terminan en "/" y las rutas de @GET no empiezan con "/".
    private const val URL_DUMMYJSON = "https://dummyjson.com/"
    private const val URL_FRANKFURTER = "https://api.frankfurter.dev/"
    private const val URL_JSONPLACEHOLDER = "https://jsonplaceholder.typicode.com/"

    val productosApi: DummyJsonService by lazy {
        FabricaRetrofit.crear(URL_DUMMYJSON).create(DummyJsonService::class.java)
    }

    val cambioApi: FrankfurterService by lazy {
        FabricaRetrofit.crear(URL_FRANKFURTER).create(FrankfurterService::class.java)
    }

    val publicacionesApi: JsonPlaceholderService by lazy {
        FabricaRetrofit.crear(URL_JSONPLACEHOLDER).create(JsonPlaceholderService::class.java)
    }
}
