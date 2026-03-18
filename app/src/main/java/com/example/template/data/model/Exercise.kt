package com.example.template.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "exercises")
data class Exercise (
    @PrimaryKey val id: String = UUID.randomUUID().toString(), //כל ערך בטבלה ייחודי
    val name: String,
    val category: String = "",
    val description: String = "",
    val image: String?,
    val video: String?,
    var isDone: Boolean = false,
)