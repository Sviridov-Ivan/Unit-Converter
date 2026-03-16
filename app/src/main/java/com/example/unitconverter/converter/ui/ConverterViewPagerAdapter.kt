package com.example.unitconverter.converter.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.unitconverter.maComposable.ui.ConverterCurrentFragment

class ConverterViewPagerAdapter (
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle
) : FragmentStateAdapter(fragmentManager, lifecycle) { // стандартный адаптер для ViewPager2

    override fun getItemCount(): Int = 3 // количество вкладок (фрагментов) добавил Fragment + Compose = maCurrent

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ConverterPressureFragment.newInstance() // вкладка с конвертером по давлению
            1 -> ConverterTemperatureFragment.newInstance() // вкладка с конвертером по температуре
            2 -> ConverterCurrentFragment() // новый Compose Fragment
            else -> throw IllegalStateException("Unexpected position $position")
        }
    }
}