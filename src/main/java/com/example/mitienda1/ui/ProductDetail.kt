package com.example.mitienda1.ui.productdetail

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

@Composable
fun ProductDetailScreen(navController: NavController, productId: String) {
    Scaffold { innerPadding ->
        Text(
            text = "Detalle del producto: $productId",
            modifier = Modifier.padding(innerPadding)
        )
    }
}