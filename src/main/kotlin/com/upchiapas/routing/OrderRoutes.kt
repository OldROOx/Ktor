package com.upchiapas.routing

import com.upchiapas.application.services.OrderService
import com.upchiapas.application.dto.CreateOrderDTO
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Route.orderRoutes(orderService: OrderService) {
    route("/orders") {
        get {
            val orders = orderService.getAllOrders()
            call.respond(HttpStatusCode.OK, orders)
        }

        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "Missing id parameter")
            )

            val order = orderService.getOrderById(id)
            if (order != null) {
                call.respond(HttpStatusCode.OK, order)
            } else {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "Order not found")
                )
            }
        }

        post {
            val dto = call.receive<CreateOrderDTO>()
            val result = orderService.createOrder(dto)

            result.fold(
                onSuccess = { order ->
                    call.respond(HttpStatusCode.Created, order)
                },
                onFailure = { exception ->
                    call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to exception.message)
                    )
                }
            )
        }
    }
}