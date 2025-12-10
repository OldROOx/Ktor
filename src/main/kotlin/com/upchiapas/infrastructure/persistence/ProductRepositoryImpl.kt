package com.upchiapas.infrastructure.persistence

import com.upchiapas.domain.models.Product
import com.upchiapas.domain.repositories.ProductRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.delay

class ProductRepositoryImpl : ProductRepository {
    private val products = mutableMapOf<String, Product>()
    private val mutex = Mutex()

    override suspend fun findAll(): List<Product> {
        delay(100)
        return mutex.withLock {
            products.values.toList()
        }
    }

    override suspend fun findById(id: String): Product? {
        delay(50)
        return mutex.withLock {
            products[id]
        }
    }

    override suspend fun save(product: Product): Product {
        delay(150)
        mutex.withLock {
            products[product.id] = product
        }
        return product
    }
}