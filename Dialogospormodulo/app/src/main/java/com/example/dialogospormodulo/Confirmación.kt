package com.example.Confirmación

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable



@Composable
fun Confirmacion(onDismiss: () -> Unit) {

        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text("¿Seguro que quieres eliminar?") },
            text = { Text("Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = {
                    // Acción de confirmar
                    onDismiss()
                }) {
                    Text("Sí")
                }
            },
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("No")
                }
            }
        )
}