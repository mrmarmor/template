package com.example.template.ui.screens

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.template.data.model.Exercise

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseScreen(viewModel: ExerciseViewModel = hiltViewModel(), gotoDetails: (exercise: Exercise) -> Unit) {
    val exercises by viewModel.exercises.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxWidth(0.8f).fillMaxHeight(0.5f)
    ) {
        items(items = exercises) { myExercise ->
            ExerciseItem(exercise = myExercise,
                onToggleDone = {
                    val updatedExercise = myExercise.copy(isDone = !myExercise.isDone)
                    viewModel.update(updatedExercise)
                },
                onItemClick = { exercise ->
                    gotoDetails(exercise)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseScreenPreview() {
    val exercises = listOf(
        Exercise("1", "push ups", "strength", "description1", null, null,  false),
        Exercise("2", "walking", "breath", "description2", null, null, true)
    )

    LazyColumn {
        items(exercises) { exercise ->
            ExerciseItem(exercise = exercise, onToggleDone = {}, onItemClick = {})
        }
    }
}

@Composable
fun ExerciseItem(exercise: Exercise, onToggleDone: () -> Unit, onItemClick: (exercise: Exercise) -> Unit) {
    Row(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onItemClick(exercise) }
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = exercise.name, style = MaterialTheme.typography.titleMedium)
            Text(text = exercise.category, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Checkbox(checked = exercise.isDone, onCheckedChange = { onToggleDone() })
    }
}