package com.example.todoapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.data.local.TaskDatabase
import com.example.todoapp.data.repository.TaskRepositoryImpl
import com.example.todoapp.ui.viewmodel.TaskViewModel
import com.example.todoapp.ui.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.launch

// MS5 – UI (Activity)
// Talks ONLY to the ViewModel.
// Does NOT import: TaskDao, TaskDatabase, TaskRepository, or any Room class.
// Observes StateFlow from ViewModel. Calls ViewModel methods on user events.

class MainActivity : AppCompatActivity() {

    // Wiring: UI creates the dependency graph (DB → Repo → VM).
    // This is manual DI — no Hilt/Dagger needed.
    private val viewModel: TaskViewModel by viewModels {
        val db = TaskDatabase.getDatabase(applicationContext)
        val repo = TaskRepositoryImpl(db.taskDao())
        TaskViewModelFactory(repo)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputField = findViewById<EditText>(R.id.inputField)
        val addButton  = findViewById<Button>(R.id.addButton)
        val recycler   = findViewById<RecyclerView>(R.id.recyclerView)
        val emptyText  = findViewById<TextView>(R.id.emptyText)

        val adapter = TaskAdapter()
        recycler.adapter = adapter
        recycler.layoutManager = LinearLayoutManager(this)

        // Observe StateFlow — UI updates automatically when tasks change
        lifecycleScope.launch {
            viewModel.tasks.collect { taskList ->
                adapter.submitList(taskList)
                emptyText.visibility =
                    if (taskList.isEmpty()) android.view.View.VISIBLE
                    else android.view.View.GONE
            }
        }

        addButton.setOnClickListener {
            val title = inputField.text.toString()
            viewModel.addTask(title)
            inputField.text.clear()
        }
    }
}