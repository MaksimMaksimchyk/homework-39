package com.example.homework_39

import androidx.compose.runtime.mutableStateListOf

object TasksRepo {
    private val _allTaskList =
        mutableStateListOf<Task>(
            Task("Помыть полы"),
            Task("Вынести мусор"),
            Task("Починить дверь"),
            Task("Сходить в магазин")
        )
    val allTaskList: List<Task>
        get() = _allTaskList

    fun getAllTasks(): List<Task> = allTaskList

    fun addTask(newTask: String) {
        _allTaskList.add(Task(newTask))
    }

    fun removeTaskById(id: Int) {
        Task.lastId--
        _allTaskList.removeAll { it.id == id }
    }

}
