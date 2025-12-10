package com.example.mitienda1.data

import androidx.lifecycle.ViewModel
import com.example.mitienda1.data.Comment
import com.example.mitienda1.data.Product
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductDetailViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    private val _product = MutableStateFlow<Product?>(null)
    val product = _product.asStateFlow()

    private val _comments = MutableStateFlow<List<Comment>>(emptyList())
    val comments = _comments.asStateFlow()

    private var commentsListener: ListenerRegistration? = null

    fun loadProduct(productId: String) {
        db.collection("products")
            .document(productId)
            .get()
            .addOnSuccessListener { doc ->
                val productData = doc.toObject(Product::class.java)
                _product.value = productData
            }
    }

    fun startListeningComments(productId: String) {
        commentsListener = db.collection("products")
            .document(productId)
            .collection("comments")
            .orderBy("timestamp")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val commentsList = snapshot.toObjects(Comment::class.java)
                    _comments.value = commentsList
                }
            }
    }

    fun addComment(productId: String, comment: Comment) {
        db.collection("products")
            .document(productId)
            .collection("comments")
            .add(comment)
    }

    override fun onCleared() {
        super.onCleared()
        commentsListener?.remove()
    }
}