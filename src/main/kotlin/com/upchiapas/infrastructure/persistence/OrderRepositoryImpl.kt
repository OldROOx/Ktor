package com.upchiapas.infrastructure.persistence

import com.upchiapas.domain.models.Order
import com.upchiapas.domain.repositories.OrderRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.delay

class OrderRepositoryImpl : OrderRepository {
    private val orders = mutableMapOf<String, Order>()
    private val mutex = Mutex()

    override suspend fun findAll(): List<Order> {
        delay(100)
        return mutex.withLock {
            orders.values.toList()
        }
    }

    override suspend fun findById(id: String): Order? {
        delay(50)
        return mutex.withLock {
            orders[id]
        }
    }

    override suspend fun save(order: Order): Order {
        delay(150)
        mutex.withLock {
            orders[order.id] = order
        }
        return order
    }
}