package com.example.sparta_mini.controller

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.service.ProductService
import org.springframework.web.bind.annotation.*

@RestController
class ProductController(
    val productService: ProductService   // Repository 대신 Service 주입!
) {
    @PostMapping("/products")
    fun addProduct(@RequestBody product: Product) = productService.addProduct(product)

    @GetMapping("/products/{id}")
    fun getProduct(@PathVariable id: Long) = productService.findById(id)

    @GetMapping("/products")
    fun getAllProducts() = productService.findAll()

    @PutMapping("/products/{id}")
    fun updateProduct(@PathVariable id: Long, @RequestBody product: Product) =
        productService.updateProduct(id, product)

    @DeleteMapping("/products/{id}")
    fun deleteProduct(@PathVariable id: Long) = productService.deleteProduct(id)
}

