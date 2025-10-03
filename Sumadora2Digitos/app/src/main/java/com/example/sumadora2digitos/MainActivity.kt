package com.example.sumadora2digitos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import com.example.sumadora2digitos.ui.theme.Sumadora2DigitosTheme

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
    var s0p1 by remember {mutableStateOf("")}
    var s0p2 by remember {mutableStateOf("")}
    var sRes by remember {mutableStateOf("")}

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)){
        Row(
            Modifier
                .fillMaxWidth()
                .padding(8.dp)) {
            TextField(value = s0p1,
                onValueChange = {valor -> s0p1 = valor},
                Modifier.weight(2f))

            Text("+",
                modifier = Modifier.weight(2f),
                textAlign = TextAlign.Center)

            TextField(value = s0p2,
                onValueChange = {valor -> s0p2 = valor},
                Modifier.weight(2f))

            Text("=",
                modifier = Modifier.weight(2f),
                textAlign = TextAlign.Center)

            TextField(value = sRes,
                onValueChange = {valor -> sRes = valor},
                Modifier.weight(2f))
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            var op1:Int = 0
            var op2:Int = 0
            var res:Int = 0

            op1 = s0p1.toInt()
            op2 = s0p2.toInt()
            res = op1 + op2

            sRes = res.toString()

        }, Modifier.fillMaxWidth()){
            Text("Sumar!")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            s0p1 = ""
            s0p2 = ""
            sRes = ""
        }, Modifier.fillMaxWidth()) {
            Text("Limpiar!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UIPrincipal()
}