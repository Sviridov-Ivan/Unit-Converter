package com.example.unitconverter.presentation.activity

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.unitconverter.presentation.adapter.NSHAdapter
import com.example.unitconverter.domain.model.NSHPoint
import com.example.unitconverter.R
import com.example.unitconverter.presentation.util.PlayerHelper
import com.example.unitconverter.unit.VibrationHelper
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

class NSHActivity : AppCompatActivity() {

    private lateinit var sensorSpinner: Spinner
    private lateinit var graph: LineChart
    private lateinit var recyclerView: RecyclerView
    private lateinit var nshAdapter: NSHAdapter

    private val sensors = listOf("Pt100","M100","M50","Pt1000", "Термопара K") // Примерные типы
    private val sensorData = mapOf(
        "Pt100" to listOf(
            NSHPoint(-50.0, 80.31),
            NSHPoint(-40.0, 84.27),
            NSHPoint(-30.0, 88.22),
            NSHPoint(-20.0, 92.16),
            NSHPoint(-10.0, 96.09),
            NSHPoint(0.0, 100.00),
            NSHPoint(10.0, 103.90),
            NSHPoint(20.0, 107.79),
            NSHPoint(30.0, 111.67),
            NSHPoint(40.0, 115.54),
            NSHPoint(50.0, 119.40),
            NSHPoint(60.0, 123.24),
            NSHPoint(70.0, 127.08),
            NSHPoint(80.0, 130.90),
            NSHPoint(90.0, 134.71),
            NSHPoint(100.0, 138.51),
            NSHPoint(110.0, 142.29),
            NSHPoint(120.0, 146.07),
            NSHPoint(130.0, 149.83),
            NSHPoint(140.0, 153.58),
            NSHPoint(150.0, 157.33),
            NSHPoint(160.0, 161.05),
            NSHPoint(170.0, 164.77),
            NSHPoint(180.0, 168.48),
            NSHPoint(190.0, 172.17),
            NSHPoint(200.0, 175.86),
            NSHPoint(210.0, 179.53),
            NSHPoint(220.0, 183.19),
            NSHPoint(230.0, 186.84),
            NSHPoint(240.0, 190.47),
            NSHPoint(250.0, 194.10),
            NSHPoint(260.0, 197.71),
            NSHPoint(270.0, 201.31),
            NSHPoint(280.0, 204.90),
            NSHPoint(290.0, 208.48),
            NSHPoint(300.0, 212.05),
            NSHPoint(310.0, 215.61),
            NSHPoint(320.0, 219.15),
            NSHPoint(330.0, 222.68),
            NSHPoint(340.0, 226.21),
            NSHPoint(350.0, 229.72),
            NSHPoint(360.0, 233.21),
            NSHPoint(370.0, 236.70),
            NSHPoint(380.0, 240.18),
            NSHPoint(390.0, 243.64),
            NSHPoint(400.0, 247.09),
            NSHPoint(410.0, 250.53),
            NSHPoint(420.0, 253.96),
            NSHPoint(430.0, 257.38),
            NSHPoint(440.0, 260.78),
            NSHPoint(450.0, 264.18),
            NSHPoint(460.0, 267.56),
            NSHPoint(470.0, 270.93),
            NSHPoint(480.0, 274.29),
            NSHPoint(490.0, 277.64),
            NSHPoint(500.0, 280.98)
        ),
        "M100" to listOf(
            NSHPoint(-50.0, 78.48),
            NSHPoint(-40.0, 82.81),
            NSHPoint(-30.0, 87.12),
            NSHPoint(-20.0, 91.42),
            NSHPoint(-10.0, 95.72),
            NSHPoint(0.0, 100.00),
            NSHPoint(10.0, 104.28),
            NSHPoint(20.0, 108.56),
            NSHPoint(30.0, 112.84),
            NSHPoint(40.0, 117.12),
            NSHPoint(50.0, 121.40),
            NSHPoint(60.0, 125.68),
            NSHPoint(70.0, 129.96),
            NSHPoint(80.0, 134.24),
            NSHPoint(90.0, 138.52),
            NSHPoint(100.0, 142.80),
            NSHPoint(110.0, 147.07),
            NSHPoint(120.0, 151.35),
            NSHPoint(130.0, 155.63),
            NSHPoint(140.0, 159.91),
            NSHPoint(150.0, 164.19),
            NSHPoint(160.0, 168.47),
            NSHPoint(170.0, 172.74),
            NSHPoint(180.0, 177.02),
            NSHPoint(190.0, 181.30),
            NSHPoint(200.0, 185.58)
        ),
        "M50" to listOf(
            NSHPoint(-50.0, 39.24),
            NSHPoint(-40.0, 41.40),
            NSHPoint(-30.0, 43.56),
            NSHPoint(-20.0, 45.71),
            NSHPoint(-10.0, 47.86),
            NSHPoint(0.0, 50.00),
            NSHPoint(10.0, 52.14),
            NSHPoint(20.0, 54.28),
            NSHPoint(30.0, 56.42),
            NSHPoint(40.0, 58.56),
            NSHPoint(50.0, 60.70),
            NSHPoint(60.0, 62.84),
            NSHPoint(70.0, 64.98),
            NSHPoint(80.0, 67.12),
            NSHPoint(90.0, 69.26),
            NSHPoint(100.0, 71.40),
            NSHPoint(110.0, 73.53),
            NSHPoint(120.0, 75.67),
            NSHPoint(130.0, 77.81),
            NSHPoint(140.0, 79.95),
            NSHPoint(150.0, 82.09),
            NSHPoint(160.0, 84.23),
            NSHPoint(170.0, 86.37),
            NSHPoint(180.0, 88.51),
            NSHPoint(190.0, 90.65),
            NSHPoint(200.0, 92.79)
        ),
        "Pt1000" to listOf(
            NSHPoint(-50.0, 803.1),
            NSHPoint(0.0, 1000.0),
            NSHPoint(50.0, 1194.0),
            NSHPoint(100.0, 1385.0),
            NSHPoint(150.0, 1573.1)
        ),
        "Термопара K" to listOf(
            NSHPoint(0.0, 0.0),
            NSHPoint(100.0, 4.1),
            NSHPoint(200.0, 8.2),
            NSHPoint(300.0, 12.3),
            NSHPoint(400.0, 16.5)
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nsh)
        enableEdgeToEdge() // поддержка EdgeToEdge режима

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.nshLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sensorSpinner = findViewById(R.id.sensorSpinner)
        graph = findViewById(R.id.graph)
        recyclerView = findViewById(R.id.recyclerView)

        nshAdapter = NSHAdapter(emptyList(), "Ω")
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = nshAdapter

        sensorSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            sensors
        )

