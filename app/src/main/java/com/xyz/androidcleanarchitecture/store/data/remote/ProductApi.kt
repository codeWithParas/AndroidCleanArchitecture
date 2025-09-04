package com.xyz.androidcleanarchitecture.store.data.remote

import com.xyz.androidcleanarchitecture.store.domain.model.Product
import retrofit2.http.GET

interface ProductApi {

    // https://fakestoreapi.com/products
    @GET("products")
    suspend fun getProducts(): List<Product>
}