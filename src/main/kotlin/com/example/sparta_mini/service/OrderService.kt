package com.example.sparta_mini.service

import com.example.sparta_mini.model.OrderResponse
import com.example.sparta_mini.repository.OrderRepository
import com.example.sparta_mini.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class OrderService(
    val orderRepository: OrderRepository,
    val productRepository: ProductRepository
) {
    // 주문 생성 (재고 차감 포함)
    @Transactional
    fun createOrder(productId: Long): OrderResponse {
        val product = productRepository.findById(productId)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")

        // 재고 차감 (원자적)
        val updated = productRepository.decreaseStock(productId, 1)
        if (updated == 0) {
            throw IllegalStateException("재고가 부족합니다")
        }

        val order = orderRepository.createOrder(productId)
        return OrderResponse(
            orderId = order.id,
            productId = product.id,
            productName = product.name,
            productPrice = product.price,
        )
    }

    // 주문 단건 조회
    @Transactional(readOnly = true)
    fun getOrder(id: Long): OrderResponse {
        val order = orderRepository.findById(id)
            ?: throw IllegalArgumentException("주문을 찾을 수 없습니다")
        val product = productRepository.findById(order.productId)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")
        return OrderResponse(
            orderId = order.id,
            productId = product.id,
            productName = product.name,
            productPrice = product.price,
        )
    }

    // 주문 목록 조회 (페이지네이션)
    @Transactional(readOnly = true)
    fun getOrders(page: Int, size: Int): Map<String, Any> {
        if (page < 0) throw IllegalArgumentException("page는 0 이상이어야 합니다")
        if (size <= 0) throw IllegalArgumentException("size는 1 이상이어야 합니다")

        val orders = orderRepository.findAllWithProduct(page, size)
        val total = orderRepository.countAll()
        return mapOf(
            "content" to orders,
            "page" to page,
            "size" to size,
            "totalElements" to total,
            "totalPages" to (total + size - 1) / size
        )
    }
}
