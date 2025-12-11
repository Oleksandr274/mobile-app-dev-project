package com.example.personaltaskmanager.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.personaltaskmanager.data.Task
import com.example.personaltaskmanager.data.repository.ITasksRepository
import java.util.Date

/**
 * ViewModel to validate and insert tasks in the Room database.
 */
class TaskEntryViewModel(private val tasksRepository: ITasksRepository): ViewModel() {

    /**
     * Holds current item ui state
     */
    var taskUiState by mutableStateOf(TaskUiState())
        private set

    /**
     * Updates the [taskUiState] with the value provided in the argument. This method also triggers
     * a validation for input values.
     */
    fun updateUiState(taskDetails: TaskDetails) {
        taskUiState =
            TaskUiState(taskDetails = taskDetails, isEntryValid = validateInput(taskDetails))
    }

    /**
     *  Function to save Task details to the database
     */
    suspend fun saveTask() {
        if (validateInput()) {
            tasksRepository.insertTask(taskUiState.taskDetails.toTask())
        }
    }

    /**
     *  Private function to validate Task details
     */
    private fun validateInput(uiState: TaskDetails = taskUiState.taskDetails): Boolean {
        return with(uiState) {
            title.isNotBlank()
        }
    }

}

/**
 * Represents Ui State for a Task.
 */
data class TaskUiState(
    val taskDetails: TaskDetails = TaskDetails(),
    val isEntryValid: Boolean = false
)


data class TaskDetails(
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val priority: String = "Low",
    val isCompleted: Boolean = false,
    val createdAt: Long = Date().time
)

/**
 * Extension function to convert [TaskDetails] to [Task]
 */
fun TaskDetails.toTask(): Task = Task(
    id = id,
    title = title,
    description = description,
    priority = priority,
    isCompleted = isCompleted,
    createdAt = createdAt
)

/**
 * Extension function to convert [Task] to [TaskDetails]
 */
fun Task.toTaskDetails(): TaskDetails = TaskDetails(
    id = id,
    title = title,
    description = description,
    priority = priority,
    isCompleted = isCompleted,
    createdAt = createdAt
)

/**
 * Extension function to convert [Task] to [TaskUiState]
 */
fun Task.toTaskUiState(isEntryValid: Boolean = false): TaskUiState = TaskUiState(
    taskDetails = this.toTaskDetails(),
    isEntryValid = isEntryValid
)