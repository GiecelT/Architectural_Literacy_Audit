package com.example.todoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.local.Task
import com.example.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// MS4 – ViewModel
// Knows about: Repository interface only.
// Does NOT import: TaskDao, TaskDatabase, or any Room class.
// Survives configuration changes.
// Coroutines are launched here via viewModelScope.

// ViewModel does not import DAO or Database. ✓

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    // Collect the reactive Flow from Repository,
    // expose as StateFlow so the UI can observe it.
    val tasks: StateFlow<List<Task>> = repository.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.insertTask(Task(title = title.trim()))
        }
    }
}

// MS4 – ViewModelFactory
// Manually passes Repository into ViewModel — no DI framework needed.
class TaskViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}