package com.example.unitconverter.domain.model

data class SensorNSH(
    val name: String,
    val unit: String, // мВ или Ом
    val points: List<NSHPoint>
)