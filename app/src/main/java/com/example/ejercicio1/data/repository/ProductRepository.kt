package com.example.ejercicio1.data.repository

import com.example.ejercicio1.data.model.Product
import com.example.ejercicio1.data.network.ProductApiService

class ProductRepository(private val api: ProductApiService) {
    suspend fun fetchProducts(): List<Product> = api.getProducts()
    suspend fun fetchProductById(id: Int): Product = api.getProductById(id)
}
