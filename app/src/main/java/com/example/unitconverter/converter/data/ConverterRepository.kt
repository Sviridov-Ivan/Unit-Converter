package com.example.unitconverter.converter.data

import com.example.unitconverter.converter.domain.model.PressureUnit
import com.example.unitconverter.converter.domain.model.TemperatureUnit

interface ConverterRepository {
    suspend fun convertPressure(value: Double, from: PressureUnit, to: PressureUnit): Double
    suspend fun convertTemperature(value: Double, from: TemperatureUnit, to: TemperatureUnit): Double
}