package com.example.explorandoyaprendiendo

import android.media.MediaPlayer
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight

import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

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

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF4CAF50),
            secondary = Color(0xFF81C784),
            background = Color(0xFF3F51B5), /*Por si lo lee, estaba intentando cambiar el color
            del fondo de mi app pero me sigue saliendo en blanco, heeelppp*/
            surface = Color.White,
            onPrimary = Color.Red,
            onBackground = Color.Black
        )
    ) {
        val navController = rememberNavController() //Controla el scrolleo
        NavHost(navController = navController, startDestination = "menu") {
            composable("menu") { MenuPrincipal(navController) } //Pantalla principal
            composable("animales") { //Pantalla para los animales
                CategoriaScreen(
                    "Animales",
                    listOf(
                        Elemento(R.drawable.animal_perro, R.raw.animal_perro, "Perro"),
                        Elemento(R.drawable.animal_gato, R.raw.animal_gato, "Gato"),
                        Elemento(R.drawable.animal_elefante, R.raw.animal_elefante, "Elefante"),
                        Elemento(R.drawable.animal_leon, R.raw.animal_leon, "León"),
                        Elemento(R.drawable.animal_puma, R.raw.animal_puma, "Puma"),
                        Elemento(R.drawable.animal_aguila, R.raw.animal_aguila, "Águila"),
                        Elemento(R.drawable.animal_ajolote, R.raw.animal_ajolote, "Ajolote")
                    ),
                    navController
                )
            }
            composable("frutas") { //Define la pantalla
                CategoriaScreen(
                    "Frutas",
                    listOf(
                        Elemento(R.drawable.fruta_manzana, R.raw.fruta_manzana, "Manzana"),
                        Elemento(R.drawable.fruta_platano, R.raw.fruta_platano, "Plátano"),
                        Elemento(R.drawable.fruta_pera, R.raw.fruta_pera, "Pera"),
                        Elemento(R.drawable.fruta_pina, R.raw.fruta_pina, "Piña"),
                        Elemento(R.drawable.fruta_fresa, R.raw.fruta_fresa, "Fresa"),
                        Elemento(R.drawable.fruta_aguacate, R.raw.fruta_aguacate, "Aguacate"),
                        Elemento(R.drawable.fruta_arandano, R.raw.fruta_arandano, "Arándano")
                    ),
                    navController
                )
            }
            composable("banderas") {
                CategoriaScreen(
                    "Banderas",
                    listOf(
                        Elemento(R.drawable.bandera_mexico, R.raw.bandera_mexico, "México"),
                        Elemento(R.drawable.bandera_estadosunidos, R.raw.bandera_estadosunidos, "Estados Unidos"),
                        Elemento(R.drawable.bandera_espana, R.raw.bandera_espana, "España"),
                        Elemento(R.drawable.bandera_francia, R.raw.bandera_francia, "Francia"),
                        Elemento(R.drawable.bandera_italia, R.raw.bandera_italia, "Italia"),
                        Elemento(R.drawable.bandera_reinounido, R.raw.bandera_reinounido, "Reino Unido"
                        ),
                        Elemento(R.drawable.bandera_brasil, R.raw.bandera_brasil, "Brasil")
                    ),
                    navController
                )
            }
            composable("paisajes") {
                CategoriaScreen(
                    "Paisajes",
                    listOf(
                        Elemento(R.drawable.paisaje_bosque, R.raw.paisaje_bosque, "Bosque"),
                        Elemento(R.drawable.paisaje_oceano, R.raw.paisaje_oceano, "Oceano"),
                        Elemento(R.drawable.paisaje_taiga, R.raw.paisaje_taiga, "Taiga"),
                        Elemento(R.drawable.paisaje_sabana, R.raw.paisaje_sabana, "Sabana"),
                        Elemento(R.drawable.paisaje_tundra, R.raw.paisaje_tundra, "Tundra"),
                        Elemento(R.drawable.paisaje_desierto, R.raw.paisaje_desierto, "Desierto"),
                        Elemento(R.drawable.paisaje_pradera, R.raw.paisaje_pradera, "Pradera")
                    ),
                    navController
                )
            }
        }
    }
}
data class Elemento(val imagenRes: Int, val sonidoRes: Int, val nombre: String)

