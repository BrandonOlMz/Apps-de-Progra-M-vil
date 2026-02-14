package com.example.imagenesconsonido

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.imagenesconsonido.ui.theme.ImagenesConSonidoTheme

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
fun BotonSonido(imgRes: Int, sonidoRes: Int, nombre : String) {
    val contexto = LocalContext.current
    Column (
        horizontalAlignment =  Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp).clickable{
            mediaPlayer?.stop() //Detiene todo en caso de que se este reproduciendo algun sonido
            mediaPlayer?.release() //Libera los recursos del sistema para evitar fugas de info
            mediaPlayer = MediaPlayer.create(contexto, sonidoRes)
            mediaPlayer?.start()
        }
    )
    {
        Image(painterResource(id=imgRes),
            contentDescription = nombre,
            modifier = Modifier.size(100.dp)
        )
        Text(text = nombre)
    }
}

var mediaPlayer: MediaPlayer? = null

@Composable
fun UIPrincipal(modifier: Modifier = Modifier){
    val multimedios = listOf(
        Triple(R.drawable.anakin, R.raw.anakin_1, "Anakin"),
        Triple(R.drawable.anakin, R.raw.anakin_2, "Anakin"),
        Triple(R.drawable.anakin, R.raw.anakin_3, "Anakin"),
        Triple(R.drawable.anakin, R.raw.anakin_4, "Anakin"),
        Triple(R.drawable.anakin, R.raw.anakin_5, "Anakin"),
        Triple(R.drawable.chewie, R.raw.chewie, "Chewie"),
        Triple(R.drawable.han, R.raw.han, "Han"),
        Triple(R.drawable.lando, R.raw.lando, "Lando"),
        Triple(R.drawable.luke, R.raw.luke, "Luke"),
        Triple(R.drawable.saber, R.raw.saber, "Saber"),
        Triple(R.drawable.vader, R.raw.vader, "Vader"),
        Triple(R.drawable.yoda, R.raw.yoda, "Yoda")
    )
    
    Column(
        modifier = Modifier.fillMaxSize().padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Text(
            text = "Personajes de star wars",
            modifier = Modifier.padding(top = 32.dp, bottom = 16.dp)
        )

        for (i in multimedios.indices step 3){
            Row ( Modifier.fillMaxWidth(),
                Arrangement.SpaceEvenly){
                for (j in 0  until 3){
                    if (i+j < multimedios.size){
                        BotonSonido(imgRes = multimedios[i+j].first,
                            sonidoRes = multimedios[i+j].second,
                            nombre = multimedios[i+j].third)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UIPrincipal()
}
