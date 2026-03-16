package com.example.unitconverter.nsh.di

import com.example.unitconverter.nsh.data.NSHRepositoryImpl
import com.example.unitconverter.nsh.domain.interactors.GetNshPointsUseCase
import com.example.unitconverter.nsh.domain.interactors.GetSensorsUseCase
import com.example.unitconverter.nsh.presentation.NshViewModel
import com.google.gson.Gson
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val nshModule = module {

    single { Gson() }

    //single { (androidContext() as Context) }

    single<com.example.unitconverter.nsh.domain.repository.NSHRepository> {
        NSHRepositoryImpl(context = androidContext(), gson = get())
    }

    factory { GetNshPointsUseCase(get()) }

    factory { GetSensorsUseCase(get()) }

    viewModel {
        NshViewModel(
            getSensors = get(),
            getPoints = get()
        )
    }
}