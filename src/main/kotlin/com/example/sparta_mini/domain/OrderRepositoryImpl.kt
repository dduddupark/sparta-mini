package com.example.sparta_mini.domain

import com.example.sparta_mini.model.Order
import com.example.sparta_mini.repository.OrderRepository
import jakarta.persistence.EntityManager

class OrderRepositoryImpl(
    val entityManager: EntityManager
) : OrderRepository {

    // 주문 생성
    override fun createOrder(productId: Long): Order {
        val order = Order(productId = productId)
        entityManager.persist(order)
        return order
    }

    // 주문 단건 조회
    override fun findById(id: Long): Order? {
        return entityManager.find(Order::class.java, id)
    }
}
