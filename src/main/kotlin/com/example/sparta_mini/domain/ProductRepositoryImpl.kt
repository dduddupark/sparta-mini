package com.example.sparta_mini.domain

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.repository.ProductRepository
import jakarta.persistence.EntityManager
class ProductRepositoryImpl(
    val entityManager: EntityManager
) : ProductRepository {
    // 상품 등록
    override fun addProduct(product: Product): Product {
        entityManager.persist(product)   // DB에 INSERT
        return product
    }
    // 단건 조회
    override fun findById(id: Long): Product? {
        return entityManager.find(Product::class.java, id)  // DB에서 SELECT
    }
    // 목록 조회
    override fun findAll(): List<Product> {
        return entityManager.createQuery(
            "SELECT p FROM Product p", Product::class.java
        ).resultList
    }
    // 수정
    override fun updateProduct(product: Product): Product? {
        val existing = entityManager.find(Product::class.java, product.id) ?: return null
        existing.name = product.name
        existing.price = product.price
        // @Transactional이 있으면 변경감지(dirty checking)로 자동 UPDATE됨
        return existing
    }
    // 삭제
    override fun deleteProduct(id: Long) {
        val product = entityManager.find(Product::class.java, id) ?: return
        entityManager.remove(product)
    }
}