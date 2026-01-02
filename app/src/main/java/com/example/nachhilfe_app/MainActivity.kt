package com.example.nachhilfe_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.nachhilfe_app.screens.CreateTutorScreen
import com.example.nachhilfe_app.screens.EditScreen
import com.example.nachhilfe_app.screens.HomeScreen
import com.example.nachhilfe_app.tutors.TutorViewModel
import com.example.nachhilfe_app.tutors.TutorViewModelFactory
import com.example.nachhilfe_app.ui.theme.Nachhilfe_AppTheme
import com.example.nachhilfe_app.util.UserIdManager

enum class Screens(@StringRes val title: Int) {
    Home(
        title = R.string.angebote),
    CreateTutor(R.string.tutor_hinzufuegen),
    EditTutor(R.string.bearbeiten)
}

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
fun TutorApp(
    modifier: Modifier = Modifier,
    viewModel: TutorViewModel,
    navController: NavHostController = rememberNavController()
) {
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
    val currentScreen = Screens.valueOf(
        backStackEntry?.destination?.route ?: Screens.Home.name
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(currentScreen.title)) },
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(
                            onClick = { navController.navigateUp() },
                            colors = IconButtonDefaults.iconButtonColors(MaterialTheme.colorScheme.secondaryContainer)) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.zurueck),
                            )

                        }
                    }
                }
            )
        },
        floatingActionButton = {
            if (currentScreen == Screens.Home) {
                FloatingActionButton(onClick = {
                    navController.navigate(Screens.CreateTutor.name)
                }) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.tutor_hinzufuegen))
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screens.Home.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(route = Screens.Home.name) {
                HomeScreen(
                    viewModel = viewModel,
                    navController = navController
                )
            }

            composable(route = Screens.CreateTutor.name) {
                CreateTutorScreen(
                    viewModel = viewModel,
                    navController = navController
                )
            }

            composable(route = Screens.EditTutor.name) {
                EditScreen(
                    viewModel = viewModel,
                    navController = navController,
                )
            }
        }
    }
}
