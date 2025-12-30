package com.example.nachhilfe_app.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import com.google.firebase.firestore.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import com.example.nachhilfe_app.data.FirestoreCollections

class TutorRepository {
    private val db = FirebaseFirestore.getInstance()
    private val tutorCollection = db.collection(FirestoreCollections.TUTORS)

    fun getTutors(): Flow<List<Tutor>> {
        return tutorCollection.snapshots().map { snapshot ->
            snapshot.toObjects<Tutor>()
        }
    }

    suspend fun addTutor(tutor: Tutor) {
        tutorCollection.add(tutor).await()
    }

    suspend fun deleteTutor(tutorId: String, userId: String) {
        val tutorRef = tutorCollection.document(tutorId)
        val snapshot = tutorRef.get().await()
            // Ref = pointer
            // snapshot = data
        if (snapshot.exists() && snapshot.getString(FirestoreCollections.TutorFields.USER_ID) == userId) {
            tutorRef.delete().await()
        } else {
            // Optional: You could log a warning or throw an exception here
            // if a user tries to delete an entry that isn't theirs.
        }
    }
}
