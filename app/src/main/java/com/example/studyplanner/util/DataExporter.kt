package com.example.studyplanner.util

import android.content.Context
import android.os.Environment
import com.example.studyplanner.data.local.entities.Task
import java.io.BufferedReader
import java.io.File
import java.io.FileReader
import java.io.FileWriter

object DataExporter {
    fun exportTasksToCsv(context: Context, tasks: List<Task>): File? {
        val fileName = "tasks_export_${System.currentTimeMillis()}.csv"
        val path = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS)
        val file = File(path, fileName)

        return try {
            val writer = FileWriter(file)
            writer.append("ID,SubjectID,Title,Description,DueDate,IsCompleted\n")
            tasks.forEach { task ->
                writer.append("${task.id},${task.subjectId},${task.title},${task.description},${task.dueDate},${task.isCompleted}\n")
            }
            writer.flush()
            writer.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun importTasksFromCsv(file: File): List<Task> {
        val tasks = mutableListOf<Task>()
        try {
            val reader = BufferedReader(FileReader(file))
            reader.readLine() // Skip header
            var line: String? = reader.readLine()
            while (line != null) {
                val tokens = line.split(",")
                if (tokens.size >= 6) {
                    tasks.add(
                        Task(
                            id = tokens[0].toLong(),
                            subjectId = tokens[1].toLong(),
                            title = tokens[2],
                            description = tokens[3],
                            dueDate = tokens[4].toLong(),
                            isCompleted = tokens[5].toBoolean()
                        )
                    )
                }
                line = reader.readLine()
            }
            reader.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return tasks
    }
}
