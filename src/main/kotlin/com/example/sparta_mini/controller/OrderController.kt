package com.example.sparta_mini.controller

import com.example.sparta_mini.model.OrderResponse
import com.example.sparta_mini.repository.OrderRepository
import com.example.sparta_mini.repository.ProductRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*

@RestController
class OrderController(
    val orderRepository: OrderRepository,
    val productRepository: ProductRepository,
) {
    // 주문 생성: POST /orders?productId=1
    @Transactional
    @PostMapping("/orders")
    fun createOrder(@RequestParam productId: Long): OrderResponse {
        val product = productRepository.findById(productId)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")

        val order = orderRepository.createOrder(productId)

        return OrderResponse(
            orderId = order.id,
            productId = product.id,
            productName = product.name,
            productPrice = product.price,
        )
    }

    // 주문 단건 조회: GET /orders/1
    @Transactional(readOnly = true)
    @GetMapping("/orders/{id}")
    fun getOrder(@PathVariable id: Long): OrderResponse {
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

    // 주문 목록 조회: GET /orders?page=0&size=10
    @Transactional(readOnly = true)
    @GetMapping("/orders")
    fun getOrders(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Map<String, Any> {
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
