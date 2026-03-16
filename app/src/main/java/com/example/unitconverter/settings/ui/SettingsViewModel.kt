package com.example.unitconverter.settings.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.unitconverter.settings.domain.interactor.SettingsInteractor
import com.example.unitconverter.sharing.domain.interactor.SharingInteractor
import com.example.unitconverter.sharing.domain.model.EmailData
import com.example.unitconverter.util.SingleLiveEvent
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent

class SettingsViewModel(
    private val sharingInteractor: SharingInteractor,
    private val settingsInteractor: SettingsInteractor,
    private val analytics: FirebaseAnalytics // для сбора аналитики
) : ViewModel() {

    // Тема
    private val isDarkTheme = MutableLiveData<Boolean>()
    fun observeIsDarkTheme(): LiveData<Boolean> = isDarkTheme

    // События
    private val shareAppEvent = SingleLiveEvent<String>() // одноразовое событие
    fun observeShareAppEvent(): LiveData<String> = shareAppEvent

    private val openTermsEvent = SingleLiveEvent<String>() // одноразовое событие
    fun observeOpenTermsEvent(): LiveData<String> = openTermsEvent

    private val supportEmailEvent = SingleLiveEvent<EmailData>() // одноразовое событие
    fun observeSupportEmailEvent(): LiveData<EmailData> = supportEmailEvent

    init {
        isDarkTheme.value = settingsInteractor.isDarkModeEnable()
    }

    // UI actions
    fun toggleTheme(enabled: Boolean) {
        settingsInteractor.setDarkThemeEnabled(enabled)
        isDarkTheme.value = enabled
    }

    fun onShareAppClicked() {
        shareAppEvent.value = sharingInteractor.getShareAppLink()
        analytics.logEvent("somebody_share") {
            param("link", 123)
        }

    }

    fun onTermsClicked() {
        openTermsEvent.value = sharingInteractor.getTermsLink()
    }

    fun onSupportClicked() {
        supportEmailEvent.value = sharingInteractor.getSupportEmailData()
    }
}
