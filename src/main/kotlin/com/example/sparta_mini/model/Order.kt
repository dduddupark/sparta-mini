package com.example.sparta_mini.model

import jakarta.persistence.*

@Entity
@Table(name = "orders")  // order는 SQL 예약어라 주의!
class Order(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var productId: Long,
)