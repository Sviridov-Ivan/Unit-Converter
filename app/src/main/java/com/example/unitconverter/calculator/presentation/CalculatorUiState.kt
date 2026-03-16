package com.example.unitconverter.calculator.presentation

data class CalculatorUiState( val powerInput: String = "",
                              val cosPhiInput: String = "",
                              val phaseType: String = "Однофазная",
                              val materialIsCopper: Boolean = true,
                              val resultText: String? = null,
                              val powerError: String? = null,
                              val cosPhiError: String? = null)
