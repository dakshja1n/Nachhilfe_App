package com.example.nachhilfe_app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.tutors.TutorViewModel


@Composable
fun HomeScreen( viewModel: TutorViewModel, modifier: Modifier = Modifier) {
    val tutors by viewModel.tutors.collectAsState()

    LazyColumn(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(16.dp)
    ) {
        items(tutors) { tutor ->
            TutorListItem(tutor = tutor, onDeleteClick = { viewModel.deleteTutor(tutor.id) })
        }
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Welcome to the Tutor App!")
            Button(onClick = {
                // Example: Add a new tutor. In a real app, you'd get this from user input.
                viewModel.addTutor(name = "New Tutor", age = 28)
            }) {
                Text("Add a Test Tutor")
            }
        }
    }
}

@Composable
fun TutorListItem(tutor: Tutor, onDeleteClick: () -> Unit) {
    Card(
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
                Text(text = "Name: ${tutor.name}")
                Text(text = "Age: ${tutor.age}")
            }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = onDeleteClick) {
                Text("Delete")
            }
        }
    }
}