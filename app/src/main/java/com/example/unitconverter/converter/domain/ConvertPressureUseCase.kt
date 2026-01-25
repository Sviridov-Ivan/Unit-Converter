package com.example.unitconverter.converter.domain

import com.example.unitconverter.converter.domain.model.PressureUnit

class ConvertPressureUseCase {

    /**
     * Конвертирует значение из from -> to.
     * Возвращает результат как Double.
     * Чистая функция — не использует Android API.
     */

    operator fun invoke(value: Double, from: PressureUnit, to: PressureUnit): Double {
        if (value.isNaN()) throw IllegalArgumentException("value ia NaN")
        if (from == to) return value
        val valueInPascal = value * from.toPsacal
        return valueInPascal / to.toPsacal
    }
}