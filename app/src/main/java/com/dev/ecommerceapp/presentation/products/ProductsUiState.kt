package com.dev.ecommerceapp.presentation.products

import com.dev.ecommerceapp.domain.model.Product

sealed class ProductsUiState {

    object Initial: ProductsUiState()
    object Loading: ProductsUiState()
    data class Success(
        val products:List<Product>,
        val selectedCategory: String?=null,
        val categories:List<String> = emptyList()

    ): ProductsUiState()
    data class Error(val message: String): ProductsUiState()
}