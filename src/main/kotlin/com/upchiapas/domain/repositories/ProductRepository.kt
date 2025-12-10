package com.upchiapas.domain.repositories

import com.upchiapas.domain.models.Product

interface ProductRepository {
    suspend fun findAll(): List<Product>
    suspend fun findById(id: String): Product?
    suspend fun save(product: Product): Product
}