package com.example.todoapp

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.AppDatabase
import com.example.todoapp.network.RetrofitClient
import com.example.todoapp.repository.TaskRepository
import com.example.todoapp.ui.TaskAdapter
import com.example.todoapp.ui.TaskViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.button.MaterialButton
class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = AppDatabase.getInstance(applicationContext)
        val repo = TaskRepository(db.taskDao(), RetrofitClient.api)
        viewModel = ViewModelProvider(this, TaskViewModel.Factory(repo)).get(TaskViewModel::class.java)

        adapter = TaskAdapter { task, action ->
            when (action) {
                TaskAdapter.Action.Toggle -> viewModel.toggleStatus(task)
                TaskAdapter.Action.Delete -> viewModel.delete(task)
            }
        }

        val recycler = findViewById<RecyclerView>(R.id.recycler)
        val fab = findViewById<FloatingActionButton>(R.id.fab)
        val syncBtn = findViewById<MaterialButton>(R.id.syncBtn)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        viewModel.tasks.observe(this) { list ->
            adapter.submitList(list)
        }

        fab.setOnClickListener { showAddDialog() }
        syncBtn.setOnClickListener { viewModel.sync() }
    }

    private fun showAddDialog() {
        val v = LayoutInflater.from(this).inflate(R.layout.dialog_add, null)
        val title = v.findViewById<EditText>(R.id.etTitle)
        AlertDialog.Builder(this)
            .setTitle("Add Task")
            .setView(v)
            .setPositiveButton("Add") { _, _ ->
                val t = title.text.toString().trim()
                if (t.isNotEmpty()) viewModel.add(t)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
