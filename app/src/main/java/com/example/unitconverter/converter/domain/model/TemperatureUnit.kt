package com.example.unitconverter.converter.domain.model

enum class TemperatureUnit(val displayName: String) {
    CELSIUS("Цельсий"),
    FAHRENHEIT("Фаренгейт"),
    KELVIN("Кельвин");

    companion object {
        fun fromDisplayName(name: String): TemperatureUnit? = values().find { it.displayName == name }
    }
}