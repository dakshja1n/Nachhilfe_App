package com.example.nachhilfe_app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nachhilfe_app.Screens
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.tutors.TutorViewModel
import java.text.NumberFormat


@Composable
fun HomeScreen(
    viewModel: TutorViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val tutors by viewModel.tutors.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState() // observe loading state

    if (isLoading) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        //For Loading Screen
    } else {
        LazyColumn(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.padding(16.dp)
        ) {
            items(tutors) { tutor ->
                TutorListItem(
                    tutor = tutor,
                    isOwner = viewModel.userId == tutor.userId,
                    onDeleteClick = { viewModel.deleteTutor(tutor.id) },
                    viewModel = viewModel,
                    navController = navController
                )
            }
        }
    }
}


@Composable
private fun TutorListItem(tutor: Tutor, isOwner: Boolean, viewModel: TutorViewModel, navController: NavController, onDeleteClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.secondaryContainer),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = tutor.name,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Alter: ${tutor.age}",
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )

                Text(
                    text = try {
                        "Klasse ${tutor.minClass} bis ${tutor.maxClass}"
                    } catch (e: NoSuchElementException) {
                        "Keine Klassen"
                    },
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                val format: NumberFormat = NumberFormat.getCurrencyInstance()
                Text(
                    text = "Preis: ${format.format(tutor.price)} ",
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                Text(
                    text = "E-Mail Adresse: \n${tutor.email}",
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
            }
            if (isOwner) { // Conditionally display the button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(
                        onClick = {
                            viewModel.currentTutor = tutor
                            navController.navigate(Screens.EditTutor.name)
                        }
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }

                    IconButton(onClick = onDeleteClick) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }

            }
        }
    }
}
