package com.example.unitconverter.converter.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unitconverter.converter.data.ConverterRepository
import com.example.unitconverter.converter.domain.model.PressureUnit
import com.example.unitconverter.converter.domain.model.TemperatureUnit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update
import java.util.Locale

class ConverterViewModel(
    private val repository: ConverterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConverterUiState())
    val uiState: StateFlow<ConverterUiState> = _uiState.asStateFlow()

    // === pressure handlers ===
    fun onPressureInputChanged(text: String) {
        _uiState.update { it.copy(pressureInputText = text, pressureResultText = null, pressureError = null) }
    }

    fun onPressureFromUnitChanged(unit: PressureUnit) {
        _uiState.update { it.copy(pressureFromUnit = unit) }
    }

    fun onPressureToUnitChanged(unit: PressureUnit) {
        _uiState.update { it.copy(pressureToUnit = unit) }
    }

    fun convertPressure() {
        val input = _uiState.value.pressureInputText.toDoubleOrNull()
        if (input == null) {
            _uiState.update { it.copy(pressureError = "Введите корректное число") }
            return
        }
        val from = _uiState.value.pressureFromUnit
        val to = _uiState.value.pressureToUnit

        viewModelScope.launch {
            _uiState.update { it.copy(isPressureLoading = true, pressureError = null) }
            try {
                val result = repository.convertPressure(input, from, to)
                val formatted = String.format(Locale.getDefault(), "Результат: %.4f %s", result, to.displayName)
                _uiState.update { it.copy(pressureResultText = formatted, isPressureLoading = false) }
            } catch (t: Throwable) {
                _uiState.update { it.copy(pressureError = t.message ?: "Ошибка", isPressureLoading = false) }
            }
        }
    }

    // === temperature handlers ===
    fun onTemperatureInputChanged(text: String) {
        _uiState.update { it.copy(temperatureInputText = text, temperatureResultText = null, temperatureError = null) }
    }

    fun onTemperatureFromUnitChanged(unit: TemperatureUnit) {
        _uiState.update { it.copy(temperatureFromUnit = unit) }
    }

    fun onTemperatureToUnitChanged(unit: TemperatureUnit) {
        _uiState.update { it.copy(temperatureToUnit = unit) }
    }

    fun convertTemperature() {
        val input = _uiState.value.temperatureInputText.toDoubleOrNull()
        if (input == null) {
            _uiState.update { it.copy(temperatureError = "Введите корректную температуру") }
            return
        }
        val from = _uiState.value.temperatureFromUnit
        val to = _uiState.value.temperatureToUnit

        viewModelScope.launch {
            _uiState.update { it.copy(isTemperatureLoading = true, temperatureError = null) }
            try {
                val result = repository.convertTemperature(input, from, to)
                val formatted = String.format(Locale.getDefault(), "Результат: %.2f %s", result, to.displayName)
                _uiState.update { it.copy(temperatureResultText = formatted, isTemperatureLoading = false) }
            } catch (t: Throwable) {
                _uiState.update { it.copy(temperatureError = t.message ?: "Ошибка", isTemperatureLoading = false) }
            }
        }
    }
}
