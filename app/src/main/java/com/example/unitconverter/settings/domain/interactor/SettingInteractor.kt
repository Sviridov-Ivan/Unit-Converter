package com.example.unitconverter.settings.domain.interactor

import com.example.unitconverter.settings.domain.repository.SettingsRepository

class SettingsInteractor(private val repository: SettingsRepository) {
    fun isDarkModeEnable(): Boolean {
        return repository.isDarkThemeEnable()
    }

    fun setDarkThemeEnabled(enabled: Boolean) {
        repository.setDarkThemeEnabled(enabled)
    }
}