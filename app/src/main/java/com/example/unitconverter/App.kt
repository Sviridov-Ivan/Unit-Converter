package com.example.unitconverter

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.example.unitconverter.calculator.di.calculationModule
import com.example.unitconverter.converter.di.converterModule
import com.example.unitconverter.nsh.di.nshModule
import com.example.unitconverter.settings.di.settingModule
import com.example.unitconverter.settings.domain.interactor.SettingsInteractor
import com.example.unitconverter.sharing.di.sharingModule
import org.koin.android.ext.android.getKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() { // класс, созданный для смены темы через Switch и запоминания этого действия в SharedPreferences. Вызывается в SettingsActivity

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                converterModule, calculationModule, nshModule, sharingModule, settingModule
            )
        }

        // Применяем сохранённую тему при старте
        val settingsInteractor: SettingsInteractor = getKoin().get()
        switchTheme(settingsInteractor.isDarkModeEnable())
    }

    companion object {
        fun switchTheme(darkThemeEnabled: Boolean) {
            AppCompatDelegate.setDefaultNightMode(
                if (darkThemeEnabled) {
                    AppCompatDelegate.MODE_NIGHT_YES
                } else {
                    AppCompatDelegate.MODE_NIGHT_NO
                }
            )
        }
    }
}