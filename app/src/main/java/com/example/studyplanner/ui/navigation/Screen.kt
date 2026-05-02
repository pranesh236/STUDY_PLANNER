package com.example.studyplanner.ui.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object SubjectList : Screen("subject_list")
    object SubjectDetail : Screen("subject_detail/{subjectId}") {
        fun createRoute(subjectId: Long) = "subject_detail/$subjectId"
    }
    object TaskList : Screen("task_list")
    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Long) = "task_detail/$taskId"
    }
    object SessionCalendar : Screen("session_calendar")
    object Settings : Screen("settings")
}
