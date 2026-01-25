package com.example.unitconverter.settings.domain.repository

interface SettingsRepository {
    fun isDarkThemeEnable(): Boolean
    fun setDarkThemeEnabled(enabled: Boolean)
}