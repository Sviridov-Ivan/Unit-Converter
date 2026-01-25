package com.example.unitconverter.nsh.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unitconverter.nsh.domain.interactors.GetNshPointsUseCase
import com.example.unitconverter.nsh.domain.interactors.GetSensorsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NshViewModel(
    private val getSensors: GetSensorsUseCase,
    private val getPoints: GetNshPointsUseCase
) : ViewModel() {

    private val _ui = MutableStateFlow(NshUiState(isLoading = true)) // использую MutableStateFlow вместо LiveData
    val ui: StateFlow<NshUiState> = _ui.asStateFlow() // // использую StateFlow вместо LiveData

    init {
        loadSensors()
    }

    private fun loadSensors() {
        viewModelScope.launch {
            _ui.update { it.copy(isLoading = true, error = null) }
            try {
                val sensors = getSensors()
                val selected = sensors.firstOrNull()
                _ui.update { it.copy(sensors = sensors, selectedSensors = selected, isLoading = false) }
                selected?.let { loadPoints(it) }
            } catch (t: Throwable) {
                _ui.update { it.copy(isLoading = false, error = t.message ?: "Ошибка загрузки") }
            }
        }
    }

    fun onSensorSelected(sensor: String) {
        _ui.update { it.copy(selectedSensors = sensor, isLoading = true) }
        loadPoints(sensor)
    }

    private fun loadPoints(sensor: String) {
        viewModelScope.launch {
            try {
                val points = getPoints(sensor)
                _ui.update { it.copy(points = points, isLoading = false) }
            } catch (t: Throwable) {
                _ui.update { it.copy(points = emptyList(), isLoading = false, error = t.message ?: "Ошибка") }
            }
        }
    }

    // helper to provide chart entries if needed in UI (but we keep domain type in state)
    fun getChartEntries(): List<com.github.mikephil.charting.data.Entry> {
        return _ui.value.points.map { Entry -> com.github.mikephil.charting.data.Entry(Entry.temperature.toFloat(), Entry.value.toFloat()) }
    }
}