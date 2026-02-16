package com.example.todoapp.ui

import androidx.lifecycle.*
import com.example.todoapp.data.Task
import com.example.todoapp.repository.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(private val repo: TaskRepository) : ViewModel() {
    val tasks: LiveData<List<Task>> = repo.getAll().asLiveData()

    fun add(title: String) = viewModelScope.launch { repo.add(title) }

    fun toggleStatus(task: Task) = viewModelScope.launch {
        val newStatus = when (task.status) {
            "todo" -> "in_progress"
            "in_progress" -> "completed"
            else -> "todo"
        }
        repo.update(task.copy(status = newStatus, updatedAt = System.currentTimeMillis()))
    }

    fun delete(task: Task) = viewModelScope.launch { repo.delete(task) }

    fun sync() = viewModelScope.launch { repo.sync() }

    class Factory(private val repo: TaskRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repo) as T
        }
    }
}
