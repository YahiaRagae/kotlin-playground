package com.example.kotlin.playground.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object Orders : Route

    @Serializable
    data class OrderDetail(val orderId: String) : Route
}
