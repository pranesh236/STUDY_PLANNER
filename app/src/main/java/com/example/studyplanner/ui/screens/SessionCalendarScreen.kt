package com.example.studyplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studyplanner.data.local.entities.Session
import com.example.studyplanner.ui.viewmodel.StudyViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SessionCalendarScreen(viewModel: StudyViewModel) {
    val sessions by viewModel.allSessions.collectAsState()
    val subjects by viewModel.allSubjects.collectAsState()
    var showAddSessionDialog by remember { mutableStateOf(false) }
    val sdf = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Study Sessions") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddSessionDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Session")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(sessions.sortedByDescending { it.startTime }) { session ->
                val subjectName = subjects.find { it.id == session.subjectId }?.name ?: "Unknown"
                ListItem(
                    headlineContent = { Text(subjectName) },
                    supportingContent = {
                        Text("${sdf.format(Date(session.startTime))} - ${sdf.format(Date(session.endTime))}")
                    },
                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                )
                HorizontalDivider()
            }
        }

        if (showAddSessionDialog) {
            AddSessionDialog(
                subjects = subjects,
                onDismiss = { showAddSessionDialog = false },
                onConfirm = { subjectId, start, end ->
                    viewModel.insertSession(Session(subjectId = subjectId, startTime = start, endTime = end))
                    showAddSessionDialog = false
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSessionDialog(
    subjects: List<com.example.studyplanner.data.local.entities.Subject>,
    onDismiss: () -> Unit,
    onConfirm: (Long, Long, Long) -> Unit
) {
    var selectedSubjectId by remember { mutableLongStateOf(if (subjects.isNotEmpty()) subjects[0].id else 0L) }
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log Study Session") },
        text = {
            Column {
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
                Spacer(modifier = Modifier.height(16.dp))
                Text("Start/End times are defaulted to current time for this example.")
            }
        },
        confirmButton = {
            Button(onClick = {
                val now = System.currentTimeMillis()
                onConfirm(selectedSubjectId, now - 3600000, now) // Default 1 hour session
            }) {
                Text("Log Session")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
