package com.upchiapas.application.services

import com.upchiapas.domain.models.Product
import com.upchiapas.domain.repositories.ProductRepository
import com.upchiapas.application.dto.CreateProductDTO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class ProductService(private val repository: ProductRepository) {

    suspend fun getAllProducts(): List<Product> {
        return withContext(Dispatchers.IO) {
            repository.findAll()
        }
    }

    suspend fun getProductById(id: String): Product? {
        return withContext(Dispatchers.IO) {
            repository.findById(id)
        }
    }

    suspend fun createProduct(dto: CreateProductDTO): Product {
        return withContext(Dispatchers.Default) {
            val product = Product(
                id = UUID.randomUUID().toString(),
                name = dto.name,
                price = dto.price,
                stock = dto.stock
            )

            withContext(Dispatchers.IO) {
                repository.save(product)
            }
        }
    }
}