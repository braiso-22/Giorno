package com.github.braiso_22.giorno.tasks.usecases

import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.repositories.TaskRepository

interface DeleteTask {
    suspend operator fun invoke(taskId: TaskId): Boolean
}

fun DeleteTask(
    repository: TaskRepository
): DeleteTask {
    return DeleteTaskUseCase(
        taskRepository = repository
    )
}

internal class DeleteTaskUseCase(
    private val taskRepository: TaskRepository
) : DeleteTask {
    override suspend fun invoke(taskId: TaskId): Boolean {
        return taskRepository.deleteTask(taskId)
    }
}