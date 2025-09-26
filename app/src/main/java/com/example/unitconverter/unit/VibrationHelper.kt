package com.example.unitconverter.unit

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

object VibrationHelper {

    fun vibrate(
        context: Context,
        durationMs: Long = 300,
        amplitude: Int = VibrationEffect.DEFAULT_AMPLITUDE
    ) {
        val vibrator = getVibrator(context)
        vibrator?.let {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                it.vibrate(VibrationEffect.createOneShot(durationMs, amplitude))
            } else {
                @Suppress("DEPRECATION")
                it.vibrate(durationMs)
            }
        }
    }

    /** Короткая вибрация (быстрое уведомление) */
    fun shortVibration(context: Context) {
        vibrate(context, 150, 128)
    }

    /** Сильная вибрация (например, подтверждение действия) */
    fun strongVibration(context: Context) {
        vibrate(context, 600, 255)
    }

    /** Ошибка или предупреждение (короткая + длинная) */
    fun errorVibration(context: Context) {
        val vibrator = getVibrator(context)
        vibrator?.let {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                it.vibrate(
                    VibrationEffect.createWaveform(
                        longArrayOf(0, 150, 100, 400), // пауза, вибрация, пауза, вибрация
                        -1 // без повтора
                    )
                )
            } else {
                vibrate(context, 500, 255)
            }
        }
    }

    /** 🔁 Повторяющаяся вибрация (по паттерну) */
    fun repeatingVibration(context: Context, pattern: LongArray, repeatIndex: Int = 0) {
        val vibrator = getVibrator(context)
        vibrator?.let {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                it.vibrate(
                    VibrationEffect.createWaveform(pattern, repeatIndex)
                )
            } else {
                @Suppress("DEPRECATION")
                it.vibrate(pattern, repeatIndex)
            }
        }
    }

    /** ⏹ Остановка вибрации */
    fun stopVibration(context: Context) {
        val vibrator = getVibrator(context)
        vibrator?.cancel()
    }

    // --- Вспомогательный метод ---
    private fun getVibrator(context: Context): Vibrator? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val manager = context.getSystemService(VibratorManager::class.java)
            manager?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }
}