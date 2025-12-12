package com.example.personaltaskmanager.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.personaltaskmanager.data.repository.ITasksRepository
import com.example.personaltaskmanager.ui.TaskDetailsDestination
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel to retrieve, update and delete a task from the Room database.
 */
class TaskDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val taskRepository: ITasksRepository
) : ViewModel() {
    private val taskId: Long = checkNotNull(savedStateHandle[TaskDetailsDestination.taskIdArg])
    val uiState: StateFlow<TaskDetailsUiState> =
        taskRepository.getTaskStream(taskId)
            .filterNotNull()
            .map {
                TaskDetailsUiState(taskDetails = it.toTaskDetails())
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = TaskDetailsUiState()
            )


    suspend fun deleteTask() {
        taskRepository.deleteTask(uiState.value.taskDetails.toTask())
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

/**
 * UI state for TaskDetailsScreen
 */
data class TaskDetailsUiState(
    val taskDetails: TaskDetails = TaskDetails()
)