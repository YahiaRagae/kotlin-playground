package com.example.kotlin.playground.features.orders.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlin.playground.core.data.model.Order

@Composable
fun OrderRow(order: Order, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(
            text = order.restaurantName,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = when (val eta = order.etaInMinutes) {
                null -> order.status.name
                else -> "${order.status.name} · ${eta.toInt()} min"
            },
            style = MaterialTheme.typography.bodySmall
        )
    }
}
