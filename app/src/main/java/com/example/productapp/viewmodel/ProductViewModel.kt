package com.example.productapp.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productapp.data.model.Product
import com.example.productapp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    var products = mutableStateListOf<Product>()
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        fetchProducts()
    }

    private fun fetchProducts() {

        viewModelScope.launch {

            try {
                val response = repository.getProducts()

                if (response.isSuccessful) {
                    response.body()?.let {
                        products.clear()
                        products.addAll(it)
                    }
                } else {
                    println("API Error: ${response.code()}")
                }

            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                // Always stop loading
                isLoading = false
            }
        }
    }

    fun addProduct(product: Product) {
        products.add(product)
    }

    fun getProductById(id: Int): Product? {
        return products.find { it.id == id }
    }
}