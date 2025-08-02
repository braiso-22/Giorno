package com.braiso_22.errors

class TaskAlreadyExistsException(
    title: String,
    number: Int
) : Exception(
    "Task with title '$title' and number '$number' already exists."
)