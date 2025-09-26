package com.example.unitconverter.presentation.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.unitconverter.R
import com.example.unitconverter.domain.model.PressureUnit
import com.example.unitconverter.domain.model.TemperatureUnit
import com.example.unitconverter.presentation.util.PlayerHelper
import com.example.unitconverter.presentation.util.getDoubleOrError
import com.example.unitconverter.unit.VibrationHelper

class UnitConverter : AppCompatActivity() {
    private lateinit var inputValue: EditText
    private lateinit var spinnerFromUnit: Spinner
    private lateinit var spinnerToUnit: Spinner
    private lateinit var buttonConvert: Button
    private lateinit var textViewResult: TextView

    private lateinit var inputTemperature: EditText
    private lateinit var spinnerFromTemperature: Spinner
    private lateinit var spinnerToTemperature: Spinner
    private lateinit var buttonConvertTemperature: Button
    private lateinit var textViewTemperatureResult: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_unit_converter)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inputValue = findViewById(R.id.inputValue)
        spinnerFromUnit = findViewById(R.id.spinnerFromUnit)
        spinnerToUnit = findViewById(R.id.spinnerToUnit)
        buttonConvert = findViewById(R.id.buttonConvert)
        textViewResult = findViewById(R.id.textViewResult)

        inputTemperature = findViewById(R.id.inputTemperature)
        spinnerFromTemperature = findViewById(R.id.spinnerFromTemperature)
        spinnerToTemperature = findViewById(R.id.spinnerToTemperature)
        buttonConvertTemperature = findViewById(R.id.buttonConvertTemperature)
        textViewTemperatureResult = findViewById(R.id.textViewTemperatureResult)

        buttonConvert.setOnClickListener {
            convertPressure()
            VibrationHelper.strongVibration(this)
            mediaPlayerOnClick()
        }

        buttonConvertTemperature.setOnClickListener {
            convertTemperatureClicked()
            VibrationHelper.strongVibration(this)
            mediaPlayerOnClick()
        }

        val viewArrowBackToMain = findViewById<ImageView>(R.id.arrowBackToMainUnitConverter)
        viewArrowBackToMain.setOnClickListener {
            finish() // закрываю текущую активность

        }
    }

    private fun convertPressure() {

        val input = inputValue.getDoubleOrError("Введите корректное число") ?: return // использую ф-ию из файла EditTextExtention для проверки на ноль и вывод ошибкри Едит текст вместо тоста
        /*val input = inputValue.text.toString().toDoubleOrNull()
        if (input == null) {
            Toast.makeText(this, "Введите корреектное число", Toast.LENGTH_SHORT).show()
            return
        }*/

        val fromUnit = PressureUnit.Companion.fromDisplayName(spinnerFromUnit.selectedItem.toString()) //?: return
        val toUnit = PressureUnit.Companion.fromDisplayName(spinnerToUnit.selectedItem.toString()) //?: return

        if (fromUnit == null || toUnit == null) {
            Toast.makeText(this, "Выберите корректные единицы давления", Toast.LENGTH_SHORT).show()
            return
        }

        val valueInPascal = input * fromUnit.toPsacal
        val converted = valueInPascal / toUnit.toPsacal

        textViewResult.text = "Результат: %.4f ${toUnit.displayName}".format(converted)

    }
        /*val pascal = input * fromUnit.toPsacal
        val heightInMeters = pascal / (medium.density * GRAVITY)
        textViewResult.text = "Результат: %.2f м столба (%s)".format(heightInMeters, medium.displayName)
    }*/

    private fun convertTemperatureClicked() {
        val input = inputTemperature.text.toString().toDoubleOrNull()
        if (input == null) {
            Toast.makeText(this, "Введите корректную температуру", Toast.LENGTH_SHORT).show()
            return
        }

        val fromUnit = TemperatureUnit.Companion.fromDisplayName(spinnerFromTemperature.selectedItem.toString()) ?: return
        val toUnit = TemperatureUnit.Companion.fromDisplayName(spinnerToTemperature.selectedItem.toString()) ?: return

        val result = convertTemperature(input, fromUnit, toUnit)
        textViewTemperatureResult.text = "Результат: %.2f %s".format(result, toUnit.displayName)
    }

    private fun convertTemperature(value: Double, from: TemperatureUnit, to: TemperatureUnit): Double {
        val inCelsius = when (from) {
            TemperatureUnit.CELSIUS -> value
            TemperatureUnit.FAHRENHEIT -> (value - 32) * 5 / 9
            TemperatureUnit.KELVIN -> value - 273.15
        }
        return  when (to) {
            TemperatureUnit.CELSIUS -> inCelsius
            TemperatureUnit.FAHRENHEIT -> inCelsius * 9 / 5 + 32
            TemperatureUnit.KELVIN -> inCelsius + 273.15
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        PlayerHelper.stop()// освобождаем трэк плейера при закрытии экрана
    }

    private fun mediaPlayerOnClick() { // функция для использования плейера
        val url = "https://audio-ssl.itunes.apple.com/itunes-assets/AudioPreview112/v4/ac/c7/d1/acc7d13f-6634-495f-caf6-491eccb505e8/mzaf_4002676889906514534.plus.aac.p.m4a"

        if (PlayerHelper.isPlaying()) { // нажал первый раз — музыка заиграла, нажал второй — остановилась
            PlayerHelper.stop()
        } else {
            PlayerHelper.play(url)
        }
    }

    companion object {
        const val GRAVITY = 9.80665
    }
}