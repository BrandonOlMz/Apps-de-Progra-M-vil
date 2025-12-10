package com.example.mitienda1.data

import com.google.firebase.firestore.FirebaseFirestore

class ProductRepository {

    private val db = FirebaseFirestore.getInstance()
    private val productsRef = db.collection("products")

    fun addProduct(
        product: Product,
        onResult: (Boolean) -> Unit
    ) {
        productsRef.document(product.id)
            .set(product)
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun getCommentsRef(productId: String) =
        db.collection("products").document(productId).collection("comments")

    /** 🔥 Guardar comentario SIN ID manual (Firestore genera uno automático) */
    fun addComment(
        productId: String,
        comment: Comment,
        onResult: (Boolean) -> Unit
    ) {
        getCommentsRef(productId)
            .add(comment)
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    /** 🔥 Escuchar comentarios */
    fun listenComments(productId: String, listener: (List<Comment>) -> Unit) {
        getCommentsRef(productId)
            .orderBy("rating") // puedes cambiarlo por fecha si luego agregas createdAt
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) {
                    listener(emptyList())
                    return@addSnapshotListener
                }
                val list = snapshot.toObjects(Comment::class.java)
                listener(list)
            }
    }

    fun createPurchase(purchase: Purchase, onResult: (Boolean) -> Unit) {
        db.collection("purchases").document(purchase.id)
            .set(purchase)
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun hasUserPurchased(userId: String, productId: String, onResult: (Boolean) -> Unit) {
        db.collection("purchases")
            .whereEqualTo("userId", userId)
            .whereEqualTo("productId", productId)
            .limit(1)
            .get()
            .addOnSuccessListener { snap ->
                onResult(!snap.isEmpty)
            }
            .addOnFailureListener {
                onResult(false)
            }
    }

    fun decrementStock(productId: String, qty: Int = 1, onResult: (Boolean) -> Unit) {
        val prodRef = db.collection("products").document(productId)
        db.runTransaction { transaction ->
            val snapshot = transaction.get(prodRef)
            val current = snapshot.getLong("stock")?.toInt() ?: 0
            if (current >= qty) {
                transaction.update(prodRef, "stock", current - qty)
                true
            } else {
                false
            }
        }.addOnSuccessListener {
            onResult(it)
        }.addOnFailureListener {
            onResult(false)
        }
    }
}