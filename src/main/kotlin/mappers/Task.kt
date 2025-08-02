package com.github.braiso_22.giorno.mappers

import com.github.braiso_22.giorno.entities.Task
import com.github.braiso_22.giorno.usecases.AddTaskResponse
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