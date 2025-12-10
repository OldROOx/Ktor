package com.upchiapas.application.services

import com.upchiapas.domain.models.Order
import com.upchiapas.domain.repositories.OrderRepository
import com.upchiapas.domain.repositories.ProductRepository
import com.upchiapas.application.dto.CreateOrderDTO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import java.util.UUID

class OrderService(
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository
) {

    suspend fun getAllOrders(): List<Order> {
        return withContext(Dispatchers.IO) {
            orderRepository.findAll()
        }
    }

    suspend fun getOrderById(id: String): Order? {
        return withContext(Dispatchers.IO) {
            orderRepository.findById(id)
        }
    }

    suspend fun createOrder(dto: CreateOrderDTO): Result<Order> = coroutineScope {
        withContext(Dispatchers.Default) {
            val product = withContext(Dispatchers.IO) {
                productRepository.findById(dto.productId)
            } ?: return@withContext Result.failure(Exception("Product not found"))

            if (product.stock < dto.quantity) {
                return@withContext Result.failure(Exception("Insufficient stock"))
            }

            val totalPrice = calculateTotalPrice(product.price, dto.quantity)

            val order = Order(
                id = UUID.randomUUID().toString(),
                productId = dto.productId,
                quantity = dto.quantity,
                totalPrice = totalPrice,
                status = "PENDING"
            )

            val savedOrder = withContext(Dispatchers.IO) {
                orderRepository.save(order)
            }

            Result.success(savedOrder)
        }
    }

    private fun calculateTotalPrice(price: Double, quantity: Int): Double {
        return price * quantity
    }
}