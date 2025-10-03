package com.example.encriptadorefeyrot13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign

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
    var palabra by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
                    .height(60.dp),
            ) {
                Text(
                    text = "Palabra",
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
                    .height(60.dp),
            ) {
                Text(
                    text = "Brandon Saúl Olvera Meléndez",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = palabra,
            onValueChange = { palabra = it },
            label = { Text("Ingresa una palabra") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = { resultado = toIdiomaF(palabra) },
                modifier = Modifier.weight(1f).padding(4.dp)
            ) {
                Text("Encriptar en Idioma F", textAlign = TextAlign.Center)
            }

            Button(
                onClick = { resultado = toRot13(palabra) },
                modifier = Modifier.weight(1f).padding(4.dp)
            ) {
                Text("Cifrar en ROT13", textAlign = TextAlign.Center)
            }

            Button(onClick = {
                resultado = ""
                palabra = ""

            },
                modifier = Modifier.weight(1f).padding(4.dp)) {
                Text("Limpiar!", textAlign = TextAlign.Center)
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Palabra ENCRIPTADA: \n\n $resultado",
        )
    }
}

// --- Función Idioma F ---
fun toIdiomaF(text: String): String {
    val mapa = mapOf(
        'a' to "afa", 'e' to "efe", 'i' to "ifi",
        'o' to "ofo", 'u' to "ufu",
        'A' to "Afa", 'E' to "Efe", 'I' to "Ifi",
        'O' to "Ofo", 'U' to "Ufu"
    )
    val resultado = StringBuilder()
    for (c in text) {
        resultado.append(mapa[c] ?: c)
    }
    return resultado.toString()
}

// --- Función ROT13 ---
fun toRot13(text: String): String {
    val resultado = StringBuilder()
    for (c in text) {
        when (c) {
            in 'A'..'Z' -> resultado.append(if (c <= 'M') c + 13 else c - 13)
            in 'a'..'z' -> resultado.append(if (c <= 'm') c + 13 else c - 13)
            else -> resultado.append(c)
        }
    }
    return resultado.toString()
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

    UIPrincipal()
}