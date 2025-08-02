import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.entities.UserId
import com.github.braiso_22.giorno.tasks.repositories.InMemoryTaskRepository
import com.github.braiso_22.giorno.tasks.usecases.UpdateTask
import com.github.braiso_22.giorno.tasks.usecases.UpdateTaskCommand
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class TestUpdateTask {

    @OptIn(ExperimentalTime::class)
    private val fixedClock = FixedClock(Instant.parse("2024-01-01T10:00:00Z"))
    private lateinit var taskRepository: InMemoryTaskRepository
    private lateinit var updateTaskUseCase: UpdateTask
    private var existingTaskId: TaskId = TaskId.generate()
    private var userId: UserId = UserId.generate()

    @OptIn(ExperimentalTime::class)
    @BeforeEach
    fun setUp() = runTest {
        taskRepository = InMemoryTaskRepository()
        updateTaskUseCase = UpdateTask(
            taskRepository = taskRepository,
            clock = fixedClock
        )
        
        userId = UserId.generate()
        val existingTask = Task.create(
            userId = userId,
            title = "Existing Task",
            number = 101,
            createdAt = Instant.parse("2023-12-31T10:00:00Z")
        )
        taskRepository.addTask(existingTask)
        existingTaskId = existingTask.id
    }

    @Test
    fun `invoke should throw when task does not exist`() = runTest {
        // Arrange
        val nonExistentTaskId = TaskId.generate()
        val command = UpdateTaskCommand(
            taskId = nonExistentTaskId.toString(),
            title = "Updated Title"
        )

        // Act & Assert
        val exception = assertThrows<IllegalArgumentException> {
            updateTaskUseCase(command)
        }
        assertTrue(exception.message?.contains("not found") == true)
    }

    @Test
    fun `invoke should update task title`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            title = "Updated Title"
        )

        // Act
        val response = updateTaskUseCase(command)

        // Assert
        assertEquals("updated title", response.title)
        assertEquals(101, response.number)
        assertNull(response.completedAt)

        val updatedTask = taskRepository.findById(existingTaskId)
        assertNotNull(updatedTask)
        assertEquals("updated title", updatedTask?.title)
    }

    @Test
    fun `invoke should update task number`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            number = 202
        )

        // Act
        val response = updateTaskUseCase(command)

        // Assert
        assertEquals("existing task", response.title)
        assertEquals(202, response.number)

        val updatedTask = taskRepository.findById(existingTaskId)
        assertNotNull(updatedTask)
        assertEquals(202, updatedTask?.number)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should mark task as completed`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            completed = true
        )

        // Act
        val response = updateTaskUseCase(command)

        // Assert
        assertEquals("2024-01-01T10:00:00Z", response.completedAt)

        val updatedTask = taskRepository.findById(existingTaskId)
        assertNotNull(updatedTask)
        assertNotNull(updatedTask?.completedAt)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should mark task as not completed`() = runTest {
        // Arrange
        // First mark as completed
        updateTaskUseCase(UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            completed = true
        ))
        
        // Then mark as not completed
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            completed = false
        )

        // Act
        val response = updateTaskUseCase(command)

        // Assert
        assertNull(response.completedAt)

        val updatedTask = taskRepository.findById(existingTaskId)
        assertNotNull(updatedTask)
        assertNull(updatedTask?.completedAt)
    }

    @Test
    fun `invoke should throw when updating with blank title`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            title = "   "
        )

        // Act & Assert
        val exception = assertThrows<IllegalArgumentException> {
            updateTaskUseCase(command)
        }
        assertEquals("Task title cannot be blank", exception.message)
    }

    @Test
    fun `invoke should throw when updating with negative number`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            number = -1
        )

        // Act & Assert
        val exception = assertThrows<IllegalArgumentException> {
            updateTaskUseCase(command)
        }
        assertEquals("Task number must be non-negative", exception.message)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should update multiple fields at once`() = runTest {
        // Arrange
        val command = UpdateTaskCommand(
            taskId = existingTaskId.toString(),
            title = "Multiple Updates",
            number = 303,
            completed = true
        )

        // Act
        val response = updateTaskUseCase(command)

        // Assert
        assertEquals("multiple updates", response.title)
        assertEquals(303, response.number)
        assertEquals("2024-01-01T10:00:00Z", response.completedAt)

        val updatedTask = taskRepository.findById(existingTaskId)
        assertNotNull(updatedTask)
        assertEquals("multiple updates", updatedTask?.title)
        assertEquals(303, updatedTask?.number)
        assertNotNull(updatedTask?.completedAt)
    }
}