package com.example.unitconverter.converter.di

import com.example.unitconverter.converter.data.ConverterRepository
import com.example.unitconverter.converter.data.ConverterRepositoryImpl
import com.example.unitconverter.converter.domain.ConvertPressureUseCase
import com.example.unitconverter.converter.domain.ConvertTemperatureUseCase
import com.example.unitconverter.converter.presentation.ConverterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val converterModule = module {

    // UseCases
    factory { ConvertPressureUseCase() }
    factory { ConvertTemperatureUseCase() }

    // Repository
    single<ConverterRepository> {
        ConverterRepositoryImpl(
            pressureUseCase = get(),
            temperatureUseCase = get()
        )
    }

    // ViewModel
    viewModel {
        ConverterViewModel(repository = get())
    }
}