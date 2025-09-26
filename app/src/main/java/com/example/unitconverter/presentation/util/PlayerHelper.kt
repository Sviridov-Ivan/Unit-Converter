package com.example.unitconverter.presentation.util

import android.media.MediaPlayer

object PlayerHelper {
    private var mediaPlayer: MediaPlayer? = null

    fun play(url: String) {
        stop() // если что-то играет — останавливаем

        mediaPlayer = MediaPlayer().apply {
            setDataSource(url)
            prepareAsync()
            setOnPreparedListener { start() }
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
