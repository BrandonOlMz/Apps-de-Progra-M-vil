package com.example.cifrasydivisoresdeunnmero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
/*import com.example.cifrasydivisoresdeunnumero.ui.theme.CifrasYDivisoresDeUnNumeroTheme
*/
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
    //Declaracion de variables de estado p/cada widget
    var txtNum by remember { mutableStateOf("") }
    var txtCant by remember { mutableStateOf("") }
    var txtImpares by remember { mutableStateOf("") }
    var txtPares by remember { mutableStateOf("") }
    var txtTotal by remember { mutableStateOf("") }
    var txtMayor by remember { mutableStateOf("") }
    var txtMenor by remember { mutableStateOf("") }
    var txtDivisores by remember { mutableStateOf(listOf<Int>()) }


    Column(modifier = Modifier.padding(8.dp)) {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text("Ingrese un numero")
            TextField(value = txtNum, onValueChange = { v -> txtNum = v},
                //label = { Text("Ingresa una palabra") }, //Pedir l palabra dentro del box
                modifier = Modifier.weight(1f).padding(4.dp))
            Button(onClick = {
                var n = txtNum.toInt()
                val temp = n
                var r = 0
                var cant = 0
                var impares = 0
                var pares = 0
                var total = 0
                var mayor = -1
                var menor = 10

                while(n != 0) {
                    r = n%10    //Sirve para sacar el residuo digito por digito
                    n = n / 10  //Divide el número entre 10 para eliminar digito por digito
                    cant++      //Cuenta la cantidad de digitos eliminados hasta llegar a 0
                    if (r%2 == 0) {
                        pares = pares + r //Suma los números clasificados como pares
                    }
                    else {
                        impares += r    //Suma los números clasificados como impares
                    }

                    if (r > mayor) mayor = r
                    if (r < menor) menor = r
                }
                total = pares + impares //Suma el resultado de los pares más los impares

                val divisores: List<Int> = (1..temp).filter { temp % it == 0 }

                txtCant = cant.toString()
                txtPares = pares.toString()
                txtImpares = impares.toString()
                txtTotal = total.toString()
                txtMayor = mayor.toString()
                txtMenor = menor.toString()
                txtDivisores = divisores

            }, modifier = Modifier.weight(1f).padding(4.dp)) {
                Text("Analizar")
            }
            Button(onClick = {
                txtNum = ""
                txtDivisores = emptyList()
                txtTotal = ""
                txtCant = ""
                txtMayor = ""
                txtMenor = ""
                txtImpares = ""
                txtPares =""
            },
                modifier = Modifier.weight(1f)
                    .padding(4.dp)) {
                Text("Limpiar")
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Columna izquierda: resultados numéricos
            Column(
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text("Cantidad de cifras")
                TextField(value = txtCant, onValueChange = { v -> txtCant = v })
                Text("Suma de cifras impares")
                TextField(value = txtImpares, onValueChange = { v -> txtImpares = v })
                Text("Suma de cifras pares")
                TextField(value = txtPares, onValueChange = { v -> txtPares = v })
                Text("Suma total de cifras")
                TextField(value = txtTotal, onValueChange = { v -> txtTotal = v })
                Text("Cifra mayor")
                TextField(value = txtMayor, onValueChange = { v -> txtMayor = v })
                Text("Cifra menor")
                TextField(value = txtMenor, onValueChange = { v -> txtMenor = v })
            }
            // Columna derecha: divisores
            Column(
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Text("Divisores")
                OutlinedTextField(
                    value = txtDivisores.joinToString("\n"),
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp) // Ajusta el alto de la caja
                        .verticalScroll(rememberScrollState())
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UIPrincipal()
}