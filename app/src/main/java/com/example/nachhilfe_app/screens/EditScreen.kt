package com.example.nachhilfe_app.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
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
        nameLabel = "New Name",
        ageLabel = "New Age",
        emailLabel = "New Email",
        buttonText = "Edit Tutor",
        isEdit = true,
        modifier = modifier
    )
}