package com.example.sparta_mini.model

data class OrderResponse(
    val orderId: Long,
    val productId: Long,
    val productName: String,
    val productPrice: Int,
)