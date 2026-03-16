package com.example.unitconverter.nsh.domain.repository

import com.example.unitconverter.nsh.domain.model.NSHPoint

interface NSHRepository {
    suspend fun getSensors(): List<String>
    suspend fun getPointsForSensor(sensor: String): List<NSHPoint>
}