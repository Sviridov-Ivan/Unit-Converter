package com.example.unitconverter.sharing.data

import com.example.unitconverter.sharing.domain.model.EmailData

interface ExternalNavigator { // выход в Android (Activity, Intent) — чтобы интерактор не зависел от Android SDK напрямую
    fun shareLink(link: String)
    fun openLink(link: String)
    fun openEmail(emailData: EmailData)
}