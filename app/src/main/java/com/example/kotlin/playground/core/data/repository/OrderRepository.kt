package com.example.kotlin.playground.core.data.repository

import com.example.kotlin.playground.core.data.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun observeOrders(query: String): Flow<List<Order>>

    fun observeOrder(orderId: String): Flow<Order>
}