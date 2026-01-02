package com.example.nachhilfe_app.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import com.google.firebase.firestore.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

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
        }
    }

    suspend fun editTutor(
        tutorId: String,
        name: String,
        age: Int,
        email: String,
        minClass: Int,
        maxClass: Int,
        price: Double,
        userId: String
    ) {
        val tutorRef = tutorCollection.document(tutorId)
        val snapshot = tutorRef.get().await()
        if (snapshot.exists() && snapshot.getString(FirestoreCollections.TutorFields.USER_ID) == userId) {
            tutorRef.update(
                FirestoreCollections.TutorFields.NAME, name,
                FirestoreCollections.TutorFields.AGE, age,
                FirestoreCollections.TutorFields.EMAIL, email,
                FirestoreCollections.TutorFields.MINCLASS, minClass,
                FirestoreCollections.TutorFields.MAXCLASS, maxClass,
                FirestoreCollections.TutorFields.PRICE, price
            ).await()
        }
    }
}
