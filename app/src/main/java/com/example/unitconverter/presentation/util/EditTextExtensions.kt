package com.example.unitconverter.presentation.util

import android.widget.EditText

// Универсальная функция проверки и получения Double из EditText
fun EditText.getDoubleOrError(fieldName: String): Double? {
    val text = this.text.toString().trim()
    if (text.isBlank()) {
        this.error = "Введите $fieldName"
        return null
    }
    val value = text.toDoubleOrNull()
    if (value == null) {
        this.error = "$fieldName должно быть числом"
        return null
    }
    return value
}