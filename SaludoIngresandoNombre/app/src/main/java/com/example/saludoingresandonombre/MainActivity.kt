package com.example.saludoingresandonombre

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UIPrincipal()
        }
    }
}

@Composable
fun UIPrincipal() {
    val contexto = LocalContext.current
    var texto by remember {mutableStateOf(" ")}

    Column(Modifier.fillMaxSize().padding(16.dp)){
        TextField(value = texto,
            onValueChange ={nuevoTexto -> texto = nuevoTexto},
            Modifier.fillMaxWidth().padding(
                vertical = 16.dp
            ))
        Button(onClick = {
            Toast.makeText(contexto, "hola $texto", Toast.LENGTH_SHORT).show()
        },Modifier.fillMaxWidth()){
            Text("Saludar")
        }
    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UIPrincipal()
}