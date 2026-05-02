package com.example.studyplanner.util

import com.example.studyplanner.data.local.entities.Task
import com.google.firebase.firestore.FirebaseFirestore

object FirebaseSync {
    fun syncTasksToFirestore(tasks: List<Task>) {
        val db = FirebaseFirestore.getInstance()
        tasks.forEach { task ->
            val taskMap = hashMapOf(
                "title" to task.title,
                "description" to task.description,
                "dueDate" to task.dueDate,
                "isCompleted" to task.isCompleted,
                "subjectId" to task.subjectId
            )
            db.collection("tasks").document(task.id.toString())
                .set(taskMap)
                .addOnSuccessListener { /* Log success */ }
                .addOnFailureListener { /* Log failure */ }
        }
    }
}
