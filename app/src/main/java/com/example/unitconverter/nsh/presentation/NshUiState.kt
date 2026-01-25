package com.example.unitconverter.nsh.presentation

import com.example.unitconverter.nsh.domain.model.NSHPoint

data class NshUiState(
    val sensors: List<String> = emptyList(),
    val selectedSensors: String? = null,
    val points: List<NSHPoint> = emptyList(),
    val unitLabel: String = "Ω",
    val isLoading: Boolean = false,
    val error: String? = null
)
