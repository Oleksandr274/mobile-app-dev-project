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
/*
    @Composable
    fun TaskManagerScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
        ) {
            // Header
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2196F3)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = CardDefaults.outlinedShape // This implies 0dp corner radius
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(
                        text = "Task Manager",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Manage your tasks efficiently",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Add Task Button
            Button(
                onClick = { /* Handle add task click */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
                shape = CardDefaults.shape, // Equivalent to a rounded corner for MaterialButton
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp) // Reset elevation for backgroundTint effect
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_add_circle_24),
                    contentDescription = "Add Task",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp) // Adjust icon size as needed
                )
                Text(
                    text = "Add New Task",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp) // Spacing between icon and text
                )
            }

            // Tasks List (represented by LazyColumn)
            // In a real app, populate this with actual task data.
            // For demonstration, it's an empty LazyColumn
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // layout_weight="1"
                    .padding(8.dp)
            ) {
                // Task items would go here
            }

            // Empty State (Visibility is handled programmatically in Compose)
            // This composable would be conditionally displayed based on whether tasks exist.
            // For this conversion, we're including it as if it were visible.
            // You would typically use an 'if' statement, e.g., if (tasks.isEmpty()) { EmptyState() }
            EmptyState()
        }
    }

    @Composable
    fun EmptyState() {
        Column(
            modifier = Modifier
                .fillMaxWidth()
//            .weight(1f) // layout_weight="1"
                .background(Color.Transparent), // No background needed if main column has it
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Assuming you have an SVG or drawable for ic_menu_agenda, otherwise use a built-in icon
            Icon(
                painter = painterResource(R.drawable.rounded_article_24),// Using a generic book icon as a placeholder for ic_menu_agenda
                contentDescription = "No tasks",
                modifier = Modifier.size(120.dp),
                tint = Color(0xFFCCCCCC)
            )

            Text(
                text = "No tasks yet",
                fontSize = 18.sp,
                color = Color(0xFF666666),
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Tap the button above to add your first task",
                fontSize = 14.sp,
                color = Color(0xFF999999),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

 */
    }
}