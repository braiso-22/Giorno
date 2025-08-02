import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.errors.TaskAlreadyExistsException
import com.github.braiso_22.giorno.tasks.repositories.InMemoryTaskRepository
import com.github.braiso_22.giorno.tasks.usecases.AddTask
import com.github.braiso_22.giorno.tasks.usecases.AddTaskCommand
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.time.ExperimentalTime
import kotlin.time.Instant


class TestAddTask {

    @OptIn(ExperimentalTime::class)
    private val fixedClock = FixedClock(Instant.parse("2024-01-01T10:00:00Z"))
    private lateinit var taskRepository: InMemoryTaskRepository
    private lateinit var addTaskUseCase: AddTask

    @OptIn(ExperimentalTime::class)
    @BeforeEach
    fun setUp() {
        taskRepository = InMemoryTaskRepository()
        addTaskUseCase = AddTask(
            taskRepository = taskRepository,
            clock = fixedClock
        )
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `when task has no title it throws`() {
        val exception = assertThrows<IllegalArgumentException> {
            Task.create(
                number = 10,
                title = "",
                createdAt = fixedClock.now()
            )
        }
        assertEquals("Task title cannot be blank", exception.message)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `when task has bad number it throws`() {
        val exception = assertThrows<IllegalArgumentException> {
            Task.create(
                number = -1,
                title = "test the task",
                createdAt = fixedClock.now()
            )
        }
        assertEquals("Task number must be non-negative", exception.message)
    }

    @Test
    fun `invoke should add a new task to the repository and return correct response`() = runTest {
        // Arrange
        val command = AddTaskCommand(
            title = "A brand new task",
            number = 42,
        )

        // Act
        val response = addTaskUseCase(command)

        // Assert
        assertNotNull(response.id)
        assertEquals("a brand new task", response.title)
        assertEquals(42, response.number)
        assertEquals("2024-01-01T10:00:00Z", response.createdAt)

        val savedTask = taskRepository.findById(TaskId.fromString(response.id))
        assertNotNull(savedTask)
        assertEquals("a brand new task", savedTask?.title)
        assertEquals(42, savedTask?.number)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should throw when a task with the same title and number already exists`() = runTest {
        // Arrange
        val existingTask = Task.create(
            id = TaskId.generate(),
            title = "Existing Task",
            number = 101,
            createdAt = fixedClock.now()
        )
        taskRepository.addTask(existingTask)

        val commandWithConflict = AddTaskCommand(
            title = "Existing Task",
            number = 101
        )

        // Act & Assert
        assertThrows<TaskAlreadyExistsException> {
            addTaskUseCase(commandWithConflict)
        }

        val tasksInRepo = taskRepository.getAllTasks()
        assertEquals(1, tasksInRepo.size, "No new task should have been added")
    }

    @Test
    fun `invoke should consider tasks with different casing as same tasks`() = runTest {
        // Arrange
        val command1 = AddTaskCommand(title = "Case Test", number = 1)
        addTaskUseCase(command1)

        val command2 = AddTaskCommand(title = "case test", number = 1)

        // Act & Assert
        // Verificamos que NO lanza una excepción, demostrando que son considerados diferentes.
        assertThrows<TaskAlreadyExistsException> {
            addTaskUseCase(command2)
        }

        assertEquals(1, taskRepository.getAllTasks().size)
    }
}