package com.example.unitconverter.calculator.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unitconverter.calculator.domain.CalculateElectricParamsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CalculatorViewModel(
    private val calculateUseCase: CalculateElectricParamsUseCase
) : ViewModel() {

    private val _ui = MutableStateFlow(CalculatorUiState())
    val ui: StateFlow<CalculatorUiState> = _ui.asStateFlow()

    fun onPowerInputChanged(text: String) {
        _ui.update { it.copy(powerInput = text, powerError = null, resultText = null) }
    }

    fun onCosPhiInputChanged(text: String) {
        _ui.update { it.copy(cosPhiInput = text, cosPhiError = null, resultText = null) }
    }

    fun onPhaseChanged(phase: String) {
        _ui.update { it.copy(phaseType = phase) }
    }

    fun onMaterialChanged(isCopper: Boolean) {
        _ui.update { it.copy(materialIsCopper = isCopper) }
    }

    fun calculate() {
        val power = _ui.value.powerInput.toDoubleOrNull()
        val cosPhi = _ui.value.cosPhiInput.toDoubleOrNull()

        if (power == null) {
            _ui.update { it.copy(powerError = "Введите корректную мощность") }
            return
        }
        if (cosPhi == null) {
            _ui.update { it.copy(cosPhiError = "Введите корректное cos φ") }
            return
        }

        viewModelScope.launch {
            val r = calculateUseCase.execute(
                powerKw = power,
                cosPhi = cosPhi,
                phaseType = _ui.value.phaseType,
                isCopper = _ui.value.materialIsCopper
            )

            val text = """
                🔌 Ток нагрузки: %.2f А
                
                ⚡ Автомат: %d А
                
                🔧 Реле: %.1f – %.1f А
                
                🧵 Сечение (%s): %s мм²
                
            """.trimIndent().format(r.current, r.breaker, r.relayMin, r.relayMax,
                if (_ui.value.materialIsCopper) "Медь" else "Алюминий", r.section)

            _ui.update { it.copy(resultText = text) }
        }
    }
}