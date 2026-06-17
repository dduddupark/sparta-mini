package com.example.sparta_mini.domain

import com.example.sparta_mini.model.Order
import com.example.sparta_mini.model.OrderResponse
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

    // 페이지네이션 + JOIN으로 한 번에 조회
    override fun findAllWithProduct(page: Int, size: Int): List<OrderResponse> {

        // 1. 값 검증
        if (page < 0) {
            throw IllegalArgumentException("페이지(page)는 0 이상이어야 합니다.")
        }
        if (size <= 0) {
            throw IllegalArgumentException("조회 개수(size)는 1 이상이어야 합니다.")
        }

        return entityManager.createQuery(
            """
        SELECT new com.example.sparta_mini.model.OrderResponse(
            o.id, p.id, p.name, p.price
        )
        FROM Order o
        JOIN Product p ON o.productId = p.id
        ORDER BY o.id DESC
        """,
            OrderResponse::class.java
        )
            .setFirstResult(page * size)   // OFFSET
            .setMaxResults(size)           // LIMIT
            .resultList
    }

    override fun countAll(): Long {
        return entityManager.createQuery(
            "SELECT COUNT(o) FROM Order o", Long::class.java
        ).singleResult
    }

}
