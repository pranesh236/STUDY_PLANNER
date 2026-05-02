package com.example.studyplanner.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.studyplanner.data.local.dao.StudyDao
import com.example.studyplanner.data.local.entities.Session
import com.example.studyplanner.data.local.entities.Subject
import com.example.studyplanner.data.local.entities.Task

@Database(entities = [Subject::class, Task::class, Session::class], version = 1, exportSchema = false)
abstract class StudyDatabase : RoomDatabase() {

    abstract fun studyDao(): StudyDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        fun getDatabase(context: Context): StudyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StudyDatabase::class.java,
                    "study_planner_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
