package com.example.sparta_mini.controller

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.repository.ProductRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*

@RestController
class ProductController(
    val productRepository: ProductRepository,
) {
    // 상품 등록: POST /products
    // Body: { "name": "노트북", "price": 1200000 }
    @Transactional
    @PostMapping("/products")
    fun addProduct(@RequestBody product: Product): Product {
        return productRepository.addProduct(product)
    }

    // 상품 단건 조회: GET /products/1
    @Transactional(readOnly = true)
    @GetMapping("/products/{id}")
    fun getProduct(@PathVariable id: Long): Product {
        return productRepository.findById(id)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")
    }

    // 상품 목록 조회: GET /products
    @Transactional(readOnly = true)
    @GetMapping("/products")
    fun getAllProducts(): List<Product> {
        return productRepository.findAll()
    }

    // 상품 수정: PUT /products/1
    // Body: { "name": "노트북Pro", "price": 1500000 }
    @Transactional
    @PutMapping("/products/{id}")
    fun updateProduct(
        @PathVariable id: Long,
        @RequestBody product: Product
    ): Product {
        product.id = id
        return productRepository.updateProduct(product)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")
    }

    // 상품 삭제: DELETE /products/1
    @Transactional
    @DeleteMapping("/products/{id}")
    fun deleteProduct(@PathVariable id: Long) {
        productRepository.deleteProduct(id)
    }
}
