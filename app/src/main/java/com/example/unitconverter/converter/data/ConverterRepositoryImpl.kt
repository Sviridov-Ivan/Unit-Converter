package com.example.unitconverter.converter.data

import com.example.unitconverter.converter.domain.ConvertPressureUseCase
import com.example.unitconverter.converter.domain.ConvertTemperatureUseCase
import com.example.unitconverter.converter.domain.model.PressureUnit
import com.example.unitconverter.converter.domain.model.TemperatureUnit

class ConverterRepositoryImpl(
    private val pressureUseCase: ConvertPressureUseCase,
    private val temperatureUseCase: ConvertTemperatureUseCase
) : ConverterRepository {

    override suspend fun convertPressure(value: Double, from: PressureUnit, to: PressureUnit): Double {
        return pressureUseCase(value, from, to)
    }

    override suspend fun convertTemperature(value: Double, from: TemperatureUnit, to: TemperatureUnit): Double {
        return temperatureUseCase(value, from, to)
    }
}