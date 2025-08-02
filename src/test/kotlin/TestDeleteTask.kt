import com.github.braiso_22.giorno.tasks.entities.Task
import com.github.braiso_22.giorno.tasks.entities.TaskId
import com.github.braiso_22.giorno.tasks.entities.UserId
import com.github.braiso_22.giorno.tasks.repositories.InMemoryTaskRepository
import com.github.braiso_22.giorno.tasks.usecases.DeleteTask
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class TestDeleteTask {

    @OptIn(ExperimentalTime::class)
    private val fixedClock = FixedClock(Instant.parse("2024-01-01T10:00:00Z"))
    private lateinit var taskRepository: InMemoryTaskRepository
    private lateinit var deleteTaskUseCase: DeleteTask

    @BeforeEach
    fun setUp() {
        taskRepository = InMemoryTaskRepository()
        deleteTaskUseCase = DeleteTask(taskRepository)
    }

    @OptIn(ExperimentalTime::class)
    @Test
    fun `invoke should delete an existing task and return true`() = runTest {
        // Arrange
        val userId = UserId.generate()
        val task = Task.create(
            userId = userId,
            title = "Task to delete",
            number = 1,
            createdAt = fixedClock.now()
        )
        taskRepository.addTask(task)
        
        // Act
        val result = deleteTaskUseCase(task.id)
        
        // Assert
        assertTrue(result, "Should return true when task is successfully deleted")
        assertNull(taskRepository.findById(task.id), "Task should be removed from repository")
    }

    @Test
    fun `invoke should return false when trying to delete a non-existent task`() = runTest {
        // Arrange
        val nonExistentTaskId = TaskId.generate()
        
        // Act
        val result = deleteTaskUseCase(nonExistentTaskId)
        
        // Assert
        assertFalse(result, "Should return false when task does not exist")
    }
}