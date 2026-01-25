package com.example.unitconverter.nsh.domain.interactors

import com.example.unitconverter.nsh.domain.model.NSHPoint
import com.example.unitconverter.nsh.domain.repository.NSHRepository

class GetNshPointsUseCase(
    private val repository: NSHRepository
) {
    suspend operator fun invoke(sensor: String): List<NSHPoint> = repository.getPointsForSensor(sensor)
}