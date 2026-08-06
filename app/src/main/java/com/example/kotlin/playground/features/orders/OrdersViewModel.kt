package com.example.kotlin.playground.features.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.kotlin.playground.core.common.Result
import com.example.kotlin.playground.core.common.asResult
import com.example.kotlin.playground.core.data.model.Order
import com.example.kotlin.playground.core.data.repository.OrderRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class OrdersViewModel(
    private val repository: OrderRepository
) : ViewModel() {

    private val query = MutableStateFlow("")
    private val orders: Flow<Result<List<Order>>> = query
        .debounce { if (it.isEmpty()) 0L else SEARCH_DEBOUNCE_MS }
        .distinctUntilChanged()
        .flatMapLatest { query -> repository.observeOrders(query).asResult() }

    val uiState: StateFlow<OrderUiState> =
        combine(query, orders) { query, orders ->
            OrderUiState(query = query, orders = orders)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = OrderUiState()
        )

    fun onQueryChanged(newQuery: String) {
        query.value = newQuery
    }


    companion object {
        private const val SEARCH_DEBOUNCE_MS = 300L
        private const val STOP_TIMEOUT_MS = 5_000L

        fun factory(repository: OrderRepository): ViewModelProvider.Factory =
            viewModelFactory { initializer { OrdersViewModel(repository) } }
    }
}
