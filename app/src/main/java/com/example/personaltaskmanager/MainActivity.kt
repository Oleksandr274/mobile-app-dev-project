package com.example.personaltaskmanager

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.personaltaskmanager.services.ShakeDetectionSensorService
import com.example.personaltaskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
    val intent = Intent(this, ShakeDetectionSensorService::class.java)
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            TaskManagerTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {

                    TaskManagerApp()
                    startService(intent)
                }
            }
        }
    }
}