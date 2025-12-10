package com.upchiapas.application.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateProductDTO(
    val name: String,
    val price: Double,
    val stock: Int
)