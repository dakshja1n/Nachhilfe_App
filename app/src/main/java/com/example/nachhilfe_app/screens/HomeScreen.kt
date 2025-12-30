package com.example.nachhilfe_app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.tutors.TutorViewModel


@Composable
fun HomeScreen(viewModel: TutorViewModel, modifier: Modifier = Modifier) {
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
                    onDeleteClick = { viewModel.deleteTutor(tutor.id) }
                )
            }
        }
    }
}


@Composable
private fun TutorListItem(tutor: Tutor, isOwner: Boolean, onDeleteClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.primaryContainer),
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
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Age: ${tutor.age}",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            if (isOwner) { // Conditionally display the button
                Spacer(modifier = Modifier.width(16.dp))
                Button(onClick = onDeleteClick) {
                    Text("Delete")
                }
            }
        }
    }
}
