package com.dev.ecommerceapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.ecommerceapp.data.repository.ProductRepository
import com.dev.ecommerceapp.data.repository.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {


    private val _uiState = MutableStateFlow<ProductsUiState>(ProductsUiState.Initial)
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()


    init {
        loadProducts()
        loadCategories()
    }
    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = ProductsUiState.Loading

            when (val result = productRepository.getProducts()) {

                is Result.Success -> {
                    val currentState = _uiState.value
                    val categeries = if (currentState is ProductsUiState.Success) {
                        currentState.categories
                    } else {
                        emptyList()
                    }
                    _uiState.value = ProductsUiState.Success(
                        products = result.data,
                        categories = categeries
                    )
                }

                is Result.Error ->
                    _uiState.value =
                        ProductsUiState.Error(result.exception.message ?: "Unknown error occurred")

                is Result.Loading -> {
                    _uiState.value = ProductsUiState.Loading
                }
            }
        }
    }


    fun  loadCategories(){
        viewModelScope.launch {
            when(val result=productRepository.getCategories()){

                is Result.Success ->{
                    val currentState=_uiState.value
                    if (currentState is ProductsUiState.Success){
                        _uiState.value= currentState.copy(
                            categories = result.data
                        )
                    }

                }
                is Result.Error->{

                }
                is Result.Loading ->{

                }
            }
        }
    }


}

