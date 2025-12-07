package com.example.personaltaskmanager.repository

import androidx.lifecycle.LiveData
import com.example.personaltaskmanager.data.Task
import com.example.personaltaskmanager.data.TaskDao

class TaskRepository (private val taskDao: TaskDao) {
    val allTasks: LiveData<List<Task>> = taskDao.getAllTasks()

    suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task) {
        return taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        return taskDao.deleteTask(task)
    }

    suspend fun getTaskById(taskId: Long): Task {
        return taskDao.getTaskById(taskId)
    }


}