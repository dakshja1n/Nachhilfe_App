package com.example.nachhilfe_app.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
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
        nameLabel = "Name",
        ageLabel = "Age",
        emailLabel = "Email",
        buttonText = "Create Tutor",
        modifier = modifier
    )
}