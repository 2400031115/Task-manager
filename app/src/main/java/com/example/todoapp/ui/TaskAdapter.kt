package com.example.todoapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.data.Task

class TaskAdapter(private val onAction: (Task, Action) -> Unit) :
    ListAdapter<Task, TaskAdapter.VH>(DIFF) {

    enum class Action { Toggle, Delete }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val t = getItem(position)
        holder.title.text = t.title
        holder.status.text = t.status
        holder.toggle.setOnClickListener { onAction(t, Action.Toggle) }
        holder.delete.setOnClickListener { onAction(t, Action.Delete) }
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.tvTitle)
        val status: TextView = v.findViewById(R.id.tvStatus)
        val toggle: ImageButton = v.findViewById(R.id.btnToggle)
        val delete: ImageButton = v.findViewById(R.id.btnDelete)
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Task>() {
            override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
        }
    }
}
