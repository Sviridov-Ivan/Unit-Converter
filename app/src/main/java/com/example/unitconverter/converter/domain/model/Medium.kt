package com.example.unitconverter.converter.domain.model

enum class Medium(val density: Double, val displayName:String) {
    WATER(1000.0, "Вода"),
    AIR(1.225, "Воздух"),
    GAS(0.7, "Газ"),
    MAZUT(950.0, "Мазут");

    companion object {
        fun fromDisplayName(name:String): Medium? = values().find { it.displayName == name }
    }
}