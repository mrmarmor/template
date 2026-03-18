package com.example.template.data.repository

import com.example.template.data.local.dao.ExerciseDao
import com.example.template.data.model.Exercise
import com.example.template.data.remote.ExerciseApi
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton // THE BRIDGE BETWEEN DATA AND VIEWMODEL
class ExerciseDBRepository @Inject constructor(private val exerciseDao: ExerciseDao) {
    fun getAllExercises(): Flow<List<Exercise>> = exerciseDao.getAllExercises()

    suspend fun update(exercise: Exercise): Unit {
        exerciseDao.insertExercise(exercise)
    }

    /*suspend fun reset(): Unit {
        exerciseDao.deleteExercise(exercise)
    }*/
}