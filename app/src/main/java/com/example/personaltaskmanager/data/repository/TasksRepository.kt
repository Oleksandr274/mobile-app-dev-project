package com.example.personaltaskmanager.data.repository

import com.example.personaltaskmanager.data.Task
import com.example.personaltaskmanager.data.TaskDao
import kotlinx.coroutines.flow.Flow

class TasksRepository (private val taskDao: TaskDao): ITasksRepository {
    override fun getAllTasksStream(): Flow<List<Task>> = taskDao.getAllTasks()

    override fun getTaskStream(id: Long): Flow<Task?> = taskDao.getTask(id)

    override suspend fun insertTask(task: Task) = taskDao.insert(task)

    override suspend fun deleteTask(task: Task) = taskDao.delete(task)

    override suspend fun updateTask(task: Task) = taskDao.update(task)

}