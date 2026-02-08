package com.dev.ecommerceapp.data.repository

import com.dev.ecommerceapp.data.remote.api.ProductApiService
import com.dev.ecommerceapp.data.toDomain
import com.dev.ecommerceapp.domain.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class ProductRepository @Inject constructor(
    private val apiService: ProductApiService
) {


    suspend fun getProducts(limits: Int? = null, sort: String? = null):
            Result<List<Product>> = withContext(Dispatchers.IO) {

                try {
                    val products=apiService.getProducts(limit = limits, sort = sort)

                        .map { it.toDomain() }
                    Result.Success(products)
                }catch (e: Exception){

                    Result.Error(e)

                }



    }


    suspend fun getProductsByCategory(category: String):
    Result<List<Product>> = withContext(Dispatchers.IO) {

        try {
            val products = apiService.getProductsByCategory(category)
                .map { it.toDomain() }
            Result.Success(products)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }


    suspend fun getCategories(): Result<List<String>> = withContext(Dispatchers.IO) {
        try {
            val categories = apiService.getCategories()
            Result.Success(categories)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }


}