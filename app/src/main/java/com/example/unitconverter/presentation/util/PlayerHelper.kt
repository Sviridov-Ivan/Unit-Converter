package com.example.unitconverter.presentation.util

import android.content.Context
import android.media.MediaPlayer

object PlayerHelper {
    private var mediaPlayer: MediaPlayer? = null

    fun playUrl(url: String) { // работа с треками из сети
        stop() // если что-то играет — останавливаем

        mediaPlayer = MediaPlayer().apply {
            setDataSource(url)
            prepareAsync()
            setOnPreparedListener { start() }
        }
    }

    fun playRes(context: Context, resId: Int) {
        stop()
        mediaPlayer = MediaPlayer.create(context, resId).apply {
            start()
            setOnCompletionListener {
                it.release()
                mediaPlayer = null
            }
        }
    }

    fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    fun isPlaying(): Boolean {
        return mediaPlayer?.isPlaying == true
    }
}
