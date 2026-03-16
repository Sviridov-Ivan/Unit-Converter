package com.example.unitconverter.nsh.domain.interactors


import com.example.unitconverter.nsh.domain.repository.NSHRepository

class GetSensorsUseCase(
    private val repository: NSHRepository
) {
    suspend operator fun invoke(): List<String> = repository.getSensors()
}