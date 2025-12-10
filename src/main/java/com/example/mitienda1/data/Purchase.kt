package com.example.mitienda1.data

import com.google.firebase.Timestamp

data class Purchase(
    val id: String = "",
    val userId: String = "",
    val productId: String = "",
    val quantity: Int = 1,
    val createdAt: Timestamp? = null
)