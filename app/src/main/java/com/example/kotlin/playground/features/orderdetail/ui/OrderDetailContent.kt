package com.example.kotlin.playground.features.orderdetail.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin.playground.R
import com.example.kotlin.playground.core.common.Result
import com.example.kotlin.playground.core.data.model.Order
import com.example.kotlin.playground.core.data.model.OrderStatus
import com.example.kotlin.playground.ui.theme.KotlinplaygroundTheme
import com.example.kotlin.playground.ui.theme.component.ErrorMessage
import com.example.kotlin.playground.ui.theme.component.LoadingIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun OrderDetailContent(
    uiState: Result<Order>,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = "Order") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            is Result.Loading -> LoadingIndicator(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            is Result.Error -> ErrorMessage(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                errorMessage = uiState.throwable.message ?: "Something went wrong"
            )

            is Result.Success -> OrderDetails(
                order = uiState.data,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
private fun OrderDetails(order: Order, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = order.restaurantName,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = order.status.name,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = order.etaInMinutes?.let { "Arriving in ${it.toInt()} min" } ?: "No ETA",
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Order #${order.id}",
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Preview(name = "Loading", showBackground = true)
@Composable
private fun OrderDetailLoadingPreview() {
    KotlinplaygroundTheme {
        OrderDetailContent(uiState = Result.Loading, onBackClick = {})
    }
}

@Preview(name = "Success", showBackground = true)
@Composable
private fun OrderDetailSuccessPreview() {
    KotlinplaygroundTheme {
        OrderDetailContent(
            uiState = Result.Success(
                Order("1", "Koshary Abou Tarek", OrderStatus.PREPARING, 45.0)
            ),
            onBackClick = {}
        )
    }
}

@Preview(name = "Error", showBackground = true)
@Composable
private fun OrderDetailErrorPreview() {
    KotlinplaygroundTheme {
        OrderDetailContent(
            uiState = Result.Error(NoSuchElementException("No order with id 42")),
            onBackClick = {}
        )
    }
}
