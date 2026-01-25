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
import com.example.unitconverter.converter.domain.model.PressureUnit
import com.example.unitconverter.converter.presentation.ConverterViewModel
import com.example.unitconverter.databinding.FragmentConverterPressureBinding
import com.example.unitconverter.unit.VibrationHelper
import com.example.unitconverter.util.PlayerHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class ConverterPressureFragment : Fragment() {

    private var _binding: FragmentConverterPressureBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ConverterViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentConverterPressureBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeState()
        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonConvert.setOnClickListener {
            val from = PressureUnit.fromDisplayName(binding.spinnerFromUnit.selectedItem.toString())
            val to = PressureUnit.fromDisplayName(binding.spinnerToUnit.selectedItem.toString())
            if (from == null || to == null) return@setOnClickListener

            viewModel.onPressureInputChanged(binding.inputValue.text.toString())
            viewModel.onPressureFromUnitChanged(from)
            viewModel.onPressureToUnitChanged(to)
            viewModel.convertPressure()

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
                    binding.textViewResult.text = state.pressureResultText ?: ""

                    binding.inputValue.error = state.pressureError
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
        fun newInstance(): ConverterPressureFragment {
            return ConverterPressureFragment()
        }
    }
}