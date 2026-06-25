package com.example.todoapp.data.repository

import com.example.todoapp.data.local.Task
import kotlinx.coroutines.flow.Flow

// MS3 – Repository Interface
// Defines the contract for data operations.
// The ViewModel depends only on this interface — it has no idea
// whether data comes from Room, a network API, or a cache.
// This is the abstraction boundary.

interface TaskRepository {
    suspend fun insertTask(task: Task)
    fun getAllTasks(): Flow<List<Task>>
}