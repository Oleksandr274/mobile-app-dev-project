package com.example.personaltaskmanager

import android.app.Application
import com.example.personaltaskmanager.data.AppContainer
import com.example.personaltaskmanager.data.AppDataContainer

class TaskManagerApplication: Application() {

    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }

}