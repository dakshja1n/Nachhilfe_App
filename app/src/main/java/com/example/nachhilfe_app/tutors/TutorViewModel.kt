package com.example.nachhilfe_app.tutors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.data.TutorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TutorViewModel(private val userId: String) : ViewModel() {
    private val repository = TutorRepository()

    val tutors: StateFlow<List<Tutor>> = repository.getTutors()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    //This function now expects a name and age, and it will construct the Tutor object itself
    fun addTutor(name: String, age: Int) {
        viewModelScope.launch {
            val newTutor = Tutor(name = name, age = age, userId = userId)
            repository.addTutor(newTutor)
        }
    }

    //This function now only needs the tutor's ID
    fun deleteTutor(tutorId: String) {
        viewModelScope.launch {
            repository.deleteTutor(tutorId, userId)
        }
    }
}

class TutorViewModelFactory(private val userId: String) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TutorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TutorViewModel(userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
