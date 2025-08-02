package com.github.braiso_22.giorno.tasks.usecases

import com.github.braiso_22.giorno.tasks.entities.UserId
import com.github.braiso_22.giorno.tasks.mappers.toGetTasksResponse
import com.github.braiso_22.giorno.tasks.repositories.TaskRepository
import kotlin.time.ExperimentalTime

interface GetTasks {
    suspend operator fun invoke(userId: UserId): List<GetTasksResponse>
}

@OptIn(ExperimentalTime::class)
fun GetTasks(taskRepository: TaskRepository): GetTasks {
    return GetTasksUseCase(taskRepository)
}

internal class GetTasksUseCase(
    private val taskRepository: TaskRepository
) : GetTasks {
    override suspend operator fun invoke(userId: UserId): List<GetTasksResponse> {
        val tasks = taskRepository.getTasksByUserId(userId)
        return tasks.map { it.toGetTasksResponse() }
    }
}

data class GetTasksResponse(
    val id: String,
    val userId: String,
    val number: Int,
    val title: String,
    val createdAt: String,
    val completedAt: String?
)
