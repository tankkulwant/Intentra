package com.kulwanttank.intentra.presentation.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Long) = "task_detail/$taskId"
    }
    data object Analytics : Screen("analytics")
    data object Settings : Screen("settings")
}
