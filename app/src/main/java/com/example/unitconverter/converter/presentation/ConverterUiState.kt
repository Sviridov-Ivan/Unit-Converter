package com.example.unitconverter.converter.presentation

import com.example.unitconverter.converter.domain.model.PressureUnit
import com.example.unitconverter.converter.domain.model.TemperatureUnit

data class ConverterUiState(
    // pressure section
    val pressureInputText: String = "",
    val pressureFromUnit: PressureUnit = PressureUnit.PASCAL,
    val pressureToUnit: PressureUnit = PressureUnit.PASCAL,
    val pressureResultText: String? = null,
    val pressureError: String? = null,
    val isPressureLoading: Boolean = false,

    // temperature section
    val temperatureInputText: String = "",
    val temperatureFromUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val temperatureToUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val temperatureResultText: String? = null,
    val temperatureError: String? = null,
    val isTemperatureLoading: Boolean = false,
)