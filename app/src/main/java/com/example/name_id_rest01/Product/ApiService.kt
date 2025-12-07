package com.example.name_id_rest01.product

import com.example.name_id_rest01.Product.Product
import retrofit2.http.GET

interface ApiService {

    @GET("products")  // API endpoint to fetch all products
    suspend fun getProducts(): List<Product>  // Returns list of products
}
