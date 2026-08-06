package com.example.kotlin.playground

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.kotlin.playground.core.data.repository.FakeOrderRepository
import com.example.kotlin.playground.navigation.AppNavHost
import com.example.kotlin.playground.ui.theme.KotlinplaygroundTheme

class MainActivity : ComponentActivity() {

    private val repository = FakeOrderRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinplaygroundTheme {
                AppNavHost(
                    repository = repository,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
