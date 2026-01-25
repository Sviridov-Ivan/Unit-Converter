package com.example.unitconverter.nsh.data

import android.content.Context
import com.example.unitconverter.nsh.domain.repository.NSHRepository
import com.example.unitconverter.nsh.domain.model.NSHPoint
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NSHRepositoryImpl( // читает JSON из assets
    private val context: Context,
    private val gson: Gson = Gson()
) : NSHRepository {
    private val cache = mutableMapOf<String, List<NSHPoint>>()

    override suspend fun getSensors(): List<String> = withContext(Dispatchers.IO) {
        ensureLoaded()
        cache.keys.toList()
    }

    override suspend fun getPointsForSensor(sensor: String): List<NSHPoint> = withContext(Dispatchers.IO) {
        ensureLoaded()
        cache[sensor] ?: emptyList()
    }

    private fun loadFromAssets(): Map<String, List<NSHPoint>> {
        context.assets.open("nsh_data.json").use { stream ->
            val reader = stream.bufferedReader()
            val json = reader.readText()
            val type = object : TypeToken<Map<String, List<NSHPoint>>>() {}.type
            return gson.fromJson(json, type) ?: emptyMap()
        }
    }

    private fun ensureLoaded() {
        if (cache.isEmpty()) {
            val loaded = loadFromAssets()
            cache.putAll(loaded)
        }
    }
}
// Примечание: репозиторий кэширует данные в памяти (подходит для статичных справочников). Если понадобится — можно добавить принудительное обновление.