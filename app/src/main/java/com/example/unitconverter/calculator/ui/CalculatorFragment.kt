package com.example.unitconverter.calculator.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.unitconverter.R
import com.example.unitconverter.calculator.presentation.CalculatorViewModel
import com.example.unitconverter.databinding.FragmentElectricCalculatorBinding
import com.example.unitconverter.unit.VibrationHelper
import com.example.unitconverter.util.PlayerHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class CalculatorFragment: Fragment() {

    private val viewModel: CalculatorViewModel by viewModel()

    private var _binding: FragmentElectricCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentElectricCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.calculatorLayout)) { v, insets -> // присваиваю id для головного layout в верстке
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        observeState()
        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonCalculate.setOnClickListener {
            viewModel.onPowerInputChanged(binding.inputPower.text.toString())
            viewModel.onCosPhiInputChanged(binding.inputCos.text.toString())

            val phase = binding.spinnerPhase.selectedItem.toString()
            viewModel.onPhaseChanged(phase)

            val material = binding.spinnerMaterial.selectedItem.toString()
            viewModel.onMaterialChanged(material == "Медь")

            viewModel.calculate()

            VibrationHelper.strongVibration(requireContext())
            ding()
        }

//        binding.arrowBackToMainCalculator.setOnClickListener {
//            finish()
//        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.ui.collectLatest { state ->
                    binding.resultView.text = state.resultText
                    binding.inputPower.error = state.powerError
                    binding.inputCos.error = state.cosPhiError
                }
            }
        }
    }

    private fun ding() {
        if (PlayerHelper.isPlaying()) {
            PlayerHelper.stop()
        } else {
            PlayerHelper.playRes(requireContext(), R.raw.calculator)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        PlayerHelper.stop()
        _binding = null
    }

}