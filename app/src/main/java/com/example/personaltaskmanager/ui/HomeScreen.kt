package com.example.personaltaskmanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personaltaskmanager.R
import com.example.personaltaskmanager.TaskManagerTopAppBar
import com.example.personaltaskmanager.data.Task
import com.example.personaltaskmanager.ui.navigation.NavigationDestination

object HomeDestination : NavigationDestination {
    override val route = "home"
    override val titleRes = R.string.app_name
}

/**
 * Entry route for Home screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigateToTaskEntry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold (
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TaskManagerTopAppBar(
                title = stringResource(HomeDestination.titleRes),
                canNavigateBack = false,
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToTaskEntry,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large))
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.task_entry_title)
                )
            }
        },
    ) { innerPadding ->
        HomeBody(
            taskList = listOf(
                Task(1,"the title","description is here", 0, false),
                Task(2,"the title2","description2 is here2", 2,true),
                Task(3,"the title3","description2 is here3",2, false)

            ),
            onItemClick = { } ,
            modifier = modifier.fillMaxSize(),
            contentPadding = innerPadding,
        )
    }

}

@Composable
private fun HomeBody(
    taskList: List<Task>,
    onItemClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // Header
//        Card(
//            modifier = Modifier
//                .fillMaxWidth()
//                .wrapContentHeight(),
//            colors = CardDefaults.cardColors(containerColor = Color(0xFF2196F3)),
//            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//            shape = CardDefaults.outlinedShape
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(20.dp)
//            ) {
//                Text(
//                    text = "Task Manager",
//                    color = Color.White,
//                    fontSize = 28.sp,
//                    fontWeight = FontWeight.Bold
//                )
//                Text(
//                    text = "Manage your tasks efficiently",
//                    color = Color.White,
//                    fontSize = 14.sp,
//                    modifier = Modifier.padding(top = 4.dp)
//                )
//            }
//        }

        // Add Task Button
//        Button(
//            onClick = { /* Handle add task click */ },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(all = 16.dp),
//            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
//            shape = CardDefaults.shape, // Equivalent to a rounded corner for MaterialButton
//            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp) // Reset elevation for backgroundTint effect
//        ) {
//            Icon(
//                painter =  painterResource(R.drawable.baseline_add_circle_24),
//                contentDescription = "Add Task",
//                tint = Color.White,
//                modifier = Modifier.size(24.dp) // Adjust icon size as needed
//            )
//            Text(
//                text = "Add New Task",
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color.White,
//                modifier = Modifier.padding(start = 8.dp) // Spacing between icon and text
//            )
//        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp)
        ) {
            if(taskList.isEmpty()){
                Text(
                    text = "No tasks. Tap + to add",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(contentPadding)
                )
            } else {
                TaskList(
                    taskList = taskList,
                    onItemClick = {onItemClick(it.id)},
                    contentPadding = contentPadding
                )
            }

        }
    }
}

@Composable
private fun TaskList(
    taskList: List<Task>,
    onItemClick: (Task) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding
    ) {
        items(items = taskList, key = { it.id }) { task ->
            TaskCard(task = task,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(id = R.dimen.padding_small))
                    .clickable { onItemClick(task) })
        }
    }
}

@Composable
fun TaskCard(
    task: Task,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = CardDefaults.outlinedCardBorder(true).copy(
            width = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Priority Indicator
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(Color(task.getPriorityColor()))
                    .padding(end = 12.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))

            // Task Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = task.description,
                    fontSize = 14.sp,
                    color = Color(0xFF666666)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = task.getPriorityText(),
                        fontSize = 12.sp,
                        color = Color.White,
                        modifier = Modifier
                            .background(
                                color = Color(task.getPriorityColor()),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = if(task.isCompleted) "Completed" else "Pending",
                        fontSize = 12.sp,
                        color = Color.White,
                        modifier = Modifier
                            .background(
                                color = Color.Blue,
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}