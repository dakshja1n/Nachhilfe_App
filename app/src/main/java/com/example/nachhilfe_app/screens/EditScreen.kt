package com.example.nachhilfe_app.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.nachhilfe_app.R
import com.example.nachhilfe_app.tutors.TutorViewModel

@Composable
fun EditScreen(
    viewModel: TutorViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    CommonScreenUi(
        viewModel = viewModel,
        navController = navController,
        nameLabel = stringResource(R.string.neuer_name),
        ageLabel = stringResource(R.string.neues_alter),
        emailLabel = stringResource(R.string.neue_email),
        buttonText = stringResource(R.string.aendern),
        isEdit = true,
        modifier = modifier
    )
}