package com.example.nachhilfe_app.data

import com.google.firebase.firestore.DocumentId

data class Tutor(
    @DocumentId
    val name: String = "",
    val age: Int = 0,
    val subjects: List<String> = emptyList()
)
