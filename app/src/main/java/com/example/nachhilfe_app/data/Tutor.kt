package com.example.nachhilfe_app.data

import com.google.firebase.firestore.DocumentId

data class Tutor(
    @DocumentId
    val id: String = "", // This is the auto-generated document ID
    val userId: String = "", // The unique ID of the user who created this entry
    val name: String = "",
    val age: Int = 0 // Using Int for age
){
    init{
        require(name.isNotBlank()) { "Name cannot be blank" }
        require(age >= 0) { "Age must be non-negative" }
    }
    // Prevents invalid data from being added.
}

