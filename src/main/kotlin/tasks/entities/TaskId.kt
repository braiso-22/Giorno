package com.github.braiso_22.giorno.tasks.entities
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@JvmInline
value class TaskId @OptIn(ExperimentalUuidApi::class) constructor(private val value: Uuid) {
    @OptIn(ExperimentalUuidApi::class)
    constructor(id: String) : this(
        try {
            Uuid.parse(id)
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid Task ID format: '$id'", e)
        }
    )

    companion object {
        @OptIn(ExperimentalUuidApi::class)
        fun generate(): TaskId = TaskId(Uuid.random())
        fun fromString(id: String): TaskId = TaskId(id)
    }

    @OptIn(ExperimentalUuidApi::class)
    override fun toString(): String = value.toString()
}