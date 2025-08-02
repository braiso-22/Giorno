package com.github.braiso_22.giorno.tasks.errors

class TaskAlreadyExistsException(
    title: String,
    number: Int
) : Exception(
    "Task with title '$title' and number '$number' already exists."
)