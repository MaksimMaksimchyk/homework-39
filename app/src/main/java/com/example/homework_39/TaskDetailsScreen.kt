package com.example.homework_39

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun TaskDetailsScreen(navController: NavController, taskId: Int) {

    val currentTask: Task =
        TasksRepo.allTaskList.find { it.id == taskId } ?: Task(text = "Задача не найдена", id = -1)
    val isDoneDescrition = if (currentTask.isDone) "Задача выполнена" else "Задача ещё не выпонена"
    val context = LocalContext.current

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Детали задачи № $taskId", style = MaterialTheme.typography.headlineLarge)
            Text(
                "${currentTask.text}",
                style = if (currentTask.isDone) MaterialTheme.typography.bodyMedium.copy(
                    textDecoration = TextDecoration.LineThrough
                ) else MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Text(isDoneDescrition, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.weight(1f))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                IconButton(onClick = {
                    currentTask.isDone = true
                    Toast.makeText(context, "Задача выполнена!", Toast.LENGTH_SHORT).show()
                    navController.navigate("TaskListScreen")
                }, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Done,
                        contentDescription = "Done",
                        modifier = Modifier.size(72.dp)
                    )
                }
                IconButton(onClick = {
                    Toast.makeText(context, "Задача удалена!", Toast.LENGTH_SHORT).show()
                    navController.navigate("TaskListScreen")
                    TasksRepo.removeTaskById(currentTask.id)
                }, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        modifier = Modifier.size(72.dp)
                    )
                }
            }
        }
    }
}

