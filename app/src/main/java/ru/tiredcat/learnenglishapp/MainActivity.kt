package ru.tiredcat.learnenglishapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.tiredcat.learnenglishapp.ui.screens.QuizScreen
import ru.tiredcat.learnenglishapp.ui.screens.WelcomeScreen
import ru.tiredcat.learnenglishapp.ui.theme.LearnEnglishAppTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.tiredcat.learnenglishapp.data.repository.WordRepository
import ru.tiredcat.learnenglishapp.navigation.Screen
import ru.tiredcat.learnenglishapp.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WordRepository.init(this)
        setContent {
            val navController = rememberNavController()
            val quizViewModel: QuizViewModel = viewModel()
            NavHost(
                navController = navController,
                startDestination = Screen.Welcome.route,
                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars.union(WindowInsets.navigationBars))
            ){
                composable(Screen.Welcome.route) {
                    WelcomeScreen(onStartClick = {navController.navigate(Screen.Quiz.route)})
                }
                composable(Screen.Quiz.route) {
                    QuizScreen(
                        viewModel = quizViewModel,
                        onExit = {navController.popBackStack()}
                        )
                }
            }
        }
    }
}

