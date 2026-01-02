package com.example.nachhilfe_app.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.nachhilfe_app.R
import com.example.nachhilfe_app.tutors.TutorViewModel


@Composable
fun CreateTutorScreen(
    viewModel: TutorViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    CommonScreenUi(
        viewModel = viewModel,
        navController = navController,
        nameLabel = stringResource(R.string.name),
        ageLabel = stringResource(R.string.alter),
        emailLabel = stringResource(R.string.email),
        buttonText = stringResource(R.string.hinzufuegen),
        modifier = modifier
    )
}