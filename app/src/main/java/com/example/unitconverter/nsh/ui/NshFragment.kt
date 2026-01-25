package com.example.unitconverter.nsh.ui

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.unitconverter.R
import com.example.unitconverter.databinding.FragmentNshBinding
import com.example.unitconverter.nsh.presentation.NshViewModel
import com.example.unitconverter.nsh.ui.adapter.NSHAdapter
import com.example.unitconverter.unit.VibrationHelper
import com.example.unitconverter.util.PlayerHelper
import com.github.mikephil.charting.components.XAxis
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class NshFragment: Fragment() {

    private var _binding: FragmentNshBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NshViewModel by viewModel()

    private lateinit var nshAdapter: NSHAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNshBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.nshLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nshAdapter = NSHAdapter(emptyList(), "Ω")
        binding.recyclerView.adapter = nshAdapter
        binding.recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        observeState()
        setupListeners()
    }

    private fun setupListeners() {
        binding.sensorSpinner.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                val selected = parent.getItemAtPosition(position) as String
                viewModel.onSensorSelected(selected)
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        })

        binding.graph.setOnClickListener {
            VibrationHelper.strongVibration(requireContext())
            mediaPlayerOnClick()
        }

        //binding.arrowBackToMainNsh.setOnClickListener { finish() }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.ui.collectLatest { state ->
                    // sensors -> spinner adapter
                    if (binding.sensorSpinner.adapter == null || (binding.sensorSpinner.adapter.count != state.sensors.size)) {
                        val adapter = android.widget.ArrayAdapter(
                            requireContext(),
                            android.R.layout.simple_spinner_dropdown_item,
                            state.sensors
                        )
                        binding.sensorSpinner.adapter = adapter
                        state.selectedSensors?.let {
                            val pos = state.sensors.indexOf(it)
                            if (pos >= 0) binding.sensorSpinner.setSelection(pos)
                        }
                    }

                    // update chart
                    val data = state.points
                    val entries = data.map {
                        com.github.mikephil.charting.data.Entry(
                            it.temperature.toFloat(),
                            it.value.toFloat()
                        )
                    }

                    val isDarkTheme =
                        when (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) {
                            Configuration.UI_MODE_NIGHT_YES -> true
                            else -> false
                        }

                    val lineColor = if (isDarkTheme) Color.CYAN else Color.BLUE
                    val circleColor = if (isDarkTheme) Color.YELLOW else Color.RED
                    val textColor = if (isDarkTheme) Color.WHITE else Color.BLACK
                    val gridColor = if (isDarkTheme) Color.DKGRAY else Color.LTGRAY
                    val backgroundColor = if (isDarkTheme) Color.BLACK else Color.WHITE
                    val fillDrawable = ContextCompat.getDrawable(
                        requireContext(),
                        if (isDarkTheme) R.drawable.chart_fill_dark else R.drawable.chart_fill_gradient
                    )

                    val dataSet = com.github.mikephil.charting.data.LineDataSet(
                        entries,
                        "НСХ ${state.selectedSensors ?: ""}"
                    ).apply {
                        color = lineColor
                        setCircleColor(circleColor)
                        valueTextColor = textColor
                        circleRadius = 4f
                        lineWidth = 2f
                        setDrawValues(false)
                        mode = com.github.mikephil.charting.data.LineDataSet.Mode.CUBIC_BEZIER
                        setDrawFilled(true)
                        fillAlpha = 100
                        this.fillDrawable = fillDrawable
                    }

                    val lineData = com.github.mikephil.charting.data.LineData(dataSet)
                    binding.graph.data = lineData

                    binding.graph.apply {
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

                        invalidate()
                    }

                    // update table
                    nshAdapter.updateData(data)
                }
            }
        }
    }

    private fun mediaPlayerOnClick() {
        val url = "https://audio-ssl.itunes.apple.com/itunes-assets/AudioPreview112/v4/ac/c7/d1/acc7d13f-6634-495f-caf6-491eccb505e8/mzaf_4002676889906514534.plus.aac.p.m4a"
        if (PlayerHelper.isPlaying()) PlayerHelper.stop() else PlayerHelper.playUrl(url)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        PlayerHelper.stop()
        _binding = null
    }
}