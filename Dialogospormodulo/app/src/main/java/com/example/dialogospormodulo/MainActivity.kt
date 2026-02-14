package com.example.dialogospormodulo
//Aquí se integran las funciones de los modulos externos
import com.example.alerta.alerta
import com.example.Confirmación.Confirmacion
import com.example.Progreso.Progreso
import com.example.Personalizado.Personalizado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UIPrincipal()
        }
    }
}

@Composable
fun UIPrincipal() {

    var estadoDialogo by remember {mutableStateOf(0)}

    Column (modifier = Modifier.
                fillMaxSize().
                padding(18.dp)
    ) {
        Spacer(Modifier.height(32.dp))

        Text ("TIPOS DE DIALOGO", modifier = Modifier.align(Alignment.CenterHorizontally))

        Spacer(Modifier.height(32.dp))

        Button(onClick ={estadoDialogo = 1}) {
            Text("Alerta ")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick ={estadoDialogo = 2}) {
            Text(" Confirmación ")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick ={estadoDialogo = 3}) {
            Text(" Personalizado ")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick ={estadoDialogo = 4}) {
            Text(" Progreso ")
        }
    }

    when (estadoDialogo){
        1 -> {
            alerta(onDismiss = {estadoDialogo = 0}) //El 0 hace que mande de regreso a la pantalla principal
        }
        2 -> {
            Confirmacion(onDismiss = {estadoDialogo = 4}) //Si lo modifico puedo cambiar entre dialogos
        }
        3 -> {
            Personalizado(onDismiss = {estadoDialogo = 0})
        }
        4 -> {
            Progreso (onDismiss = {estadoDialogo = 0})
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UIPrincipal()
}