package com.example.todoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// MS1 – Entity
// Represents a single to-do item stored in the database.
// Each instance maps to one row in the "tasks" table.

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)