package com.example.sparta_mini

import com.example.sparta_mini.model.Product
import com.example.sparta_mini.service.OrderService
import com.example.sparta_mini.service.ProductService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

@SpringBootTest
class OrderConcurrencyTest(
    @Autowired val productService: ProductService,
    @Autowired val orderService: OrderService
) {
    @Test
    fun `재고가 1개면 첫 주문은 성공하고 두 번째 주문은 실패한다`() {
        //given
        val product = Product(name = "컴퓨터", price = 1000, stock = 1)

        //when
        val saved = productService.addProduct(product)

        // 첫 주문 성공
        orderService.createOrder(saved.id)

        // 두 번째 주문 실패
        val exception = assertThrows(
            IllegalStateException::class.java
        ) {
            orderService.createOrder(saved.id)
        }

        // then
        assertEquals(
            "재고가 부족합니다",
            exception.message
        )
    }

    @Test
    fun `동시에 100명이 재고 1개인 상품을 주문해도 딱 1명만 성공해야 한다`() {
        // 1. 테스트 준비: 재고 1개짜리 상품 강제 생성
        val product = Product(name = "초특가 한정판", price = 1000, stock = 1)
        val savedProduct = productService.addProduct(product)
        val productId = savedProduct.id

        // 2. 동시성 테스트를 위한 세팅 (100명이 동시에 요청을 보내도록 스레드 100개 준비)
        val threadCount = 100
        val executorService = Executors.newFixedThreadPool(32) // 일꾼 32명 준비
        val latch = CountDownLatch(threadCount) // 100명이 다 끝날 때까지 기다리기 위한 장치

        // 결과 카운트 변수
        var successCount = AtomicInteger(0)
        var failCount = AtomicInteger(0)

        // 3. 100명이 동시에 Controller의 주문 생성(createOrder) 메서드 호출!
        for (i in 1..threadCount) {
            executorService.submit {
                try {
                    // API 호출과 동일한 효과
                    orderService.createOrder(productId)
                    successCount.incrementAndGet() // 예외가 안터지고 통과하면 성공
                } catch (e: Exception) {
                    // 재고 부족 에러가 터지면 실패로 카운트
                    failCount.incrementAndGet()
                } finally {
                    latch.countDown() // 한 명 끝날때마다 카운트 감소
                }
            }
        }

        // 100개의 요청이 모두 끝날 때까지 대기
        latch.await()

        // 4. 결과 출력 및 검증
        println("=========================================")
        println("✅ 동시 주문 테스트 결과")
        println("성공한 주문 수: ${successCount.get()}")
        println("에러난(실패한) 주문 수: ${failCount.get()}")
        println("=========================================")

        // 단 1명만 성공하고 99명은 예외(Exception)가 터져야 완벽한 원자성!
        assertEquals(1, successCount.get(), "성공한 주문은 딱 1개여야 합니다.")
        assertEquals(99, failCount.get(), "실패한 주문은 99개여야 합니다.")

        // 5. 최종 재고 검증 (0이 되어야 함, 마이너스로 떨어지면 안됨)
        val finalProduct = productService.findById(productId)!!
        assertEquals(0, finalProduct.stock, "최종 재고는 0이어야 합니다.")
    }
}