        sensorSpinner.setSelection(0)
        updateUI(sensors[0])

        setupSpinnerListener()

        val viewArrowBackToMain = findViewById<ImageView>(R.id.arrowBackToMainNsh)
        viewArrowBackToMain.setOnClickListener {
            finish() // закрываю текущую активность
        }

        graph.setOnClickListener {
            VibrationHelper.strongVibration(this)
            mediaPlayerOnClick()
        }
    }

    private fun setupSpinnerListener() {
        sensorSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, position: Int, id: Long
            ) {
                val selected = sensors[position]
                updateUI(selected)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                //empty
            }
        }
    }

    private fun updateUI(sensor: String) {
        val data = sensorData[sensor] ?: emptyList()

        val entries = data.map { Entry(it.temperature.toFloat(), it.value.toFloat()) }

        val isDarkTheme = when (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) { // определение темной темы у приложения
            Configuration.UI_MODE_NIGHT_YES -> true
            else -> false
        }

        val lineColor = if (isDarkTheme) Color.CYAN else Color.BLUE
        val circleColor = if (isDarkTheme) Color.YELLOW else Color.RED
        val textColor = if (isDarkTheme) Color.WHITE else Color.BLACK
        val gridColor = if (isDarkTheme) Color.DKGRAY else Color.LTGRAY
        val backgroundColor = if (isDarkTheme) Color.BLACK else Color.WHITE
        val fillDrawable = ContextCompat.getDrawable(
            this,
            if (isDarkTheme) R.drawable.chart_fill_dark else R.drawable.chart_fill_gradient
        )

        val dataSet = LineDataSet(entries, "НСХ $sensor").apply {
            color = lineColor
            setCircleColor(circleColor)
            valueTextColor = textColor
            circleRadius =4f
            lineWidth = 2f
            setDrawValues(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
            setDrawFilled(true)
            fillAlpha = 100
            this.fillDrawable = fillDrawable
        }

        val lineData = LineData(dataSet)
        graph.data =lineData

        graph.apply {
            setBackgroundColor(backgroundColor)
            legend.textColor = textColor
            description.isEnabled = false
            axisRight.isEnabled = false

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setTextColor(textColor)
                setGridColor(gridColor)
                setDrawGridLines(true)
            }

            axisLeft.apply {
                setTextColor(textColor)
                setGridColor(gridColor)
                setDrawGridLines(true)
            }

            invalidate() // обновить график

        }

        //обновляем таблицу
        nshAdapter.updateData(data)
    }

    private fun mediaPlayerOnClick() { // функция для использования плейера с источником музыки из сети
        val url = "https://audio-ssl.itunes.apple.com/itunes-assets/AudioPreview112/v4/ac/c7/d1/acc7d13f-6634-495f-caf6-491eccb505e8/mzaf_4002676889906514534.plus.aac.p.m4a"

        if (PlayerHelper.isPlaying()) { // нажал первый раз — музыка заиграла, нажал второй — остановилась
            PlayerHelper.stop()
        } else {
            PlayerHelper.playUrl(url)
        }
    }
}