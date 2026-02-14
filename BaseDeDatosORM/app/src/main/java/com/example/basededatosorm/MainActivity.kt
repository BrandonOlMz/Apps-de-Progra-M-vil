package com.example.basededatosorm

import com.example.basededatosorm.Producto.Producto
import com.example.basededatosorm.appdatabase.DatabaseProvider

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UIPrincipal(this)
        }
    }
}

@Composable
fun UIPrincipal(contexto: Context) {

    var scope = rememberCoroutineScope ()
    var texto by remember { mutableStateOf("") }
    val db = remember { DatabaseProvider.getDataBase(contexto) }
    val dao = db.productoDao()

    var productos by remember {mutableStateOf(listOf<Producto>())}

    LaunchedEffect(Unit) {
        val lista = dao.obtenerTodos()
        productos = lista
        texto = lista.firstOrNull()?.nombre ?: "No hay productos"
    }


    Column(){

        Spacer(Modifier.height(32.dp))
        Text("Valor del primer registro")
        Text(text = texto)
        Button(onClick = {
            scope.launch{ //Inicia una corrutina
                val nuevo = Producto(
                    nombre = "Sabritas",
                    precio = 20.0,
                    descripcion = "Sabor a queso y más que eso"
                )
                dao.insertar(nuevo)

                val lista = dao.obtenerTodos()
                productos = lista
                texto = lista.lastOrNull()?.nombre ?: "No hay productos"
            }
        }){
            Text("Agregar un producto")
        }
    }
}
