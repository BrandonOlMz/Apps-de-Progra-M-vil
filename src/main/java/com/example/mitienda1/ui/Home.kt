package com.example.mitienda1.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.mitienda1.data.ProductViewModel
import com.example.mitienda1.nav.NavGraph.Routes

@Composable
fun HomeScreen(navController: NavController, viewModel: ProductViewModel = viewModel()) {

    val products by viewModel.products.collectAsState()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Text(
                text = "Productos disponibles",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(products) { product ->
                    ProductItem(
                        name = product.name,
                        price = product.price,
                        imageUrl = product.imageUrl,
                        onClick = {
                            navController.navigate(
                                Routes.ProductDetail.createRoute(
                                    product.id,
                                    allowComment = true  // <-- IMPORTANTE
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductItem(name: String, price: Double, imageUrl: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = imageUrl),
                contentDescription = "Imagen del producto",
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.width(15.dp))

            Column {
                Text(name, style = MaterialTheme.typography.titleMedium)
                Text("$${price}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}