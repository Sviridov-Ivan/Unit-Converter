package com.example.unitconverter.util

import com.example.unitconverter.nsh.domain.model.NSHPoint

data class SensorNSH(
    val name: String,
    val unit: String, // мВ или Ом
    val points: List<NSHPoint>
)