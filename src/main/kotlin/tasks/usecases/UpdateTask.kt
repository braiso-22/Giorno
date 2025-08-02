package com.github.braiso_22.giorno.tasks.usecases

import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.mappers.toUpdateResponse
import com.github.braiso_22.giorno.tasks.repositories.TaskRepository
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

interface UpdateTask {
    suspend operator fun invoke(command: UpdateTaskCommand): UpdateTaskResponse
}

@OptIn(ExperimentalTime::class)
fun UpdateTask(taskRepository: TaskRepository, clock: Clock): UpdateTask {
    return UpdateTaskUseCase(
        taskRepository = taskRepository,
        clock = clock
    )
}

internal class UpdateTaskUseCase @OptIn(ExperimentalTime::class) constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock
) : UpdateTask {
    @OptIn(ExperimentalTime::class)
    override suspend fun invoke(command: UpdateTaskCommand): UpdateTaskResponse {
        val taskId = TaskId.fromString(command.taskId)
        val existingTask = taskRepository.findById(taskId)
            ?: throw IllegalArgumentException("Task with id ${command.taskId} not found")

        val updatedTitle = command.title?.trim()?.lowercase() ?: existingTask.title
        if (updatedTitle.isBlank()) {
            throw IllegalArgumentException("Task title cannot be blank")
        }
        
        val updatedNumber = command.number ?: existingTask.number
        if (updatedNumber < 0) {
            throw IllegalArgumentException("Task number must be non-negative")
        }
        
        val updatedCompletedAt = when (command.completed) {
            true if existingTask.completedAt == null -> clock.now()
            false -> null
            else -> existingTask.completedAt
        }

        val updatedTask = Task.create(
            id = existingTask.id,
            userId = existingTask.userId,
            title = updatedTitle,
            number = updatedNumber,
            createdAt = existingTask.createdAt,
            completedAt = updatedCompletedAt
        )

        val savedTask = taskRepository.addTask(updatedTask)

        return savedTask.toUpdateResponse()
    }
}

data class UpdateTaskCommand(
    val taskId: String,
    val title: String? = null,
    val number: Int? = null,
    val completed: Boolean? = null
)

data class UpdateTaskResponse(
    val id: String,
    val number: Int,
    val title: String,
    val createdAt: String,
    val completedAt: String?
)