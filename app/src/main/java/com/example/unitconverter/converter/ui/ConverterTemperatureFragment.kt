package com.example.unitconverter.converter.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.unitconverter.R
import com.example.unitconverter.converter.domain.model.TemperatureUnit
import com.example.unitconverter.converter.presentation.ConverterViewModel
import com.example.unitconverter.databinding.FragmentConverterTemperatureBinding
import com.example.unitconverter.unit.VibrationHelper
import com.example.unitconverter.util.PlayerHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class ConverterTemperatureFragment: Fragment() {

    private var _binding: FragmentConverterTemperatureBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ConverterViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentConverterTemperatureBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeState()
        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonConvertTemperature.setOnClickListener {
            val from = TemperatureUnit.fromDisplayName(binding.spinnerFromTemperature.selectedItem.toString())
            val to = TemperatureUnit.fromDisplayName(binding.spinnerToTemperature.selectedItem.toString())
            if (from == null || to == null) return@setOnClickListener

            viewModel.onTemperatureInputChanged(binding.inputTemperature.text.toString())
            viewModel.onTemperatureFromUnitChanged(from)
            viewModel.onTemperatureToUnitChanged(to)
            viewModel.convertTemperature()

            VibrationHelper.strongVibration(requireContext())
            ding()
        }

//        binding.arrowBackToMainUnitConverter.setOnClickListener {
//            finish()
//        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collectLatest { state ->
                    binding.textViewTemperatureResult.text = state.temperatureResultText ?: ""

                    binding.inputTemperature.error = state.temperatureError
                }
            }
        }
    }

    private fun ding() {
        if (PlayerHelper.isPlaying()) {
            PlayerHelper.stop()
        } else {
            PlayerHelper.playRes(requireContext(), R.raw.confirm)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        PlayerHelper.stop()
        _binding = null
    }

    companion object {
        fun newInstance(): ConverterTemperatureFragment {
            return ConverterTemperatureFragment()
        }
    }
}