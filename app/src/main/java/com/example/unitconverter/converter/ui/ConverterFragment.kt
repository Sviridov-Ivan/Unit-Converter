package com.example.unitconverter.converter.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.unitconverter.R
import com.example.unitconverter.databinding.FragmentConverterBinding
import com.google.android.material.tabs.TabLayoutMediator


class ConverterFragment : Fragment() {

    private var _binding: FragmentConverterBinding? = null

    private val binding get() = _binding!!

    private lateinit var tabMediator: TabLayoutMediator

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentConverterBinding.inflate(inflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.converterLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupViewPager() // функция для работы с медиатором для tabLayout и viewPager)
    }

    private fun setupViewPager() {
        val adapter = ConverterViewPagerAdapter(childFragmentManager, lifecycle)
        binding.viewPager.adapter = adapter

        // TabLayoutMediator
        tabMediator = TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = getString(R.string.tab_pressure_converter)
                1 -> tab.text = getString(R.string.tab_temperature_converter)
                2 -> tab.text = getString(R.string.tab_current_converter) // новая вкладка
            }
        }
        tabMediator.attach()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Освобождаем медиатор, чтобы не было утечек
        tabMediator.detach()
        _binding = null
    }
}