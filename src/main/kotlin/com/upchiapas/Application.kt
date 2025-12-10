package com.upchiapas

import com.upchiapas.application.services.OrderService
import com.upchiapas.application.services.ProductService
import com.upchiapas.infrastructure.persistence.OrderRepositoryImpl
import com.upchiapas.infrastructure.persistence.ProductRepositoryImpl
import com.upchiapas.routing.orderRoutes
import com.upchiapas.routing.productRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, port = 8081, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }

    val productRepository = ProductRepositoryImpl()
    val orderRepository = OrderRepositoryImpl()

    val productService = ProductService(productRepository)
    val orderService = OrderService(orderRepository, productRepository)

    routing {
        productRoutes(productService)
        orderRoutes(orderService)
    }
}