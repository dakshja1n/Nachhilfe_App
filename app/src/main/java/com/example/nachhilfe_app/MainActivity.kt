package com.example.nachhilfe_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.nachhilfe_app.screens.HomeScreen
import com.example.nachhilfe_app.tutors.TutorViewModel
import com.example.nachhilfe_app.tutors.TutorViewModelFactory
import com.example.nachhilfe_app.ui.theme.Nachhilfe_AppTheme
import com.example.nachhilfe_app.util.UserIdManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val userId = UserIdManager(applicationContext).getUserId()
        val viewModel: TutorViewModel by viewModels { TutorViewModelFactory(userId) }

        setContent {
            Nachhilfe_AppTheme {
                TutorApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorApp(modifier: Modifier = Modifier, viewModel: TutorViewModel) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Angebote") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { 
                viewModel.addTutor(name = "New Tutor", age = 28)
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add Tutor")
            }
        }
    ) { innerPadding ->
        HomeScreen(
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
