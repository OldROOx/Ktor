package com.upchiapas.domain.repositories

import com.upchiapas.domain.models.Order

interface OrderRepository {
    suspend fun findAll(): List<Order>
    suspend fun findById(id: String): Order?
    suspend fun save(order: Order): Order
}