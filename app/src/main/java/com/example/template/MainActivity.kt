package com.example.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.template.data.model.Exercise
import com.example.template.ui.screens.DetailsScreen
import com.example.template.ui.screens.ExerciseScreen
import com.example.template.ui.screens.ExerciseViewModel
import com.example.template.ui.theme.TemplateTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                var selectedExercise: Exercise? = null

                NavHost(navController, startDestination = "exercises") {
                    composable("exercises") {
                        val exerciseViewModel: ExerciseViewModel = hiltViewModel()
                        ExerciseScreen(exerciseViewModel, gotoDetails = { exercise ->
                            selectedExercise = exercise
                            navController.navigate("details/${exercise.id}")
                        }) }
                    composable("details/{exerciseId}") {
                        //val exerciseViewModel: ExerciseViewModel = hiltViewModel() //every module provided by hilt will be initialized due to this line
                        DetailsScreen(exercise = selectedExercise!!, onBack={ navController.popBackStack() })
                    }
                }
            }
        }
    }
}