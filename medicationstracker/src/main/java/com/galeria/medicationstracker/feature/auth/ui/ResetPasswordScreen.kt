package com.galeria.medicationstracker.feature.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.galeria.medicationstracker.R
import com.galeria.medicationstracker.core.ui.components.FlyButton
import com.galeria.medicationstracker.core.ui.components.FlyTextButton
import com.galeria.medicationstracker.core.ui.components.MyTextField
import com.galeria.medicationstracker.core.ui.theme.MedTrackerTheme
import com.galeria.medicationstracker.feature.auth.presentation.ResetPasswordViewModel

@Composable
fun ResetPasswordScreen(
    modifier: Modifier = Modifier,
    passedEmail: String = "",
    navigateHome: () -> Unit,
    viewModel: ResetPasswordViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) { viewModel.updateEmail(passedEmail) }
    val state = viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            stringResource(R.string.recover_password_screen_title),
            style = MedTrackerTheme.typography.display2Emphasized,
        )

        Spacer(modifier = Modifier.weight(1f))

        MyTextField(
            value = state.value.email,
            onValueChange = { viewModel.updateEmail(it) },
            isError = state.value.emailError?.isNotEmpty() ?: false,
            isPrimaryColor = true,
            errorMessage = state.value.emailError,
            label = "Email",
            placeholder = "Email",
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        )

        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            FlyTextButton(onClick = { navigateHome.invoke() }) {
                Text(
                    text = stringResource(
                        R.string.cancel
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            FlyButton(
                onClick = {
                    viewModel.resetPassword(state.value.email)
                    navigateHome.invoke()
                },
                enabled = true,
            ) {
                Text(text = stringResource(R.string.reset_password))
            }
        }
        Spacer(
            modifier = Modifier
                .height(40.dp)
                .weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AccountRecoveryScreenPreview() {
    MedTrackerTheme {
        ResetPasswordScreen(
            passedEmail = "test@example.com",
            navigateHome = {})
    }
}
