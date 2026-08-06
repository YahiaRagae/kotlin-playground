package com.example.kotlin.playground.core.data.model

data class Order (
    val id : String,
    val restaurantName:String,
    val status: OrderStatus,
    val etaInMinutes : Double?,
)

enum class OrderStatus{PLACED, PREPARING,DICKERED_UP,DELIVERED,CANCELLED,REFUNDED}