package com.example.studyplanner.domain.repository

import com.example.studyplanner.data.local.dao.StudyDao
import com.example.studyplanner.data.local.entities.Session
import com.example.studyplanner.data.local.entities.Subject
import com.example.studyplanner.data.local.entities.Task
import kotlinx.coroutines.flow.Flow

class StudyRepository(private val studyDao: StudyDao) {

    val allSubjects: Flow<List<Subject>> = studyDao.getAllSubjects()
    val allTasks: Flow<List<Task>> = studyDao.getAllTasks()
    val allSessions: Flow<List<Session>> = studyDao.getAllSessions()

    suspend fun insertSubject(subject: Subject) = studyDao.insertSubject(subject)
    suspend fun updateSubject(subject: Subject) = studyDao.updateSubject(subject)
    suspend fun deleteSubject(subject: Subject) = studyDao.deleteSubject(subject)
    suspend fun getSubjectById(id: Long) = studyDao.getSubjectById(id)

    suspend fun insertTask(task: Task) = studyDao.insertTask(task)
    suspend fun updateTask(task: Task) = studyDao.updateTask(task)
    suspend fun deleteTask(task: Task) = studyDao.deleteTask(task)
    suspend fun getTaskById(id: Long) = studyDao.getTaskById(id)
    fun getTasksBySubject(subjectId: Long) = studyDao.getTasksBySubject(subjectId)

    suspend fun insertSession(session: Session) = studyDao.insertSession(session)
    suspend fun deleteSession(session: Session) = studyDao.deleteSession(session)
    fun getSessionsBySubject(subjectId: Long) = studyDao.getSessionsBySubject(subjectId)
}
