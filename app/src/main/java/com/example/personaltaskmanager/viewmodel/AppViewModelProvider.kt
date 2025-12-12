package com.example.personaltaskmanager.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.personaltaskmanager.TaskManagerApplication

/**
 * Provides Factory to create instance of ViewModel for the entire TaskManager app
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        // Initializer for HomeViewModel
        initializer {
            HomeViewModel(taskManagerApplication().container.tasksRepository)
        }

        // Initializer for TaskDetailsViewModel
        initializer {
            TaskDetailsViewModel(
                this.createSavedStateHandle(),
                taskManagerApplication().container.tasksRepository
            )
        }

        // Initializer for TaskEntryViewModel
        initializer {
            TaskEntryViewModel(
                taskManagerApplication().container.tasksRepository
            )
        }

        // Initializer for ItemEditViewModel
        initializer {
            TaskEditViewModel(
                this.createSavedStateHandle(),
                taskManagerApplication().container.tasksRepository
            )
        }
    }
}

/**
 * Extension function to queries for [Application] object and returns an instance of
 * [TaskManagerApplication].
 */
fun CreationExtras.taskManagerApplication(): TaskManagerApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as TaskManagerApplication)