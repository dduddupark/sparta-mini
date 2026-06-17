package com.example.sparta_mini.repository

import com.example.sparta_mini.model.Order
import com.example.sparta_mini.model.OrderResponse

interface OrderRepository {
    fun createOrder(productId: Long): Order
    fun findById(id: Long): Order?
    fun findAllWithProduct(page: Int, size: Int): List<OrderResponse>
    fun countAll(): Long
}