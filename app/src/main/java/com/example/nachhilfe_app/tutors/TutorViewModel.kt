package com.example.nachhilfe_app.tutors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.nachhilfe_app.data.Tutor
import com.example.nachhilfe_app.data.TutorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TutorViewModel(val userId: String) : ViewModel() {
    private val repository = TutorRepository()

    val tutors: StateFlow<List<Tutor>> = repository.getTutors()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    var currentTutor: Tutor? = null

    //This function now expects a name and age, and it will construct the Tutor object itself
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun addTutor(name: String, age: Int, email: String, minClass: Int, maxClass: Int, price: Double) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.addTutor(Tutor(name = name, age = age, email = email, userId = userId, minClass = minClass, maxClass = maxClass, price = price))
            } catch (e: Exception) {
                // Optional: handle error, e.g., log it
            } finally {
                _isLoading.value = false
            }
        }
    }


    //This function now only needs the tutor's ID
    fun deleteTutor(tutorId: String) {
        viewModelScope.launch {
            repository.deleteTutor(tutorId, userId)
        }
    }

    fun editTutor(
        tutorId: String,
        name: String = currentTutor!!.name,
        age: Int = currentTutor!!.age,
        email: String = currentTutor!!.email,
        minClass: Int = currentTutor!!.minClass,
        maxClass: Int = currentTutor!!.maxClass,
        price: Double = currentTutor!!.price
    ) {
        viewModelScope.launch {
            repository.editTutor(tutorId, name, age, email, minClass, maxClass, price, userId)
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
