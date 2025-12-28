package com.example.nachhilfe_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.nachhilfe_app.tutors.TutorViewModel
import com.example.nachhilfe_app.tutors.TutorViewModelFactory
import com.example.nachhilfe_app.ui.theme.Nachhilfe_AppTheme
import com.example.nachhilfe_app.util.UserIdManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1. Get the unique user ID
        val userId = UserIdManager(applicationContext).getUserId()

        // 2. Create the ViewModel using the Factory
        val viewModel: TutorViewModel by viewModels { TutorViewModelFactory(userId) }

        setContent {
            Nachhilfe_AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TutorApp(modifier = Modifier.padding(innerPadding), viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun TutorApp(modifier: Modifier = Modifier, viewModel: TutorViewModel) {
    // A simple UI to demonstrate adding a tutor.
    // You can build your full UI here, collecting `viewModel.tutors` to display the list.
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to the Tutor App!")
        Button(onClick = { 
            // Example: Add a new tutor. In a real app, you'd get this from user input.
            viewModel.addTutor(name = "New Tutor", age = 28)
        }) {
            Text("Add a Test Tutor")
        }
    }
}
