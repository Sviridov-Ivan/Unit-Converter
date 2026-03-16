package com.example.unitconverter.root.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.unitconverter.R
import com.example.unitconverter.databinding.ActivityRootBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class RootActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRootBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_root)

        // из-за проблем обратной совместимости Navigation Component
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.container_view) as NavHostFragment // подключение NavHostFragment к контейнеру фрагментов в RootActivity в androidx.fragment.app.FragmentContainerView // из-за проблем обратной совместимости Navigation Component
        val navController = navHostFragment.navController // Получаем экземпляр NavController у найденного навигационного фрагмента

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.setupWithNavController(navController)

    }
}