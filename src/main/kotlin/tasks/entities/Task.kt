package com.github.braiso_22.giorno.tasks.entities

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@ConsistentCopyVisibility
data class Task @OptIn(ExperimentalTime::class) private constructor(
    val id: TaskId,
    val number: Int,
    val title: String,
    val createdAt: Instant,
) {

    companion object {
        @OptIn(ExperimentalTime::class)
        fun create(
            id: TaskId = TaskId.generate(),
            title: String,
            number: Int,
            createdAt: Instant
        ): Task {
            val canonicalTitle = title.trim().lowercase()

            require(number >= 0) { "Task number must be non-negative" }
            require(title.isNotBlank()) { "Task title cannot be blank" }

            return Task(id, number, canonicalTitle, createdAt)
        }
    }
}
