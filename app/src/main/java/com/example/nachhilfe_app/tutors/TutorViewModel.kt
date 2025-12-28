package com.example.nachhilfe_app.tutors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.data.TutorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TutorViewModel : ViewModel() {
    private val repository = TutorRepository()

    val tutors: StateFlow<List<Tutor>> = repository.getTutors()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addTutor(tutor: Tutor) {
        viewModelScope.launch {
            repository.addTutor(tutor)
        }
    }
}
