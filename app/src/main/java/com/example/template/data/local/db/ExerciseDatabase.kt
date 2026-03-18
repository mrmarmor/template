package com.example.template.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.template.data.local.dao.ExerciseDao
import com.example.template.data.model.Exercise

@Database(entities = [Exercise::class], version = 1, exportSchema = false)
abstract class ExerciseDatabase : RoomDatabase() {
    abstract fun ExerciseDao(): ExerciseDao
}