package com.example.kotlin.playground.ui.theme.component

import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LoadingIndicator(modifier: Modifier) {
    CircularProgressIndicator(modifier.wrapContentSize(Alignment.Center))
}