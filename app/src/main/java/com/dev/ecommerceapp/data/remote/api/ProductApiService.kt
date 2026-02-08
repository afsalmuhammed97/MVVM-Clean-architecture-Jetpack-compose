package com.dev.ecommerceapp.data.remote.api

import com.dev.ecommerceapp.data.remote.ProductDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApiService {


    /**
     * Get all products
     * @param limit - number of products to fetch (optional)
     * @param sort - sorting order: 'asc' or 'desc' (optional)
     */
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int? = null,
        @Query("sort") sort: String? = null
    ): List<ProductDto>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): ProductDto


    @GET("products/category/{category}")
    suspend fun getProductsByCategory(
        @Path("category") category: String
    ): List<ProductDto>

    @GET("products/categories")
    suspend fun getCategories(): List<String>
}