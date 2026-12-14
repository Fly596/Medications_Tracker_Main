package com.galeria.medicationstracker.feature.medications.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.galeria.medicationstracker.R
import com.galeria.medicationstracker.core.ui.components.GPrimaryButton
import com.galeria.medicationstracker.core.ui.theme.MedTrackerTheme
import com.galeria.medicationstracker.core.ui.theme.MedTrackerTheme.colors
import com.galeria.medicationstracker.core.ui.theme.MedTrackerTheme.typography
import com.galeria.medicationstracker.feature.medications.presentation.MoodTrackerViewModel

// Для записи оценки самочувствия.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodTrackerScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    viewModel: MoodTrackerViewModel = hiltViewModel(),
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    MedTrackerTheme {
        Scaffold(
            containerColor = colors.secondaryBackground,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = (stringResource(R.string.how_are_you_feeling_today)),
                            style = typography.title1Emphasized,
                            color = colors.primaryLabel,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Default.ArrowBackIosNew,
                                contentDescription = "Back",
                                tint = colors.primaryLabel,
                                //    modifier = Modifier.size(28.dp),
                            )
                        }
                    },
                    actions = { },

                    windowInsets = WindowInsets(top = 0, bottom = 0),
                )

            },
        ) { innerPadding ->
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Slider(
                    value = uiState.value.moodValue.toFloat(),
                    onValueChange = { viewModel.updateMood(it.toInt()) },
                    valueRange = 1f..10f,
                    steps = 8,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(text = "${uiState.value.moodValue}")

                TextField(
                    value = uiState.value.notes ?: "",
                    onValueChange = { viewModel.updateNotes(it) },
                    label = { Text(stringResource(R.string.notes)) },
                )

                GPrimaryButton(onClick = { viewModel.addMood() }) {
                    Text(text = stringResource(R.string.add_mood))
                }
            }
        }
    }
}
