package com.example.name_id_rest01.product

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "https://fakestoreapi.com/"  // API root URL

    // Retrofit client (singleton) used to call the API
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // JSON → Kotlin
            .build()
            .create(ApiService::class.java)
    }
}
