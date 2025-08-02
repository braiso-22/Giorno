import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.UserId
import com.github.braiso_22.giorno.tasks.repositories.InMemoryTaskRepository
import com.github.braiso_22.giorno.tasks.usecases.GetTasks
import com.github.braiso_22.giorno.tasks.usecases.GetTasksResponse
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class TestGetTasks {

    @OptIn(ExperimentalTime::class)
    private val fixedClock = FixedClock(Instant.parse("2024-01-01T10:00:00Z"))
    private lateinit var taskRepository: InMemoryTaskRepository
    private lateinit var getTasksUseCase: GetTasks

    @BeforeEach
    fun setUp() {
        taskRepository = InMemoryTaskRepository()
        getTasksUseCase = GetTasks(taskRepository)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should return empty list when no tasks exist for the user`() = runTest {
        // Arrange
        val userId = UserId.generate()
        
        // Act
        val result = getTasksUseCase(userId)

        // Assert
        assertEquals(0, result.size, "Should return empty list when no tasks exist for the user")
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should return only tasks for the specified user`() = runTest {
        // Arrange
        val userId1 = UserId.generate()
        val userId2 = UserId.generate()
        
        val task1 = Task.create(
            userId = userId1,
            title = "First Task",
            number = 1,
            createdAt = fixedClock.now()
        )
        
        val task2 = Task.create(
            userId = userId1,
            title = "Second Task",
            number = 2,
            createdAt = fixedClock.now()
        )
        
        val task3 = Task.create(
            userId = userId2,
            title = "Third Task",
            number = 1,
            createdAt = fixedClock.now()
        )
        
        taskRepository.addTask(task1)
        taskRepository.addTask(task2)
        taskRepository.addTask(task3)

        // Act - Get tasks for userId1
        val result = getTasksUseCase(userId1)

        // Assert
        assertEquals(2, result.size, "Should return only tasks for the specified user")
        
        // Verify each task is properly mapped to a response
        val userId1TaskIds = setOf(task1.id.toString(), task2.id.toString())
        val resultIds = result.map { it.id }.toSet()
        assertEquals(userId1TaskIds, resultIds, "Response should contain only tasks for userId1")
        
        // Verify one specific task's mapping
        val firstTaskResponse = result.find { it.id == task1.id.toString() }
        assertTrue(firstTaskResponse != null, "First task should be in the response")
        firstTaskResponse?.let {
            assertEquals(task1.userId.toString(), it.userId)
            assertEquals(task1.number, it.number)
            assertEquals(task1.title, it.title)
            assertEquals(task1.createdAt.toString(), it.createdAt)
            assertEquals(task1.completedAt?.toString(), it.completedAt)
        }
        
        // Act - Get tasks for userId2
        val result2 = getTasksUseCase(userId2)
        
        // Assert
        assertEquals(1, result2.size, "Should return only tasks for the specified user")
        assertEquals(task3.id.toString(), result2[0].id, "Should return the correct task for userId2")
    }
}