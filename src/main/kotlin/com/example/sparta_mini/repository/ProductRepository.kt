package com.example.sparta_mini.repository

import com.example.sparta_mini.model.Product

interface ProductRepository {
    fun addProduct(product: Product): Product
    fun findById(id: Long): Product?
    fun findAll(): List<Product>
    fun updateProduct(product: Product): Product?
    fun deleteProduct(id: Long)
    fun decreaseStock(productId: Long, quantity: Int): Int
}