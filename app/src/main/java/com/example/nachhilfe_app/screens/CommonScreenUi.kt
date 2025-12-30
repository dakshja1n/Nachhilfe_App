package com.example.nachhilfe_app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nachhilfe_app.Screens
import com.example.nachhilfe_app.tutors.TutorViewModel

@Composable
fun CommonScreenUi(
    viewModel: TutorViewModel,
    navController: NavController,
    nameLabel: String,
    ageLabel: String,
    buttonText: String,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    ShowSnackbar(errorMessage, snackbarHostState)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    ) { paddingValues ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            EnterInformation(
                value = name,
                onValueChange = { name = it },
                label = nameLabel,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.padding(bottom = 16.dp),
            )

            EnterInformation(
                value = age,
                onValueChange = { age = it },
                label = ageLabel,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            TutorButton(
                text = buttonText,
                modifier = Modifier.padding(bottom = 16.dp),
            ) {
                val trimmedName = name.trim()
                val trimmedAge = age.trim()
                val ageAsInt = trimmedAge.toIntOrNull()

                when {
                    trimmedName.isBlank() || trimmedAge.isBlank() -> {
                        errorMessage = "Please fill out all fields."
                    }
                    ageAsInt == null -> {
                        errorMessage = "Please enter a valid number for age."
                    }
                    else -> {
                        // Validation passed
                        viewModel.addTutor(trimmedName, ageAsInt)
                        navController.popBackStack(Screens.Home.name, inclusive = false)
                    }
                }
            }
        }
    }
}

@Composable
private fun EnterInformation(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardOptions: KeyboardOptions,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = keyboardOptions,
        modifier = modifier,
        leadingIcon = leadingIcon
    )
}

@Composable
private fun TutorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(text = text)
    }
}

@Composable
private fun ShowSnackbar(errorMessage: String?, snackbarHostState: SnackbarHostState) {
    LaunchedEffect(errorMessage) {
        if (errorMessage != null) {
            snackbarHostState.showSnackbar(
                message = errorMessage,
                duration = SnackbarDuration.Short
            )
        }
    }
}