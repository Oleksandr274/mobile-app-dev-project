package com.example.personaltaskmanager.data

import android.content.Context
import com.example.personaltaskmanager.data.repository.ITasksRepository
import com.example.personaltaskmanager.data.repository.TasksRepository

/**
 * App container for Dependency injection.
 */
interface AppContainer {
    val tasksRepository: ITasksRepository
}

/**
 * [AppContainer] implementation that provides instance of [TasksRepository]
 */
class AppDataContainer(private val context: Context) : AppContainer {
    /**
     * Implementation for [ITasksRepository]
     */
    override val tasksRepository: ITasksRepository by lazy {
        TasksRepository(TaskDatabase.getDatabase(context).taskDao())
    }
}
