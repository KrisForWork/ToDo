package com.example.todo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todo_entities")
data class TodoEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)