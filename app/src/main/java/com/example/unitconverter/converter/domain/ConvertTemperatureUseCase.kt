package com.example.unitconverter.converter.domain

import com.example.unitconverter.converter.domain.model.TemperatureUnit

class ConvertTemperatureUseCase {
    operator fun invoke(value: Double, from: TemperatureUnit, to: TemperatureUnit): Double {
        if (value.isNaN()) throw IllegalArgumentException("value is NaN")
        val inCelsius = when (from) {
            TemperatureUnit.CELSIUS -> value
            TemperatureUnit.FAHRENHEIT -> (value - 32.0) * 5.0 / 9.0
            TemperatureUnit.KELVIN -> value - 273.15
        }
        return when (to) {
            TemperatureUnit.CELSIUS -> inCelsius
            TemperatureUnit.FAHRENHEIT -> inCelsius * 9.0 / 5.0 + 32.0
            TemperatureUnit.KELVIN -> inCelsius + 273.15
        }
    }
}