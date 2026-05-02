package com.example.studyplanner.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyplanner.data.local.StudyDatabase
import com.example.studyplanner.data.local.entities.Session
import com.example.studyplanner.data.local.entities.Subject
import com.example.studyplanner.data.local.entities.Task
import com.example.studyplanner.domain.repository.StudyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudyRepository

    val allSubjects: StateFlow<List<Subject>>
    val allTasks: StateFlow<List<Task>>
    val allSessions: StateFlow<List<Session>>

    init {
        val studyDao = StudyDatabase.getDatabase(application).studyDao()
        repository = StudyRepository(studyDao)
        allSubjects = repository.allSubjects.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        allTasks = repository.allTasks.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        allSessions = repository.allSessions.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }

    // Subject operations
    fun insertSubject(subject: Subject) = viewModelScope.launch { repository.insertSubject(subject) }
    fun updateSubject(subject: Subject) = viewModelScope.launch { repository.updateSubject(subject) }
    fun deleteSubject(subject: Subject) = viewModelScope.launch { repository.deleteSubject(subject) }
    suspend fun getSubjectById(id: Long) = repository.getSubjectById(id)

    // Task operations
    fun insertTask(task: Task) = viewModelScope.launch { repository.insertTask(task) }
    fun updateTask(task: Task) = viewModelScope.launch { repository.updateTask(task) }
    fun deleteTask(task: Task) = viewModelScope.launch { repository.deleteTask(task) }
    suspend fun getTaskById(id: Long) = repository.getTaskById(id)
    fun getTasksBySubject(subjectId: Long) = repository.getTasksBySubject(subjectId)

    // Session operations
    fun insertSession(session: Session) = viewModelScope.launch { repository.insertSession(session) }
    fun deleteSession(session: Session) = viewModelScope.launch { repository.deleteSession(session) }
    fun getSessionsBySubject(subjectId: Long) = repository.getSessionsBySubject(subjectId)
}
