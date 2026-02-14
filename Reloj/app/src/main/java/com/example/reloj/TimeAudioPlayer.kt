package com.example.reloj

import android.media.MediaPlayer
import java.util.*

fun getRawId(number: Int): Int {
    val name = "num_${number}"  // 👈 prefijo "num_"
    return MyApp.context.resources.getIdentifier(name, "raw",
        MyApp.context.packageName)
}

fun getTimeAudioSequence(): List<Int> {
    val calendar = Calendar.getInstance()

    val hour = calendar.get(Calendar.HOUR)
    val minute = calendar.get(Calendar.MINUTE)
    val isPM = calendar.get(Calendar.AM_PM) == Calendar.PM

    val list = mutableListOf<Int>()

    list.add(R.raw.son)

    // "La" para la 1, "Las" para todo lo demás
    if (hour == 1) list.add(R.raw.la) else list.add(R.raw.las)

    // Hora
    val hora = if (hour == 0) 12 else hour
    list.add(getRawId(hora))

    // Minutos
    if (minute == 0) {
        list.add(R.raw.en_punto)
    } else {
        list.add(getRawId(minute))
    }

    // AM o PM
    if (isPM) {
        list.add(R.raw.pm)
    }   else list.add(R.raw.am)

    return list
}

fun playAudioSequence(audioList: List<Int>) {
    var index = 0
    var player: MediaPlayer? = null

    fun playNext() {
        if (index >= audioList.size) {
            player?.release()
            return
        }

        player = MediaPlayer.create(MyApp.context, audioList[index])
        player?.setOnCompletionListener {
            player.release()
            index++
            playNext()
        }
        player?.start()
    }
    playNext()
}