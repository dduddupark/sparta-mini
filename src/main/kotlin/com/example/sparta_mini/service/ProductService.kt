package com.example.sparta_mini.service

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProductService(
    val productRepository: ProductRepository
) {
    @Transactional
    fun addProduct(product: Product): Product {
        return productRepository.addProduct(product)
    }

    @Transactional(readOnly = true)
    fun findById(id: Long): Product {
        return productRepository.findById(id)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")
    }

    @Transactional(readOnly = true)
    fun findAll(): List<Product> {
        return productRepository.findAll()
    }

    @Transactional
    fun updateProduct(id: Long, product: Product): Product {
        product.id = id
        return productRepository.updateProduct(product)
            ?: throw IllegalArgumentException("상품을 찾을 수 없습니다")
    }

    @Transactional
    fun deleteProduct(id: Long) {
        productRepository.deleteProduct(id)
    }
}
