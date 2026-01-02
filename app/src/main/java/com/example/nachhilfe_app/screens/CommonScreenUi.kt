package com.example.nachhilfe_app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nachhilfe_app.R
import com.example.nachhilfe_app.Screens
import com.example.nachhilfe_app.tutors.TutorViewModel

@Composable
fun CommonScreenUi(
    viewModel: TutorViewModel,
    navController: NavController,
    nameLabel: String,
    ageLabel: String,
    emailLabel: String,
    buttonText: String,
    isEdit: Boolean = false,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var minClass by rememberSaveable { mutableStateOf("") }
    var maxClass by rememberSaveable { mutableStateOf("") }
    var price by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val errorMessage1 = stringResource(R.string.error_message_1)
    val errorMessage2 = stringResource(R.string.error_message_2)
    val errorMessage3 = stringResource(R.string.error_message_3)
    val errorMeesage4 = stringResource(R.string.error_message_4)

    ShowSnackbar(errorMessage, snackbarHostState) { errorMessage = null }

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
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            EnterInformation(
                value = email,
                onValueChange = { email = it },
                label = emailLabel,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            ClassesInformation(
                 minClass = minClass,
                maxClass = maxClass,
                onValueChange1 = { minClass = it },
                onValueChange2 = { maxClass = it },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.padding(bottom = 16.dp, start = 8.dp, end = 8.dp)
            )

            PriceInformation(
                price = price,
                onValueChange = { price = it },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.padding(bottom = 16.dp, start = 8.dp, end = 8.dp)
            )

            TutorButton(
                text = buttonText,
                modifier = Modifier.padding(bottom = 16.dp),
            ) {
                val trimmedName = name.trim()
                val trimmedAge = age.trim()
                val ageAsInt = trimmedAge.toIntOrNull()
                val trimmedEmail = email.trim()
                val minClassAsInt = minClass.toIntOrNull()
                val maxClassAsInt = maxClass.toIntOrNull()
                val priceAsDouble = price.toDoubleOrNull()


                // Perform validation

                when {
                    trimmedName.isBlank() || trimmedAge.isBlank() || trimmedEmail.isBlank() || minClassAsInt == null || maxClassAsInt == null || priceAsDouble == null -> {
                        errorMessage = errorMessage1
                    }
                    ageAsInt == null || ageAsInt <= 0 -> {
                        errorMessage = errorMessage2
                    }

                    minClassAsInt > maxClassAsInt -> {
                        errorMessage = errorMessage3
                    }
                    minClassAsInt < 5 -> {
                        errorMessage = errorMessage3
                    }
                    maxClassAsInt > 12 -> {
                        errorMessage = errorMessage3
                    }

                    priceAsDouble < 0 -> {
                        errorMessage = errorMeesage4
                    }

                    isEdit -> {
                        viewModel.editTutor(viewModel.currentTutor!!.id, trimmedName, ageAsInt, trimmedEmail, minClassAsInt, maxClassAsInt, priceAsDouble)
                        navController.popBackStack(Screens.Home.name, inclusive = false)

                    }

                    else -> {

                        // Validation passed
                        viewModel.addTutor(trimmedName, ageAsInt, trimmedEmail, minClassAsInt, maxClassAsInt, priceAsDouble)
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
fun ClassesInformation(
    minClass: String,
    maxClass: String,
    onValueChange1: (String) -> Unit,
    onValueChange2: (String) -> Unit,
    keyboardOptions: KeyboardOptions,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.klasse),
            modifier = Modifier.padding(8.dp)

        )

        OutlinedTextField(
            value = minClass,
            onValueChange = onValueChange1,
            textStyle = MaterialTheme.typography.bodyLarge.copy(textAlign = TextAlign.Center),
            keyboardOptions = keyboardOptions,
            modifier = Modifier
                .padding(8.dp)
                .sizeIn(maxWidth = 64.dp, maxHeight = 52.dp)


        )

        Text(
            text = stringResource(R.string.bis),
            modifier = Modifier.padding(8.dp)
        )

        OutlinedTextField(
            value = maxClass,
            onValueChange = onValueChange2,
            textStyle = MaterialTheme.typography.bodyLarge.copy(textAlign = TextAlign.Center),
            keyboardOptions = keyboardOptions,
            modifier = Modifier
                .padding(8.dp)
                .sizeIn(maxWidth = 64.dp, maxHeight = 52.dp)
        )
    }
}

@Composable
fun PriceInformation(
    price: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.preis_pro_stunde),
            modifier = Modifier.padding(8.dp)
        )
        OutlinedTextField(
            value = price,
            onValueChange = onValueChange,
            keyboardOptions = keyboardOptions,
            modifier = Modifier
                .padding(8.dp)
                .sizeIn(maxWidth = 100.dp, maxHeight = 52.dp)

        )
    }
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
private fun ShowSnackbar(
    errorMessage: String?,
    snackbarHostState: SnackbarHostState,
    onSnackbarShown: () -> Unit
) {
    LaunchedEffect(errorMessage) {
        if (errorMessage != null) {
            snackbarHostState.showSnackbar(
                message = errorMessage,
                duration = SnackbarDuration.Short
            )
            onSnackbarShown()
        }
    }
}