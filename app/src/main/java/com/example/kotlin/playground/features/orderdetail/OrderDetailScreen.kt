package com.example.kotlin.playground.features.orderdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kotlin.playground.features.orderdetail.ui.OrderDetailContent

@Composable
fun OrderDetailScreen(
    viewModel: OrderDetailViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    OrderDetailContent(
        modifier = modifier,
        uiState = uiState,
        onBackClick = onBackClick
    )
}
