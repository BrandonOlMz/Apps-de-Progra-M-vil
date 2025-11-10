package com.example.juegodepelota

import kotlin.math.max
import kotlin.math.min
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.juegodepelota.ui.theme.JuegoDePelotaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window,false)
        super.onCreate(savedInstanceState)
        setContent {
            UIPrincipal(this)
        }
    }
}

@Composable
fun UIPrincipal(contexto: Context) {
    val sensorManager = remember {
        contexto.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    val acelerometro = remember {
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    }
    var x by remember { mutableStateOf(0f) }
    var y by remember { mutableStateOf(0f) }
    var z by remember { mutableStateOf(0f) }
    //MOVIMIENTO DE LA PELOTA
    var posX by remember { mutableStateOf(540f) }
    var posY by remember { mutableStateOf(1200f) }

    val listener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                x = event.values[0];
                y = event.values[1];
                z = event.values[2];

                posX -= x * 1
                posY += y * 1
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }
    //REGISTRO Y LIBERACION DEL SENSOR HACIA ANDROID
    DisposableEffect(Unit) {
        sensorManager.registerListener(
            listener, acelerometro,
            SensorManager.SENSOR_DELAY_GAME
        ) //SENSIBILIDAD PARA UN JUEGO
        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val ancho = constraints.maxWidth.toFloat()
            val alto = constraints.maxHeight.toFloat()
            val radio = 40f

            //Fondo
            Image(
                painter = painterResource(id = R.drawable.canchadefucho),
                contentDescription = "Fondo de la app",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            //LIMITACION DEL AREA DE LA PELOTA
            posX = max(radio, min(ancho - radio, posX))
            posY = max(radio, min(alto - radio, posY))

            //TEXTO CON COORDENADAS
            Column(
                Modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(text = "X: %.2f".format(x))
                Text(text = "Y: %.2f".format(y))
                Text(text = "Z: %.2f".format(z))
            }
            //CIRCULO ENCIMA DEL FONDO Y TEXTO
            Canvas(Modifier.fillMaxSize()) {
                drawCircle(
                    color = Color(0xFF0000FF),
                    radius = 48f,
                    center = Offset(posX, posY)
                )
            }
        }
}
