package com.example.nachhilfe_app.data

import com.google.firebase.firestore.DocumentId

data class Tutor(
    @DocumentId
    val id: String = "", // This is the auto-generated document ID
    val userId: String = "", // The unique ID of the user who created this entry
    val name: String = "",
    val age: Int = 0, // Using Int for age
    val email: String = "",
    val minClass: Int = 0,
    val maxClass: Int = 0,
    val price: Double = 0.0
){
}

