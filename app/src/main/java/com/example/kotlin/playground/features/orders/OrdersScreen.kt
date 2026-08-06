package com.example.kotlin.playground.features.orders

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kotlin.playground.features.orders.ui.OrderScreenContent

@Composable
fun OrdersScreen(
    viewModel: OrdersViewModel,
    onOrderClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    OrderScreenContent(
        modifier = modifier,
        uiState = uiState,
        onQueryChanged = viewModel::onQueryChanged,
        onOrderClick = onOrderClick
    )
}
