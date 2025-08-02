package com.github.braiso_22.giorno.tasks.mappers

import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.usecases.AddTaskResponse
import com.github.braiso_22.giorno.tasks.usecases.GetTasksResponse
import com.github.braiso_22.giorno.tasks.usecases.UpdateTaskResponse
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
internal fun Task.toAddResponse(): AddTaskResponse {
    return AddTaskResponse(
        id = this.id.toString(),
        number = this.number,
        title = this.title,
        createdAt = this.createdAt.toString()
    )
}

@OptIn(ExperimentalTime::class)
internal fun Task.toGetTasksResponse(): GetTasksResponse {
    return GetTasksResponse(
        id = this.id.toString(),
        userId = this.userId.toString(),
        number = this.number,
        title = this.title,
        createdAt = this.createdAt.toString(),
        completedAt = this.completedAt?.toString()
    )
}

@OptIn(ExperimentalTime::class)
internal fun Task.toUpdateResponse(): UpdateTaskResponse {
    return UpdateTaskResponse(
        id = this.id.toString(),
        number = this.number,
        title = this.title,
        createdAt = this.createdAt.toString(),
        completedAt = this.completedAt?.toString()
    )
}