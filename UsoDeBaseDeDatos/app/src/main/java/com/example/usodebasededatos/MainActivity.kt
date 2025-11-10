package com.example.usodebasededatos
//Importaciones de otros modulos
import com.example.auxiliarsqlite.AuxiliarSqlite

import android.content.Context
import android.database.Cursor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.usodebasededatos.ui.theme.UsoDeBaseDeDatosTheme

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
    var texto by remember { mutableStateOf("") }

    //OBTENER EL PRIMER REGISTRO

    val aux = AuxiliarSqlite(contexto)
    val bd = aux.readableDatabase
    val query = "SELECT * FROM Producto LIMIT 1"
    val cursor: Cursor = bd.rawQuery(query, null)
    var dato = ""

    while(cursor.moveToNext()){
        dato = cursor.getString(1)
    }
    cursor.close()
    bd.close()

    texto = dato
    //LOGICA DE LA INTERFAZ
    Column (){
        Spacer(Modifier.height(16.dp))
        Text("Nombre del primer producto")
        Text(text = texto)
        Button(onClick = {
            val aux = AuxiliarSqlite(contexto)
            val bd = aux.writableDatabase
            val query = " INSERT INTO Producto (id, nombre, precio) " +
                    " VALUES(null, 'Cheetos', '20')"
            bd.execSQL(query)
            bd.close()

        }) {
            Text("Agregar un producto ")
        }
    }
}

