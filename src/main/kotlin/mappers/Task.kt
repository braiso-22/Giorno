package com.braiso_22.mappers

import com.braiso_22.entities.Task
import com.braiso_22.usecases.AddTaskResponse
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