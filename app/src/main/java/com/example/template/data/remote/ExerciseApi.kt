package com.example.template.data.remote

import com.example.template.data.model.Exercise
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ExerciseApi {
    @GET("get_exercises")
    suspend fun getExercises(): List<Exercise>

    @POST("update_exercise")
    suspend fun updateExercise(@Body exercise: Exercise)
}