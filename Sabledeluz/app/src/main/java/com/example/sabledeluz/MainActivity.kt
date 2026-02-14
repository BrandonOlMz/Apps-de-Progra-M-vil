package com.example.sabledeluz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.SoundPool
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.sqrt
import kotlin.random.Random
import com.example.sabledeluz.ui.theme.SableDeLuzTheme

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
    val context = LocalContext.current

    // 🪄 Sonidos
    val soundPool = remember { SoundPool.Builder().setMaxStreams(4).build() }
    val swooshId = remember { soundPool.load(context, R.raw.swoosh, 1) }
    val impactId = remember { soundPool.load(context, R.raw.impact, 1) }

    // ⚔️ Estados
    var swinging by remember { mutableStateOf(false) }
    var showImpact by remember { mutableStateOf(false) }
    var particles by remember { mutableStateOf(listOf<Particle>()) }

    // 🎯 Acelerómetro
    DisposableEffect(Unit) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        var lastAccel = 0f
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]
                val magnitude = sqrt(x * x + y * y + z * z)

                // Umbral para swing
                if (!swinging && magnitude > 15f) {
                    swinging = true
                    soundPool.play(swooshId, 1f, 1f, 1, 0, 1f)
                }

                // Umbral para impacto (desaceleración)
                if (swinging && magnitude < 5f) {
                    swinging = false
                    showImpact = true
                    soundPool.play(impactId, 1f, 1f, 1, 0, 1f)
                    particles = generateParticles()
                }

                lastAccel = magnitude
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_GAME)

        onDispose {
            sensorManager.unregisterListener(listener)
            soundPool.release()
        }
    }

    // 💥 Duración de las chispas
    LaunchedEffect(showImpact) {
        if (showImpact) {
            delay(400)
            showImpact = false
            particles = emptyList()
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)

            // Jugador
            drawCircle(Color.Gray, 40f, center)

            // Swing visual (arco)
            if (swinging) {
                drawArc(
                    color = Color.Cyan.copy(alpha = 0.7f),
                    startAngle = -45f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(center.x - 150f, center.y - 150f),
                    size = androidx.compose.ui.geometry.Size(300f, 300f),
                    style = Stroke(14f)
                )
            }

            // Partículas de impacto
            if (showImpact) {
                particles.forEach {
                    drawCircle(
                        color = Color.Yellow,
                        radius = it.radius,
                        center = Offset(center.x + it.dx, center.y + it.dy)
                    )
                }
            }
        }

        Text(
            text = if (swinging) "¡Ataque!" else "Prepara el swing",
            modifier = Modifier.align(Alignment.TopCenter).padding(20.dp),
            color = Color.White
        )
    }
}

data class Particle(val dx: Float, val dy: Float, val radius: Float)

fun generateParticles(): List<Particle> {
    return List(30) {
        Particle(
            dx = Random.nextFloat() * 100f - 50f,
            dy = Random.nextFloat() * 100f - 50f,
            radius = Random.nextFloat() * 10f + 5f
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UIPrincipal()
}