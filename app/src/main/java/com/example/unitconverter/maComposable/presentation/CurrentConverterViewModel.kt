package com.example.unitconverter.maComposable.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CurrentConverterViewModel : ViewModel() {

    private val _state = MutableStateFlow(CurrentConverterState())
    val state: StateFlow<CurrentConverterState> = _state

    fun updatePhysMin(value: String) {
        _state.update { it. copy(physMin = value) }
        recalculate()
    }

    fun updatePhysMax(value: String) {
        _state.update { it. copy(physMax = value) }
        recalculate()
    }

    fun updatePhysValue(value: String) {
        _state.update { it. copy(physValue = value, currentValue = "") }
        calculateCurrent()
    }

    fun updateCurrentValue(value: String) {
        _state.update { it. copy(currentValue = value, physValue = "") }
        calculatePhysical()
    }

    private fun recalculate() {
        if (_state.value.physValue.isNotEmpty()) calculateCurrent()
        if (_state.value.currentValue.isNotEmpty()) calculatePhysical()
    }

    private fun calculateCurrent() {
        val min = _state.value.physMin.toDoubleOrNull()
        val max = _state.value.physMax.toDoubleOrNull()
        val value = _state.value.physValue.toDoubleOrNull()

        if (min == null || max == null || value == null || max == min) return

        val result = 4 + ((value - min) / (max - min)) * 16

        val error = if (value !in min..max /*value < min || value > max*/) {
            "Значение диапазона вне датчика"
        } else null

        _state.update {
            it.copy(
                resultCurrent = "%.2f".format(result),
                resultPhysical = "",
                errorMessage = error
            )
        }
    }

    private fun calculatePhysical() {
        val min = _state.value.physMin.toDoubleOrNull()
        val max = _state.value.physMax.toDoubleOrNull()
        val current = _state.value.currentValue.toDoubleOrNull()

        if (min == null || max == null || current == null || max == min) return

        val result = min + ((current - 4) / 16) * (max - min)

        val error = if (current !in 4.0..20.0 /*current < 4 || current > 20*/) {
            "Ток вне диапазона 4-20 mA"
        } else null

        _state.update {
            it.copy(
                resultPhysical = "%.2f".format(result),
                resultCurrent = "",
                errorMessage = error
            )
        }
    }
}