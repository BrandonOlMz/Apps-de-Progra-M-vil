package com.example.alerta

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun alerta(onDismiss: () -> Unit){
    AlertDialog(
        onDismissRequest = {onDismiss()},
        title = { Text("Titulo del dialogo")},
        text = { Text("Este es un dialogo simple.")},
        confirmButton = {
            TextButton(onClick = {onDismiss()}) {
                Text("Aceptar")
            }
        }
    )
}