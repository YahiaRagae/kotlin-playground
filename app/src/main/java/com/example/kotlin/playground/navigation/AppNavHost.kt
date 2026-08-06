package com.example.kotlin.playground.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlin.playground.core.data.repository.OrderRepository
import com.example.kotlin.playground.features.orderdetail.OrderDetailScreen
import com.example.kotlin.playground.features.orderdetail.OrderDetailViewModel
import com.example.kotlin.playground.features.orders.OrdersScreen
import com.example.kotlin.playground.features.orders.OrdersViewModel

@Composable
fun AppNavHost(
    repository: OrderRepository,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Route.Orders,
        modifier = modifier
    ) {
        composable<Route.Orders> {
            OrdersScreen(
                viewModel = viewModel(factory = OrdersViewModel.factory(repository)),
                onOrderClick = { orderId -> navController.navigate(Route.OrderDetail(orderId)) }
            )
        }

        composable<Route.OrderDetail> {
            OrderDetailScreen(
                viewModel = viewModel(factory = OrderDetailViewModel.factory(repository)),
                onBackClick = navController::popBackStack
            )
        }
    }
}
