package com.github.braiso_22.giorno.tasks.repositories

import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.entities.UserId

interface TaskRepository {
    suspend fun addTask(task: Task): Task
    suspend fun findByTitleAndNumber(title: String, number: Int, userId: UserId): Task?
    suspend fun findById(id: TaskId): Task?
    suspend fun getAllTasks(): List<Task>
    suspend fun getTasksByUserId(userId: UserId): List<Task>
    suspend fun deleteTask(id: TaskId): Boolean
}

internal class InMemoryTaskRepository : TaskRepository {
    private val tasks = mutableMapOf<String, Task>()

    override suspend fun addTask(task: Task): Task {
        tasks[task.id.toString()] = task
        return task
    }

    override suspend fun findByTitleAndNumber(title: String, number: Int, userId: UserId): Task? {
        return tasks.values.find { it.title == title && it.number == number && it.userId == userId }
    }

    override suspend fun findById(id: TaskId): Task? {
        return tasks[id.toString()]
    }

    override suspend fun getAllTasks(): List<Task> {
        return tasks.values.toList()
    }

    override suspend fun getTasksByUserId(userId: UserId): List<Task> {
        return tasks.values.filter { it.userId == userId }
    }

    override suspend fun deleteTask(id: TaskId): Boolean {
        return tasks.remove(id.toString()) != null
    }
}