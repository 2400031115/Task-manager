package com.example.todoapp.repository

import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDao
import com.example.todoapp.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TaskRepository(private val dao: TaskDao, private val api: ApiService) {

    fun getAll() = dao.getAll()

    suspend fun add(title: String) {
        val t = Task(title = title)
        dao.insert(t)
        // fire-and-forget remote create
        try {
            withContext(Dispatchers.IO) { api.createTask(t) }
        } catch (_: Exception) { }
    }

    suspend fun update(task: Task) {
        dao.update(task)
        try { withContext(Dispatchers.IO) { api.updateTask(task.id, task) } } catch (_: Exception) {}
    }

    suspend fun delete(task: Task) {
        dao.delete(task)
        try { withContext(Dispatchers.IO) { api.deleteTask(task.id) } } catch (_: Exception) {}
    }

    // Simple one-way sync: fetch remote and upsert locally
    suspend fun sync() {
        try {
            val resp = withContext(Dispatchers.IO) { api.getTasks() }
            val body = resp.body() ?: return
            body.forEach { dao.insert(it) }
        } catch (_: Exception) { }
    }
}
