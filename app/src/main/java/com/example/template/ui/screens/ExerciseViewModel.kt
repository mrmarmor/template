package com.example.template.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.template.data.model.Exercise
import com.example.template.data.repository.ExerciseApiRepository
import com.example.template.data.repository.ExerciseDBRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class ExerciseViewModel @Inject constructor(val dbRepo: ExerciseDBRepository, val apiRepo: ExerciseApiRepository) : ViewModel() {
    private val _exercises = MutableStateFlow<List<Exercise>>(emptyList())
    val exercises: StateFlow<List<Exercise>> = _exercises

    init { // this will set value to "exercises" when the viewModel is initialized
        viewModelScope.launch {
            try {
                apiRepo.getAllExercises().collect { list: List<Exercise> ->
                    _exercises.value = list
                    list.forEach { exercise ->
                        dbRepo.update(exercise)
                    }
                }

            } catch (e: Exception) {
                dbRepo.getAllExercises().collect { dbList ->
                    _exercises.value = dbList
                }
            }
        }
    }

    fun update(exercise: Exercise) {
        viewModelScope.launch {
            dbRepo.update(exercise)
            apiRepo.update(exercise)
        }
    }
}