package com.example.kotlin.playground.features.orders.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin.playground.core.common.Result
import com.example.kotlin.playground.core.data.model.Order
import com.example.kotlin.playground.core.data.model.OrderStatus
import com.example.kotlin.playground.features.orders.OrderUiState
import com.example.kotlin.playground.ui.theme.KotlinplaygroundTheme
import com.example.kotlin.playground.ui.theme.component.ErrorMessage
import com.example.kotlin.playground.ui.theme.component.LoadingIndicator
import java.io.IOException


@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun OrderScreenContent(
    uiState: OrderUiState,
    onQueryChanged: (String) -> Unit,
    onOrderClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(text = "Orders") }) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TextField(
                value = uiState.query,
                onValueChange = onQueryChanged,
                modifier = Modifier.fillMaxWidth()
            )

            when (uiState.orders) {
                is Result.Loading -> LoadingIndicator(Modifier.fillMaxSize())
                is Result.Error -> ErrorMessage(
                    modifier = Modifier.fillMaxSize(),
                    errorMessage = uiState.orders.throwable.message ?: "Something went wrong"
                )

                is Result.Success -> Orders(
                    modifier = Modifier.fillMaxSize(),
                    orders = uiState.orders.data,
                    onOrderClick = onOrderClick
                )
            }
        }
    }
}

@Composable
fun Orders(modifier: Modifier, orders: List<Order>, onOrderClick: (String) -> Unit) {
    if (orders.isEmpty()) {
        Text(
            text = "No orders yet",
            modifier = modifier
                .wrapContentSize(Alignment.Center)
                .padding(16.dp),
            textAlign = TextAlign.Center
        )
        return
    }

    LazyColumn(modifier = modifier) {
        items(orders, key = { it.id }) { order ->
            OrderRow(order = order, onClick = { onOrderClick(order.id) })
            HorizontalDivider()
        }
    }
}


private val sampleOrders = listOf(
    Order("1", "Pizza Palace", OrderStatus.PLACED, 45.0),
    Order("2", "Sushi Bar", OrderStatus.PREPARING, 22.0),
    Order("3", "Burger Barn", OrderStatus.DICKERED_UP, 8.0),
    Order("4", "Noodle House", OrderStatus.DELIVERED, null),
    Order("5", "Taco Truck", OrderStatus.CANCELLED, null),
    Order("6", "Curry Corner", OrderStatus.REFUNDED, null),
)

@Composable
private fun OrdersScreenPreview(uiState: OrderUiState) {
    KotlinplaygroundTheme {
        OrderScreenContent(
            uiState = uiState,
            onQueryChanged = {},
            onOrderClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Preview(name = "Loading", showBackground = true)
@Composable
private fun OrdersScreenLoadingPreview() {
    OrdersScreenPreview(OrderUiState())
}

@Preview(name = "Success", showBackground = true)
@Composable
private fun OrdersScreenSuccessPreview() {
    OrdersScreenPreview(
        OrderUiState(orders = Result.Success(sampleOrders))
    )
}

@Preview(name = "Success - empty", showBackground = true)
@Composable
private fun OrdersScreenEmptyPreview() {
    OrdersScreenPreview(
        OrderUiState(
            query = "sushi",
            orders = Result.Success(emptyList())
        )
    )
}

@Preview(name = "Error", showBackground = true)
@Composable
private fun OrdersScreenErrorPreview() {
    OrdersScreenPreview(
        OrderUiState(orders = Result.Error(IOException("No internet connection")))
    )
}
