package com.example.unitconverter.sharing.domain.interactor

import com.example.unitconverter.sharing.domain.model.EmailData

interface SharingInteractor {
    fun getShareAppLink(): String
    fun getTermsLink(): String
    fun getSupportEmailData(): EmailData
}