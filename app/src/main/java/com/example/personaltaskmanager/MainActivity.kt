package com.example.personaltaskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.personaltaskmanager.data.Task
import com.example.personaltaskmanager.data.TaskDatabase
import com.example.personaltaskmanager.databinding.ActivityMainBinding
import com.example.personaltaskmanager.databinding.DialogTaskFormBinding
import com.example.personaltaskmanager.data.repository.TasksRepository
import com.example.personaltaskmanager.ui.adapter.TaskAdapter
import com.example.personaltaskmanager.viewmodel.TaskViewModel
import com.example.personaltaskmanager.viewmodel.TaskViewModelFactory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personaltaskmanager.ui.TaskDetailsScreen
import com.example.personaltaskmanager.ui.TaskEditScreen

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter
    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
            ) {
                TaskEditScreen(
                    onNavigateUp = {},
                    navigateBack = { }
                )
            }
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        setupViewModel()
//        setupRecyclerView()
//        setupClickListeners()
//        observeTasks()
        }

//    private fun setupViewModel(){
//        val database = TaskDatabase.getDatabase(this)
//        val repository = TasksRepository(database.taskDao())
//
//        val viewModelFactory = TaskViewModelFactory(repository)
//        viewModel = ViewModelProvider(this, viewModelFactory)[TaskViewModel::class.java]
//    }
//
//    private fun setupRecyclerView(){
//        adapter = TaskAdapter(
//            onItemClick = {task ->
//                showTaskDialog(task)
//            },
//            onLongItemClick = {task ->
//                showDeleteConfirmation(task)
//                //viewModel.deleteTask(task)
//            }
//        )
//
//        binding.rvTasks.layoutManager = LinearLayoutManager(this)
//        binding.rvTasks.adapter = adapter
//    }
//
//    private fun showDeleteConfirmation(task: Task){
//        AlertDialog.Builder(this)
//            .setTitle("Delete Task")
//            .setMessage("Are you sure you want to delete '${task.title}'?")
//            .setPositiveButton("Delete"){_,_->
//                viewModel.deleteTask(task)
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//
//    }

//    private fun observeTasks(){
//        viewModel.allTasks.observe(this){tasks ->
//            adapter.updateTasks(tasks)
//            if(tasks.isEmpty()){
//                binding.rvTasks.visibility = View.GONE
//                binding.emptyState.visibility = View.VISIBLE
//            }else{
//                binding.emptyState.visibility = View.GONE
//                binding.rvTasks.visibility = View.VISIBLE
//            }
//        }
//    }

//    private fun setupClickListeners(){
//        binding.btnAddTask.setOnClickListener {
//            showTaskDialog()
//        }
//    }
//
//    private fun showTaskDialog(existingTask: Task? = null){
//        val dialogBinding = DialogTaskFormBinding.inflate(layoutInflater)
//        val dialog = AlertDialog.Builder(this)
//            .setView(dialogBinding.root)
//            .create()
//
//        existingTask?.let { task ->
//            dialogBinding.etTitle.setText(task.title)
//            dialogBinding.etDescription.setText(task.description)
//            dialogBinding.cbCompleted.isChecked = task.isCompleted
//
//            when(task.priority){
//                0 -> dialogBinding.rbLow.isChecked = true
//                1 -> dialogBinding.rbMedium.isChecked = true
//                2 -> dialogBinding.rbHigh.isChecked = true
//            }
//
//            dialogBinding.btnSave.text = "Update"
//        }
//
//        dialogBinding.btnCancel.setOnClickListener {
//          dialog.dismiss()
//        }
//        dialogBinding.btnSave.setOnClickListener {
//            val title = dialogBinding.etTitle.text.toString().trim()
//            val description = dialogBinding.etDescription.text.toString().trim()
//            if(title.isEmpty()){
//                dialogBinding.etTitle.error = "Title is required"
//                return@setOnClickListener
//            }
//            val priority = when(dialogBinding.rgPriority.checkedRadioButtonId){
//                R.id.rbLow -> 0
//                R.id.rbMedium -> 1
//                R.id.rbHigh -> 2
//                else -> 0
//            }
//
//            val isCompleted = dialogBinding.cbCompleted.isChecked
//
//            val task = existingTask?.copy(
//                title = title,
//                description = description,
//                priority = priority,
//                isCompleted = isCompleted
//            ) ?: Task(
//                title = title,
//                description = description,
//                priority = priority,
//                isCompleted = isCompleted
//            )
//
//            if(existingTask != null){
//                viewModel.updateTask(task)
//
//            }else{
//                viewModel.insertTask(task)
//            }
//
//            dialog.dismiss()
//        }
//        dialog.show()
//    }

    }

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
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PreviewTaskManagerScreen() {
//    TaskManagerScreen()
//}