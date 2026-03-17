package com.example.unitconverter.maComposable.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.unitconverter.R

@Composable
fun UnitConverterTheme(
    content: @Composable () -> Unit
) {

    val darkTheme = isSystemInDarkTheme()

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = colorResource(R.color.blue),
            onPrimary = colorResource(R.color.white),
            secondary = colorResource(R.color.white),
            onSecondary = colorResource(R.color.white),
            surface = colorResource(R.color.light_gray),
            background = colorResource(R.color.black)
        )
    } else {
        lightColorScheme(
            primary = colorResource(R.color.blue),
            onPrimary = colorResource(R.color.white),
            secondary = colorResource(R.color.white),
            onSecondary = colorResource(R.color.black),
            surface = colorResource(R.color.light_gray),
            background = colorResource(R.color.white)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}