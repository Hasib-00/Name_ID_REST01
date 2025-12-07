package com.example.name_id_rest01.product

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.name_id_rest01.Product.Product
import kotlinx.coroutines.launch
import androidx.compose.runtime.State

class ProductViewModel : ViewModel() {

    // UI state: list of products
    private val _products = mutableStateOf<List<Product>>(emptyList())
    val products: State<List<Product>> get() = _products

    // Loading indicator state
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> get() = _isLoading

    // Error message state
    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> get() = _error

    init {
        fetchProducts() // Load products on startup
    }

    // Fetch product list from API
    fun fetchProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val response = ApiClient.api.getProducts()
                _products.value = response
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
