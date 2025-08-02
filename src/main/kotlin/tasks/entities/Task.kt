package com.github.braiso_22.giorno.tasks.entities

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@ConsistentCopyVisibility
data class Task @OptIn(ExperimentalTime::class) private constructor(
    val id: TaskId,
    val userId: UserId,
    val number: Int,
    val title: String,
    val createdAt: Instant,
    val completedAt: Instant?,
) {

    companion object {
        @OptIn(ExperimentalTime::class)
        fun create(
            id: TaskId = TaskId.generate(),
            userId: UserId,
            title: String,
            number: Int,
            createdAt: Instant,
            completedAt: Instant? = null
        ): Task {
            val canonicalTitle = title.trim().lowercase()

            require(number >= 0) { "Task number must be non-negative" }
            require(title.isNotBlank()) { "Task title cannot be blank" }

            return Task(id, userId, number, canonicalTitle, createdAt, completedAt)
        }
    }
}
