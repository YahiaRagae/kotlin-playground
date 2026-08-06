package com.example.kotlin.playground.core.data.repository

import com.example.kotlin.playground.core.data.model.Order
import com.example.kotlin.playground.core.data.model.OrderStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.time.Duration.Companion.milliseconds

class FakeOrderRepository : OrderRepository {

    private val cache = MutableStateFlow<List<Order>?>(null)
    private val loadLock = Mutex()

    private val orders: Flow<List<Order>>
        get() = cache
            .onStart { loadOnce() }
            .filterNotNull()

    private suspend fun loadOnce() {
        if (cache.value != null) return
        loadLock.withLock {
            if (cache.value != null) return
            delay(NETWORK_DELAY)
            cache.value = sampleOrders
        }
    }

    override fun observeOrders(query: String): Flow<List<Order>> = orders.map { orders ->
        orders.filter { query.isBlank() || it.restaurantName.contains(query, ignoreCase = true) }
    }

    override fun observeOrder(orderId: String): Flow<Order> = orders.map { orders ->
        orders.firstOrNull { it.id == orderId }
            ?: throw NoSuchElementException("No order with id $orderId")
    }

    companion object {
        private val NETWORK_DELAY = 500.milliseconds

        val sampleOrders = listOf(
            Order("1", "Koshary Abou Tarek", OrderStatus.PLACED, 45.0),
            Order("2", "Zooba", OrderStatus.PREPARING, 22.0),
            Order("3", "Buffalo Burger", OrderStatus.DICKERED_UP, 8.0),
            Order("4", "Mori Sushi", OrderStatus.DELIVERED, null),
            Order("5", "Gad", OrderStatus.CANCELLED, null),
            Order("6", "Cilantro", OrderStatus.REFUNDED, null),
        )
    }
}
