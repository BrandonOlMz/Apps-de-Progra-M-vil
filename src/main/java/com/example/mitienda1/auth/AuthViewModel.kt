package com.example.mitienda1.auth

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    // 🚀 Correo del administrador fijo
    private val adminEmail = "brandonolmz161001@gmail.com"

    // Verifica si hay usuario conectado
    fun isUserLogged() = auth.currentUser != null

    // 🚀 Verifica si el usuario es administrador
    fun isAdmin(): Boolean {
        return auth.currentUser?.email == adminEmail
    }

    // Login con Google
    fun signInWithGoogle(idToken: String, onResult: (Boolean) -> Unit) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential).addOnCompleteListener {
            onResult(it.isSuccessful)
        }
    }

    // Cerrar sesión
    fun signOut() {
        auth.signOut()
    }
}