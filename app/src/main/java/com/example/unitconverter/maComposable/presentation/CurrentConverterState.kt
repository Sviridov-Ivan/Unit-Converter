package com.example.unitconverter.maComposable.presentation

data class CurrentConverterState(
    val physMin: String = "",
    val physMax: String = "",
    val physValue: String = "",
    val currentValue: String = "",
    val resultCurrent: String = "",
    val resultPhysical: String = "",
    val errorMessage: String? = null
)