@Composable
fun MenuPrincipal(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Imagen para poder agregarle un fonde
        Image(
            painter = painterResource(id = R.drawable.fondo_app),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds // ajusta la imagen para cubrir toda la pantalla
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Explorando y aprendiendo", style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            Button(
                onClick = { navController.navigate("Animales")/* acción del botón */ },
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(horizontal = 10.dp)
            ) {
                // Construimos un texto con estilos diferentes para el emoji y el texto
                val textoConEmoji = buildAnnotatedString {
                    // Emoji con tamaño más grande
                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append("🐶 ")
                    pop()

                    // Texto normal con tamaño menor
                    pushStyle(SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold))
                    append("Animales")
                    pop()

                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append(" \uD83D\uDC31")
                    pop()
                }

                Text(text = textoConEmoji, modifier = Modifier.padding(4.dp))
            }

            Button(
                onClick = { navController.navigate("frutas") },
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(horizontal = 10.dp)
            ) {
                val textoConEmoji = buildAnnotatedString {
                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append("🍎 ")
                    pop()

                    pushStyle(SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold))
                    append("Frutas")
                    pop()

                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append(" \uD83C\uDF4A")
                    pop()
                }

                Text(text = textoConEmoji, modifier = Modifier.padding(4.dp))
            }

            Button(
                onClick = { navController.navigate("banderas") },
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(horizontal = 10.dp)
            ) {
                val textoConEmoji = buildAnnotatedString {
                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append("\uD83C\uDFF3\uFE0F ")
                    pop()

                    pushStyle(SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold))
                    append("Banderas")
                    pop()

                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append(" \uD83C\uDFF4")
                    pop()
                }
                Text(text = textoConEmoji, modifier = Modifier.padding(4.dp))
            }
            Button(
                onClick = { navController.navigate("paisajes") },
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(horizontal = 10.dp)
            ) {
                val textoConEmoji = buildAnnotatedString {
                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append("\uD83C\uDF33 ")
                    pop()

                    pushStyle(SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold))
                    append("Paisajes")
                    pop()

                    pushStyle(SpanStyle(fontSize = 40.sp))
                    append(" \uD83C\uDF0A")
                    pop()
                }
                Text(text = textoConEmoji, modifier = Modifier.padding(4.dp))
            }
        }
    }
}

@Composable
fun CategoriaScreen(nombreCategoria: String, elementos: List<Elemento>, navController : NavController) {
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) } //Evita la superposición de sonidos
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Imagen para poder agregarle un fonde
        Image(
            painter = painterResource(id = R.drawable.fondo_categorias_app),
            contentDescription = null,
            contentScale = ContentScale.FillBounds, // ajusta la imagen para cubrir toda la pantalla
            modifier = Modifier.fillMaxSize()
        )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = null
                navController.popBackStack()
            },
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 16.dp)
        ) {
            Text("Regresar")
        }

        Text(
            text = nombreCategoria,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            items(elementos) { elemento ->
                val imagen: Painter = painterResource(id = elemento.imagenRes)
                Image(
                    painter = imagen,
                    contentDescription = elemento.nombre,
                    modifier = Modifier
                        .size(250.dp)
                        .clickable {
                            // Detener el sonido anterior si está en reproducción
                            mediaPlayer?.stop()
                            mediaPlayer?.release()

                            // Reproducir el nuevo
                            val nuevoPlayer = MediaPlayer.create(context, elemento.sonidoRes)
                            nuevoPlayer.setOnCompletionListener {
                                it.release()
                                mediaPlayer = null
                            }
                            nuevoPlayer.start()
                            mediaPlayer = nuevoPlayer
                        }
                )
                Text(text = elemento.nombre)
            }
        }
        }
    }
}