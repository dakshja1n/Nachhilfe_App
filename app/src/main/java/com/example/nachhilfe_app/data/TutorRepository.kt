package com.example.nachhilfe_app.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import com.google.firebase.firestore.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class TutorRepository {
    private val db = FirebaseFirestore.getInstance()
    private val tutorCollection = db.collection("users")

    fun getTutors(): Flow<List<Tutor>> {
        return tutorCollection.snapshots().map { snapshot ->
            snapshot.toObjects<Tutor>()
        }
    }

    suspend fun addTutor(tutor: Tutor) {
        tutorCollection.add(tutor).await()
    }

    suspend fun deleteTutor(tutorId: String, userId: String) {
        val tutorDocRef = tutorCollection.document(tutorId)
        val tutorDoc = tutorDocRef.get().await()

        if (tutorDoc.exists() && tutorDoc.getString("userId") == userId) {
            tutorDocRef.delete().await()
        } else {
            // Optional: You could log a warning or throw an exception here
            // if a user tries to delete an entry that isn't theirs.
        }
    }
}
