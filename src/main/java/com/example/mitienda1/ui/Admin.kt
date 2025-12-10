package com.example.mitienda1.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.mitienda1.data.ProductViewModel

@Composable
fun AdminScreen(navController: NavController) {

    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") } // nueva variable
    var price by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    val productViewModel: ProductViewModel = viewModel()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Panel de Administrador",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Nombre
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Descripción
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Precio
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Imagen
            OutlinedTextField(
                value = imageUrl,
                onValueChange = { imageUrl = it },
                label = { Text("Imagen (URL)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Botón para agregar producto
            Button(
                onClick = {

                    if (name.isNotEmpty() && description.isNotEmpty() && price.isNotEmpty()) {
                        productViewModel.addProduct(
                            name = name,
                            description = description, // aquí se agrega la descripción
                            price = price.toDouble(),
                            imageUrl = imageUrl
                        ) { success ->
                            if (success) {
                                // Limpiar campos
                                name = ""
                                description = ""
                                price = ""
                                imageUrl = ""
                                println("Producto agregado correctamente")
                            } else {
                                println("Error al agregar producto")
                            }
                        }
                    }

                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Agregar producto")
            }
        }
    }
}