package com.example.mitienda1.data

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import java.util.UUID
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.flow.asStateFlow

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()
    private val db = FirebaseFirestore.getInstance()

    // MutableStateFlow interno y exposición como StateFlow
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    init {
        listenProducts() // mantiene sincronizada la lista en tiempo real
    }

    private fun listenProducts() {
        // Listener en tiempo real: se actualiza cuando cambian docs en "products"
        db.collection("products")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    // Puedes loguear el error si quieres
                    // Log.e("ProductVM", "Listener error: ${error.message}")
                    return@addSnapshotListener
                }
                if (snapshot == null) return@addSnapshotListener

                // Convierte los documentos a objetos Product (requiere constructor vacío en Product)
                val list = snapshot.toObjects(Product::class.java)
                _products.value = list
            }
    }

    // Método para cargar una vez (alternativa síncrona con coroutines)
    fun loadProductsOnce() {
        viewModelScope.launch {
            val list = try {
                db.collection("products").get().await().toObjects(Product::class.java)
            } catch (e: Exception) {
                emptyList<Product>()
            }
            _products.value = list
        }
    }

    // Añadir producto (usa el repositorio para mantener separación de responsabilidades)
    fun addProduct(name: String, description: String, price: Double, imageUrl: String, onResult: (Boolean) -> Unit) {
        val id = UUID.randomUUID().toString()
        val product = Product(
            id = id,
            name = name,
            description = description,  // ahora incluimos la descripción
            price = price,
            imageUrl = imageUrl
        )

        repository.addProduct(product) { success ->
            onResult(success)
        }
    }
}