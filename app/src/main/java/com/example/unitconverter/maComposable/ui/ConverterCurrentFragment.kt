package com.example.unitconverter.maComposable.ui

import android.os.Bundle
import android.view.View
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.unitconverter.R
import com.example.unitconverter.maComposable.presentation.CurrentConverterViewModel
import com.example.unitconverter.maComposable.ui.theme.UnitConverterTheme


class ConverterCurrentFragment : Fragment(R.layout.fragment_current_converter) { // привязывает лэйаут внутри с функцией Compose fun CurrentConverterScreen

    private val viewModel: CurrentConverterViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val composeView = view.findViewById<ComposeView>(R.id.composeCurrentConverter)
        composeView.setContent {

            // вызов Compose функции CurrentConverterScreen
            UnitConverterTheme {
                CurrentConverterScreen(viewModel = viewModel)
            }
        }
    }
}