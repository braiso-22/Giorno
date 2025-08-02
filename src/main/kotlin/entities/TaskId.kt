package com.braiso_22.entities

import java.util.*

@JvmInline
value class TaskId(private val value: UUID) {
    constructor(id: String) : this(
        try {
            UUID.fromString(id)
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid Task ID format: '$id'", e)
        }
    )

    companion object {
        fun generate(): TaskId = TaskId(UUID.randomUUID())
        fun fromString(id: String): TaskId = TaskId(id)
    }

    override fun toString(): String = value.toString()
}