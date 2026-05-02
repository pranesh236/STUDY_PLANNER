package com.example.studyplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.studyplanner.data.local.entities.Task
import com.example.studyplanner.ui.viewmodel.StudyViewModel
import com.example.studyplanner.worker.NotificationHelper
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    viewModel: StudyViewModel,
    onTaskClick: (Long) -> Unit
) {
    val tasks by viewModel.allTasks.collectAsState()
    val subjects by viewModel.allSubjects.collectAsState()
    var showAddTaskDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("Tasks") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddTaskDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(tasks) { task ->
                ListItem(
                    headlineContent = { Text(task.title) },
                    supportingContent = { Text(task.description) },
                    trailingContent = {
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { viewModel.updateTask(task.copy(isCompleted = it)) }
                        )
                    },
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    overlineContent = { Text("Due: ${Date(task.dueDate)}") }
                )
                HorizontalDivider()
            }
        }

        if (showAddTaskDialog) {
            AddTaskDialog(
                subjects = subjects,
                onDismiss = { showAddTaskDialog = false },
                onConfirm = { title, desc, subjectId, dueDate ->
                    viewModel.insertTask(
                        Task(
                            subjectId = subjectId,
                            title = title,
                            description = desc,
                            dueDate = dueDate
                        )
                    )
                    // Schedule notification for 10 minutes from now for demo, 
                    // or (dueDate - current) in real app
                    NotificationHelper.scheduleDeadlineNotification(context, title, 600000L)
                    showAddTaskDialog = false
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskDialog(
    subjects: List<com.example.studyplanner.data.local.entities.Subject>,
    onDismiss: () -> Unit,
    onConfirm: (String, String, Long, Long) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var selectedSubjectId by remember { mutableLongStateOf(if (subjects.isNotEmpty()) subjects[0].id else 0L) }
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Task") },
        text = {
            Column {
                TextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
                Spacer(modifier = Modifier.height(8.dp))
                
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    TextField(
                        value = subjects.find { it.id == selectedSubjectId }?.name ?: "Select Subject",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        subjects.forEach { subject ->
                            DropdownMenuItem(
                                text = { Text(subject.name) },
                                onClick = {
                                    selectedSubjectId = subject.id
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(title, desc, selectedSubjectId, System.currentTimeMillis() + 3600000) }) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
