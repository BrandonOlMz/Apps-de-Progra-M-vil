package com.example.miprimersaludo

import androidx.compose.material3.*
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miprimersaludo.ui.theme.MiPrimerSaludoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPrimerSaludoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier){
    val contexto = LocalContext.current
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center){
        Button(
            onClick = {
                Toast.makeText(contexto, "Hola Brandon OlMz", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.padding(16.dp)
        ){
            Text("Saludar")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiPrimerSaludoTheme {
        Greeting("Android")
    }
}