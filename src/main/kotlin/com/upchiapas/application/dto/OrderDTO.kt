package com.upchiapas.application.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateOrderDTO(
    val productId: String,
    val quantity: Int
)