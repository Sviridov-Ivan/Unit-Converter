package com.example.unitconverter.presentation.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.unitconverter.R
import com.example.unitconverter.presentation.util.PlayerHelper
import com.example.unitconverter.presentation.util.getDoubleOrError
import kotlin.math.sqrt

class CalculationActivity : AppCompatActivity() {

    private lateinit var inputPower: EditText
    private lateinit var spinnerPhase: Spinner
    private lateinit var spinnerMaterial: Spinner
    private lateinit var inputVoltage: EditText
    private lateinit var buttonCalculate: Button
    private lateinit var resultView: TextView
    private lateinit var inputCosphi: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // поддержка EdgeToEdge режима
        setContentView(R.layout.electric_calculator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.calculatorLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars()) // реализация отступов для системных элементов систем барс
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inputPower = findViewById(R.id.inputPower)
        spinnerPhase = findViewById(R.id.spinnerPhase)
        spinnerMaterial = findViewById(R.id.spinnerMaterial)
        //inputVoltage = findViewById(R.id.inputVoltage)
        buttonCalculate = findViewById(R.id.buttonCalculate)
        resultView = findViewById(R.id.resultView)
        inputCosphi = findViewById(R.id.inputCos)

        buttonCalculate.setOnClickListener {
            calculate()
            dingOnClick() // запуск функции проигрывания снизу класса
        }

        val viewArrowBackToMainCalculator = findViewById<ImageView>(R.id.arrowBackToMainCalculator)
        viewArrowBackToMainCalculator.setOnClickListener {
            finish() // закрываю текущую активность
        }
    }

    private fun calculate() { // для переменных использую ф-ию из файла EditTextExtention
        //val powerKw = getDoubleFromEditText(inputPower, "мощность (кВт)") ?: return // использовал функцию снизу, выше решение из внешней функции
        val powerKw = inputPower.getDoubleOrError("мощность (кВт)") ?: return
        //val voltage = getDoubleFromEditText(inputVoltage, "напряжение (В)") ?: return
        //val voltage = inputVoltage.getDoubleOrError("напряжение (В)") ?: return
        //val cosPhi = getDoubleFromEditText(inputCosphi, "cos φ") ?: return
        val cosPhi = inputCosphi.getDoubleOrError("cos φ") ?: return

        val phaseType = spinnerPhase.selectedItem.toString()
        val material = spinnerMaterial.selectedItem.toString()

        val powerWatts = powerKw * 1000

        val current = if (phaseType == "Однофазная") {
            powerWatts / (220.0 * cosPhi)
        } else {
            powerWatts / (sqrt(3.0) * 380.0 * cosPhi)
        }

        /*val current = if (phaseType == "Однофазная") {
            powerWatts / (voltage * cosPhi)
        } else {
            powerWatts / (sqrt(3.0) * voltage * cosPhi)
        }*/

        val breaker = selectBreaker(current)
        val relayMin = current * 0.95
        val relayMax = current
        val section = selectCableSection(current, material == "Медь")

        val result = """
            🔌 Ток нагрузки: %.2f А
            
             ⚡ Автомат: %d А
             
            🔧 Реле: %.1f – %.1f А
             
            🧵 Сечение (%s): %s мм²
     """.trimIndent().format(current, breaker, relayMin, relayMax, material, section)

        resultView.text = result

        /*val result = "Ток нагрузки: %.2f А\nАвтомат: %d А\nРеле: %.1f - %.1f А\nСечение (%s): %s мм²".format(
            current, breaker, relayMin, relayMax, material, section
        )
        resultView.text = result*/
    }

    private fun selectBreaker(current: Double): Int {
        val ratings = listOf(6, 10, 16, 20, 25, 32, 40, 50, 63, 80, 100)
        return ratings.firstOrNull { it >= current } ?: ratings.last()
    }

    private fun selectCableSection(current: Double, isCopper: Boolean): String {
        val table = if (isCopper) {
            listOf(10 to 1.5, 16 to 2.5, 25 to 4.0, 32 to 6.0, 40 to 10.0, 63 to 16.0, 80 to 25.0, 100 to 35.0)
        } else {
            listOf(10 to 2.5, 16 to 4.0, 25 to 6.0, 32 to 10.0, 40 to 16.0, 63 to 25.0, 80 to 35.0, 100 to 50.0)
        }
        return table.firstOrNull { current <= it.first }?.second?.toString() ?: ">50"
    }

    // запуск проигрывателя со звуками из приложения
    private fun dingOnClick() {
        if (PlayerHelper.isPlaying()) {
            PlayerHelper.stop()
        } else {
            PlayerHelper.playRes(this, R.raw.calculator) // звук из raw
        }
    }

    // Универсальная функция проверки и получения Double из EditText
    /*private fun getDoubleFromEditText(editText: EditText, fieldName: String): Double? {
        val text = editText.text.toString().trim()
        if (text.isEmpty()) {
            editText.error = "Введите $fieldName"
            return null
        }
        val value = text.toDoubleOrNull()
        if (value == null) {
            editText.error = "$fieldName должно быть числом"
            return null
        }
        return value
    }*/
}