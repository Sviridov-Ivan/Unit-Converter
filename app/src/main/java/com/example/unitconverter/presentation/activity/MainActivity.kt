package com.example.unitconverter.presentation.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.unitconverter.presentation.activity.NSHActivity
import com.example.unitconverter.R
import com.example.unitconverter.presentation.activity.SettingsActivity
import com.example.unitconverter.presentation.activity.UnitConverter
import com.example.unitconverter.presentation.util.PlayerHelper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() // поддержка EdgeToEdge режима
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonConverter = findViewById<Button>(R.id.button_converter) // создание переменной для работы с элементом Button_converter из разметки
        val buttonCalculator = findViewById<Button>(R.id.button_calculator) // создание переменной для работы с элементом Button_calculator из разметки
        val buttonNsh = findViewById<Button>(R.id.button_nsh)
        val buttonSettings = findViewById<Button>(R.id.button_settings) // создание переменной для работы с элементом Button_settings из разметки


        //Взаимодействие с кнопкой ПОИСК через реализацию анонимного класса (отображение тоста)
        /*val buttonSearchClickListener: View.OnClickListener = object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(this@MainActivity, "Нажали на кнопку Поиск!", Toast.LENGTH_SHORT).show()
            }
        }
        buttonSearch.setOnClickListener(buttonSearchClickListener)*/

        //Взаимодействие с кнопкой Конвертер через лямбду (отображение тоста)
        buttonConverter.setOnClickListener {
            Toast.makeText(this@MainActivity, "Ты на правильному пути, юный падаван!", Toast.LENGTH_SHORT).show()
        }

        //Взаимодействие с кнопкой МЕДИАТЕКА через реализацию анонимного класса (отображение тоста)

        /*val buttonMediaClickListener: View.OnClickListener = object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(this@MainActivity, "Нажали на кнопку Медиатека!", Toast.LENGTH_SHORT).show()
            }
        }
        buttonMedia.setOnClickListener(buttonMediaClickListener)*/

        //Взаимодействие с кнопкой Немного электрики через лямбду (отображение тоста)
        buttonCalculator.setOnClickListener {
            Toast.makeText(this@MainActivity, "Скажи что-то на КИПовском!", Toast.LENGTH_SHORT).show()
        }

        //Взаимодействие с кнопкой Настройки через реализацию анонимного класса (отображение тоста)

        /*val buttonSettingsClickListener: View.OnClickListener = object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(this@MainActivity, "Нажали на кнопку Настройки!", Toast.LENGTH_SHORT).show()
            }
        }
        buttonSettings.setOnClickListener(buttonSettingsClickListener)*/

        //Взаимодействие с кнопкой НСХ через лямбду (отображение тоста)
        buttonSettings.setOnClickListener {
            Toast.makeText(this@MainActivity, "Pt100 пум-пум-пум!", Toast.LENGTH_SHORT).show()
        }

        //Взаимодействие с кнопкой Настройки через лямбду (отображение тоста)
        buttonSettings.setOnClickListener {
            Toast.makeText(this@MainActivity, "Доступ по скану сечатки глаза!", Toast.LENGTH_SHORT).show()
        }

        //Реализация перехода на экран Конвертер
        buttonConverter.setOnClickListener {
            val converterIntent = Intent(this, UnitConverter::class.java)
            startActivity(converterIntent)
            dingOnClick() // запуск функции проигрывания снизу класса
        }

        //Реализация перехода на экран Немного электрики
        buttonCalculator.setOnClickListener {
            val calcIntent = Intent(this, CalculationActivity::class.java)
            startActivity(calcIntent)
            dingOnClick() // запуск функции проигрывания снизу класса
        }

        //Реализация перехода на экран НСХ
        buttonNsh.setOnClickListener {
            val nshIntent = Intent(this, NSHActivity::class.java)
            startActivity(nshIntent)
            dingOnClick() // запуск функции проигрывания снизу класса
        }

        //Реализация перехода на экран Настройки
        buttonSettings.setOnClickListener {
            val settingsIntent = Intent(this, SettingsActivity::class.java)
            startActivity(settingsIntent)
            dingOnClick() // запуск функции проигрывания снизу класса
        }
    }

    // запуск проигрывателя со звуками из приложения
    private fun dingOnClick() {
        if (PlayerHelper.isPlaying()) {
            PlayerHelper.stop()
        } else {
            PlayerHelper.playRes(this, R.raw.main) // звук из raw
        }
    }
}