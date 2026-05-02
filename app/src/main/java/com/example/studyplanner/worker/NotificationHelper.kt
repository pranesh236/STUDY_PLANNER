package com.example.studyplanner.worker

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object NotificationHelper {
    fun scheduleDeadlineNotification(context: Context, taskTitle: String, delayMillis: Long) {
        val workRequest = OneTimeWorkRequestBuilder<DeadlineWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .setInputData(Data.Builder().putString("task_title", taskTitle).build())
            .build()

        WorkManager.getInstance(context).enqueue(workRequest)
    }
}
