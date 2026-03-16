package com.example.unitconverter.settings.di

import android.content.Context
import android.content.SharedPreferences
import com.example.unitconverter.settings.data.SettingsRepositoryImpl
import com.example.unitconverter.settings.domain.interactor.SettingsInteractor
import com.example.unitconverter.settings.domain.repository.SettingsRepository
import com.example.unitconverter.settings.ui.SettingsViewModel
import com.google.firebase.analytics.FirebaseAnalytics
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val settingModule = module {

    // data
    // SharedPreferences для настроек
    single<SharedPreferences>(named("settings_prefs")) {
        androidContext().getSharedPreferences("settings_prefs", Context.MODE_PRIVATE)
    }

    // Repository
    single<SettingsRepository> {
        SettingsRepositoryImpl(get(named("settings_prefs")))
    }

    // domain
    // Interactor
    single { SettingsInteractor(get()) }

    single<FirebaseAnalytics> {
        FirebaseAnalytics.getInstance(androidContext())
    }

    // ui
    viewModel {
        SettingsViewModel(
            sharingInteractor = get(), // интерфейсы
            settingsInteractor = get(),
            analytics = get()
        )
    }
}