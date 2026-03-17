package com.example.unitconverter.maComposable.ui

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unitconverter.R
import com.example.unitconverter.maComposable.presentation.CurrentConverterState
import com.example.unitconverter.maComposable.presentation.CurrentConverterViewModel
import com.example.unitconverter.maComposable.ui.theme.UnitConverterTheme
import androidx.compose.material3.CardDefaults

@Composable
fun CurrentConverterScreen(
    viewModel: CurrentConverterViewModel
    //viewModel: CurrentConverterViewModel = viewModel() // если добавить зависимость implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0") тогда можно и так, но лучше вызввать viewModel во фрагменте
) {
    val state by viewModel.state.collectAsState()
    CurrentConverterContent(
        state = state,
        onMinChange = viewModel::updatePhysMin,
        onMaxChange = viewModel:: updatePhysMax,
        onPhysChange = viewModel::updatePhysValue,
        onCurrentChange = viewModel::updateCurrentValue
    )
}
@Composable
fun CurrentConverterContent(
    state: CurrentConverterState,
    onMinChange: (String) -> Unit,
    onMaxChange: (String) -> Unit,
    onPhysChange: (String) -> Unit,
    onCurrentChange: (String) -> Unit
    ) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

//            item {
//                Text(
//                    text = "4-20 mA Converter",
//                    style = MaterialTheme.typography.headlineMedium
//                )
//            }

            item {
                RangeCard(
                    physMin = state.physMin,
                    physMax = state.physMax,
                    onMinChange = onMinChange,
                    onMaxChange = onMaxChange

                )
            }

            item {
                PhysicalToCurrentCard(
                    value = state.physValue,
                    result = state.resultCurrent,
                    onValueChange = onPhysChange
                )
            }

            item {
                CurrentToPhysicalCard(
                    value = state.currentValue,
                    result = state.resultPhysical,
                    onValueChange = onCurrentChange
                )
            }

            state.errorMessage?.let {
                item {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun RangeCard(
    physMin: String,
    physMax: String,
    onMinChange: (String) -> Unit,
    onMaxChange: (String) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.onSecondary
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(stringResource(R.string.sensor_range), style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = physMin,
                onValueChange = onMinChange,
                label = { Text(stringResource(R.string.sensor_min)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = physMax,
                onValueChange = onMaxChange,
                label = { Text(stringResource(R.string.sensor_max)) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun PhysicalToCurrentCard(
    value: String,
    result: String,
    onValueChange: (String) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.onSecondary
        )
        ) {
        Column(Modifier.padding(16.dp)) {

            Text(stringResource(R.string.from_phys_to_ma),
                style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                label = { Text(stringResource(R.string.input_value_phys)) },
                modifier = Modifier.fillMaxWidth()
            )

            if (result.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "$result mA",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun CurrentToPhysicalCard(
    value: String,
    result: String,
    onValueChange: (String) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.onSecondary
        )
    ) {
        Column(Modifier.padding(16.dp)) {

            Text(stringResource(R.string.from_ma_to_phys),
                style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                label = { Text(stringResource(R.string.input_value_ma)) },
                modifier = Modifier.fillMaxWidth()
            )

            if (result.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "$result unit",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CurrentConverterPreview() {
    val previewState = CurrentConverterState(
        physMin = "-50",
        physMax = "500",
        physValue = "100",
        resultCurrent = "10.18",
        currentValue = "",
        resultPhysical = "",
        errorMessage = null
    )

    MaterialTheme {
        CurrentConverterContent(
            state = previewState,
            onMinChange = {},
            onMaxChange = {},
            onPhysChange = {},
            onCurrentChange = {}
        )
    }
}

@Preview(
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
fun DarkPreview() {
    val previewState = CurrentConverterState(
        physMin = "-50",
        physMax = "500",
        physValue = "100",
        resultCurrent = "10.18",
        currentValue = "",
        resultPhysical = "",
        errorMessage = null
    )

    UnitConverterTheme {
        CurrentConverterContent(
            state = previewState,
            onMinChange = {},
            onMaxChange = {},
            onPhysChange = {},
            onCurrentChange = {}
        )
    }
}

