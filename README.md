# Giorno

A task management library.

## Building the Library

To build the library JAR files, run:

```bash
./gradlew build
```

This will generate the following JAR files in the `build/libs` directory:
- `Giorno-X.X-X.jar` - The main library JAR

## Publishing to Maven Local

To publish the library to your local Maven repository for testing, run:

```bash
./gradlew publishToMavenLocal
```

## Using the Library

### Gradle

Add the following to your project's `build.gradle`:

```groovy
repositories {
    mavenLocal() // If using publishToMavenLocal
    // or your repository where the library is published
}

dependencies {
    implementation 'com.github.braiso-22:Giorno:1.0-0'
}
```

## Library Usage

The Giorno library provides task management functionality. Here's a basic example of how to use it:

```kotlin
import com.braiso_22.giorno.usecases.AddTask
import com.braiso_22.giorno.repositories.TaskRepository
import com.braiso_22.giorno.entities.Task

// Initialize repository
val taskRepository = TaskRepository()

// Create AddTask use case
val addTask = AddTask(taskRepository)

// Add a task
val task = Task(/* task parameters */)
addTask.execute(task)
```

For more detailed usage examples, refer to the source code and tests.