package com.example.sparta_mini

import com.example.sparta_mini.domain.OrderRepositoryImpl
import com.example.sparta_mini.domain.ProductRepositoryImpl
import com.example.sparta_mini.repository.OrderRepository
import com.example.sparta_mini.repository.ProductRepository
import jakarta.persistence.EntityManager
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import javax.sql.DataSource

@Configuration
class SpringConfig(
    val dataSource: DataSource,
    val entityManager: EntityManager
) {
    @Bean
    fun productRepository(): ProductRepository {
        return ProductRepositoryImpl(entityManager)
    }

    @Bean
    fun orderRepository(): OrderRepository {
        return OrderRepositoryImpl(entityManager)
    }
}