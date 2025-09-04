package com.xyz.androidcleanarchitecture.store.domain.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val image: String,
    val category: String,
    val rating: Rating,
    //val chargingStatus: ChargingStatus
)

data class Rating(
    val rate: Double,
    val count: Int
)

enum class ChargingStatus {
    InProgress, Complete, Failed
}