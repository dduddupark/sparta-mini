package com.example.sparta_mini.controller

import com.example.sparta_mini.service.OrderService
import org.springframework.web.bind.annotation.*

// OrderController.kt
@RestController
class OrderController(
    val orderService: OrderService   // Repository 대신 Service 주입!
) {
    @PostMapping("/orders")
    fun createOrder(@RequestParam productId: Long) = orderService.createOrder(productId)

    @GetMapping("/orders/{id}")
    fun getOrder(@PathVariable id: Long) = orderService.getOrder(id)

    @GetMapping("/orders")
    fun getOrders(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ) = orderService.getOrders(page, size)
}

