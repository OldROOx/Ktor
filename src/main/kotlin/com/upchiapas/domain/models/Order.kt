package com.upchiapas.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Order(
    val id: String,
    val productId: String,
    val quantity: Int,
    val totalPrice: Double,
    val status: String
)