package com.example.kotlin.playground.features.orders

import com.example.kotlin.playground.core.common.Result
import com.example.kotlin.playground.core.data.model.Order

data class OrderUiState(
    val query: String = "",
    val orders: Result<List<Order>> = Result.Loading,
)