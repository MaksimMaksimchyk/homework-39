package com.example.homework_39

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Task(
    val text: String,
    val initialIsDone: Boolean = false,
    val id: Int = getNewId()
) {
    var isDone by mutableStateOf(initialIsDone)

    companion object {
        var lastId: Int = 0
        fun getNewId(): Int {
            lastId++
            return lastId
        }
    }

}