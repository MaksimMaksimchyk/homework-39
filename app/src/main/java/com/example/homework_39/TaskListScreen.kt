package com.example.homework_39

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun TaskListScreen(navController: NavController, navigateToDetails: (Int) -> Unit) {

    val listState = rememberLazyListState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(modifier = Modifier.fillMaxSize(), floatingActionButton = {
        FloatingActionButton(onClick = { showDialog = true }) {
            Icon(
                Icons.Default.Add,
                contentDescription = "Add"
            )
        }
    }) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            state = listState,
            contentPadding = PaddingValues(start = 8.dp)
        ) {
            items(items = TasksRepo.allTaskList) { task ->
                TaskItem(
                    task, modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("TaskDetailsScreen/${task.id}")
                        })
            }
        }
        if (showDialog) {
            AddTaskDialog(onDismiss = { showDialog = false }, onConfirm = { text ->
                TasksRepo.addTask(text)
                showDialog = false
            })
        }
    }
}

@Composable
fun TaskItem(task: Task, modifier: Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {

        Checkbox(checked = task.isDone, onCheckedChange = { newValue ->
            task.isDone = newValue
        })

        Text(
            task.text,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
            style = if (task.isDone) MaterialTheme.typography.bodyMedium.copy(
                textDecoration = TextDecoration.LineThrough
            ) else MaterialTheme.typography.bodyMedium
        )

    }
}

@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var taskText by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        delay(100)
        focusRequester.requestFocus()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новая задача") },
        text = {
            TextField(
                modifier = Modifier.focusRequester(focusRequester),
                value = taskText,
                onValueChange = { taskText = it },
                placeholder = { Text("Введите задачу...") }
            )
        },
        confirmButton = {
            IconButton(onClick = {
                if (taskText.isNotBlank()) onConfirm(taskText)
            }) {
                Icon(imageVector = Icons.Default.Done, contentDescription = "Done")
            }
        },
        dismissButton = {
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cancel"
                )
            }
        }
    )
}