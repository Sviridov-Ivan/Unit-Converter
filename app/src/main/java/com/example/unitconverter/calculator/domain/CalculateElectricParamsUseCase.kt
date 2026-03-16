package com.example.unitconverter.calculator.domain

import kotlin.math.sqrt

class CalculateElectricParamsUseCase {

    data class Result(
        val current: Double,
        val breaker: Int,
        val relayMin: Double,
        val relayMax: Double,
        val section: String
    )

    fun execute(powerKw: Double, cosPhi: Double, phaseType: String, isCopper: Boolean): Result {
        val powerWatts = powerKw * 1000

        val current = if (phaseType == "Однофазная") {
            powerWatts / (220.0 * cosPhi)
        } else {
            powerWatts / (sqrt(3.0) * 380.0 * cosPhi)
        }

        val breaker = selectBreaker(current)
        val relayMin = current * 0.95
        val relayMax = current
        val section = selectCableSection(current, isCopper)

        return Result(current, breaker, relayMin, relayMax, section)
    }

    private fun selectBreaker(current: Double): Int {
        val ratings = listOf(6, 10, 16, 20, 25, 32, 40, 50, 63, 80, 100)
        return ratings.firstOrNull { it >= current } ?: ratings.last()
    }

    private fun selectCableSection(current: Double, isCopper: Boolean): String {
        val table = if (isCopper) {
            listOf(10 to 1.5, 16 to 2.5, 25 to 4.0, 32 to 6.0, 40 to 10.0, 63 to 16.0, 80 to 25.0, 100 to 35.0)
        } else {
            listOf(10 to 2.5, 16 to 4.0, 25 to 6.0, 32 to 10.0, 40 to 16.0, 63 to 25.0, 80 to 35.0, 100 to 50.0)
        }
        return table.firstOrNull { current <= it.first }?.second?.toString() ?: ">50"
    }
}