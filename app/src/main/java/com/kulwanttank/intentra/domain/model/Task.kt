package com.kulwanttank.intentra.domain.model

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String? = null,
    val isCompleted: Boolean = false
)
