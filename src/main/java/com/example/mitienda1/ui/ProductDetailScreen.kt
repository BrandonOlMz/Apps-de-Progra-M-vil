package com.example.mitienda1.ui.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mitienda1.data.Comment
import com.example.mitienda1.data.Product
import com.example.mitienda1.data.ProductDetailViewModel
import java.util.UUID

@Composable
fun ProductDetailScreen(
    productId: String,
    vm: ProductDetailViewModel = viewModel()
) {
    val product by vm.product.collectAsState()
    val comments by vm.comments.collectAsState()

    var commentText by remember { mutableStateOf("") }

    // Cargar información
    LaunchedEffect(productId) {
        vm.loadProduct(productId)
        vm.startListeningComments(productId)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // ----------- Producto ---------
        if (product == null) {
            Text("Cargando producto...")
        } else {
            ProductSection(product = product!!)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ----------- Lista de comentarios ----------
        Text("Comentarios", style = MaterialTheme.typography.titleLarge)
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(comments) { c ->
                CommentItem(comment = c)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ----------- Caja de texto para comentar ----------
        OutlinedTextField(
            value = commentText,
            onValueChange = { commentText = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Escribe un comentario") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (commentText.isNotBlank()) {
                    val comment = Comment(
                        id = UUID.randomUUID().toString(),
                        text = commentText,
                        timestamp = System.currentTimeMillis()
                    )
                    vm.addComment(productId, comment)
                    commentText = ""
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Enviar")
        }
    }
}

@Composable
fun ProductSection(product: Product) {
    Column {
        Text(product.name, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(product.description)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Precio: \$${product.price}")
    }
}

@Composable
fun CommentItem(comment: Comment) {
    Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Text(comment.text)
        Text(
            text = "Fecha: ${comment.timestamp}",
            style = MaterialTheme.typography.bodySmall
        )
    }
}