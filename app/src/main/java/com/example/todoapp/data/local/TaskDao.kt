package com.example.todoapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// MS1 – DAO
// Declares all database operations for the Task entity.
// This interface is implemented automatically by Room at compile time.
// Only the Repository is allowed to call these methods.

@Dao
interface TaskDao {

    // MS1: suspend insert – runs off the main thread via coroutines
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)

    // MS1: reactive query – returns a live stream of all tasks,
    // newest first. The UI will update automatically when data changes.
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>
}