package com.example.kotlin.playground.features.orderdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.toRoute
import com.example.kotlin.playground.core.common.Result
import com.example.kotlin.playground.core.common.asResult
import com.example.kotlin.playground.core.data.model.Order
import com.example.kotlin.playground.core.data.repository.OrderRepository
import com.example.kotlin.playground.navigation.Route
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class OrderDetailViewModel(
    repository: OrderRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val route = savedStateHandle.toRoute<Route.OrderDetail>()

    val uiState: StateFlow<Result<Order>> = repository.observeOrder(route.orderId)
        .asResult()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = Result.Loading
        )

    companion object {
        private const val STOP_TIMEOUT_MS = 5_000L

        fun factory(repository: OrderRepository): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { OrderDetailViewModel(repository, createSavedStateHandle()) }
            }
    }
}
