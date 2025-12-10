package com.example.mitienda1.ui.adminviewmodel

import androidx.lifecycle.ViewModel
import com.example.mitienda1.data.Product
import com.example.mitienda1.data.ProductRepository
import java.util.UUID

class AdminViewModel : ViewModel() {

    private val repo = ProductRepository()

    fun addProduct(
        name: String,
        price: String,
        stock: String,
        imageUrl: String,
        onResult: (Boolean) -> Unit
    ) {
        val product = Product(
            id = UUID.randomUUID().toString(),
            name = name,
            price = price.toDoubleOrNull() ?: 0.0,
            imageUrl = imageUrl
        )

        repo.addProduct(product, onResult)
    }
}