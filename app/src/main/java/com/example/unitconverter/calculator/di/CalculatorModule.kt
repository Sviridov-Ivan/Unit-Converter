package com.example.unitconverter.calculator.di

import com.example.unitconverter.calculator.domain.CalculateElectricParamsUseCase
import com.example.unitconverter.calculator.presentation.CalculatorViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val calculationModule = module {
    factory { CalculateElectricParamsUseCase() }

    viewModel { CalculatorViewModel(get()) }
}