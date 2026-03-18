package com.example.template.data.repository

import com.example.template.data.model.Exercise
import com.example.template.data.remote.ExerciseApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExerciseApiRepository @Inject constructor(private val exerciseApi: ExerciseApi) {
    fun getAllExercises(): Flow<List<Exercise>> = flow {
        emit(exerciseApi.getExercises())
    }

    suspend fun update(exercise: Exercise) {
        exerciseApi.updateExercise(exercise)
    }
}