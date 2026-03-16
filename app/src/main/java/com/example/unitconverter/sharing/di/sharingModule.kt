package com.example.unitconverter.sharing.di

import com.example.unitconverter.sharing.data.ExternalNavigator
import com.example.unitconverter.sharing.data.ExternalNavigatorImpl
import com.example.unitconverter.sharing.data.impl.SharingInteractorImpl
import com.example.unitconverter.sharing.domain.interactor.SharingInteractor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val sharingModule = module {

    // data
    // ExternalNavigator
    single<ExternalNavigator> {
        ExternalNavigatorImpl(androidContext())
    }

    // domain
    // SharingInteractor
    single<SharingInteractor> {
        SharingInteractorImpl(androidContext())
    }

}