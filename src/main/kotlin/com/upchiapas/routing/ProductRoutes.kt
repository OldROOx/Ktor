package com.upchiapas.routing

import com.upchiapas.application.services.ProductService
import com.upchiapas.application.dto.CreateProductDTO
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Route.productRoutes(productService: ProductService) {
    route("/products") {
        get {
            val products = productService.getAllProducts()
            call.respond(HttpStatusCode.OK, products)
        }

        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "Missing id parameter")
            )

            val product = productService.getProductById(id)
            if (product != null) {
                call.respond(HttpStatusCode.OK, product)
            } else {
                call.respond(
                    HttpStatusCode.NotFound,
                    mapOf("error" to "Product not found")
                )
            }
        }

        post {
            val dto = call.receive<CreateProductDTO>()
            val product = productService.createProduct(dto)
            call.respond(HttpStatusCode.Created, product)
        }
    }
}