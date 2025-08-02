package com.braiso_22.usecases

import com.braiso_22.entities.Task
import com.braiso_22.entities.TaskId
import com.braiso_22.errors.TaskAlreadyExistsException
import com.braiso_22.mappers.toAddResponse
import com.braiso_22.repositories.TaskRepository
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

interface AddTask {
    suspend operator fun invoke(command: AddTaskCommand): AddTaskResponse
}

@OptIn(ExperimentalTime::class)
fun AddTask(taskRepository: TaskRepository, clock: Clock): AddTask {
    return AddTaskUseCase(
        taskRepository = taskRepository,
        clock = clock
    )
}

internal class AddTaskUseCase @OptIn(ExperimentalTime::class) constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock
) : AddTask {
    @OptIn(ExperimentalTime::class)
    override suspend fun invoke(command: AddTaskCommand): AddTaskResponse {
        val lowerCasedTitle = command.title.trim().lowercase()
        val existingTask = taskRepository.findByTitleAndNumber(lowerCasedTitle, command.number)


        if (existingTask != null) {
            throw TaskAlreadyExistsException(lowerCasedTitle, command.number)
        }

        val newTask = Task.create(
            id = TaskId.generate(),
            title = lowerCasedTitle,
            number = command.number,
            createdAt = clock.now()
        )

        val savedTask = taskRepository.addTask(newTask)

        return savedTask.toAddResponse()
    }
}

data class AddTaskCommand(
    val title: String,
    val number: Int,
)

data class AddTaskResponse(
    val id: String,
    val number: Int,
    val title: String,
    val createdAt: String
)