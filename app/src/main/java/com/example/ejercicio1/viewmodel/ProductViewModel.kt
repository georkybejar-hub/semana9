package com.example.ejercicio1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ejercicio1.data.model.Product
import com.example.ejercicio1.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val products: List<Product>) : UiState()
    data class Error(val message: String) : UiState()
}

class ProductViewModel(private val repo: ProductRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    private val _selected = MutableStateFlow<Product?>(null)
    val selected: StateFlow<Product?> = _selected

    init {
        loadProducts()
    }

    fun loadProducts() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val list = repo.fetchProducts()
                _uiState.value = UiState.Success(list)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }

    fun selectProduct(product: Product) {
        _selected.value = product
    }

    fun loadProductById(id: Int) {
        _selected.value = null
        viewModelScope.launch {
            try {
                val product = repo.fetchProductById(id)
                _selected.value = product
            } catch (e: Exception) {
                // Error handling opcional
            }
        }
    }
}
