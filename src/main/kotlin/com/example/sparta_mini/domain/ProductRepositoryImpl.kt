package com.example.sparta_mini.domain

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.repository.ProductRepository
import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.springframework.stereotype.Repository

@Repository
class ProductRepositoryImpl : ProductRepository {

    @PersistenceContext
    private lateinit var entityManager: EntityManager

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

    // UPDATE 쿼리로 원자적 재고 차감 (stock > 0 인 경우만)
    override fun decreaseStock(productId: Long, quantity: Int): Int {

        if (quantity == 0) {
            throw IllegalStateException("수량을 잘못 입력 하셨습니다.")
        }

        return entityManager.createQuery(
            """
        UPDATE Product p
        SET p.stock = p.stock - :quantity
        WHERE p.id = :productId AND p.stock >= :quantity
        """
        )
            .setParameter("quantity", quantity)
            .setParameter("productId", productId)
            .executeUpdate()
    }
}