package com.example.unitconverter.converter.domain.model

enum class PressureUnit(val toPsacal: Double, val displayName: String) {
    PASCAL(1.0, "Паскаль"),
    BAR(100000.0, "Бар"),
    ATM(101325.0, "Атм"),
    MM_HG(133.322, "мм рт.ст."),
    MM_H2O(9.80665, "мм вод.ст."),
    PSI(6894.757, "psi"),
    KG_CM2(98066.5, "кгс/см²"),
    KG_M2(9.80665, "кг/м²"),
    KILOPASCAL(1000.0,"кПа");

    companion object {
        fun fromDisplayName(name: String): PressureUnit? = values().find { it.displayName == name }
    }
}