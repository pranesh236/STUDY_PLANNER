package com.example.studyplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studyplanner.ui.viewmodel.StudyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    viewModel: StudyViewModel,
    subjectId: Long,
    onNavigateBack: () -> Unit
) {
    val subjects by viewModel.allSubjects.collectAsState()
    val subject = subjects.find { it.id == subjectId }
    val tasks by viewModel.allTasks.collectAsState()
    val subjectTasks = tasks.filter { it.subjectId == subjectId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subject?.name ?: "Subject Detail") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        // Back icon would go here, using text for simplicity or generic icon
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (subject != null) {
                Text(subject.description, style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Tasks for this subject", style = MaterialTheme.typography.titleMedium)
                LazyColumn {
                    items(subjectTasks) { task ->
                        ListItem(
                            headlineContent = { Text(task.title) },
                            supportingContent = { Text(if (task.isCompleted) "Completed" else "Pending") }
                        )
                    }
                }
            } else {
                Text("Subject not found")
            }
        }
    }
}
