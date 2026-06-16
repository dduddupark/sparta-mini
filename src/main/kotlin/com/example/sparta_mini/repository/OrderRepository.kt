package com.example.sparta_mini.repository

import com.example.sparta_mini.model.Order

interface OrderRepository {
    fun createOrder(productId: Long): Order
    fun findById(id: Long): Order?
}