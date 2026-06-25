package com.example.todoapp.data.repository

import com.example.todoapp.data.local.Task
import com.example.todoapp.data.local.TaskDao
import kotlinx.coroutines.flow.Flow

// MS3 – Repository Implementation
// The ONLY class allowed to call TaskDao methods.
// Accepts DAO via constructor injection — no database
// is instantiated here. No UI logic lives here.
// If the data source changes (e.g., remote API), only
// this class changes. The ViewModel stays untouched.

class TaskRepositoryImpl(
    private val taskDao: TaskDao
) : TaskRepository {

    override suspend fun insertTask(task: Task) {
        taskDao.insertTask(task)
    }

    override fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAllTasks()
    }
}