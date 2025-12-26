package com.example.nachhilfe_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.nachhilfe_app.ui.theme.Nachhilfe_AppTheme
import com.google.firebase.firestore.FirebaseFirestore
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = FirebaseFirestore.getInstance()

        val testUser = hashMapOf("name" to "TestUser", "age" to 25)
        db.collection("users").add(testUser)
            .addOnSuccessListener { documentReference ->
                Log.d("FirestoreTest", "Document added with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w("FirestoreTest", "Error adding document", e)
            }
        db.collection("users").get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    Log.d("FirestoreTest", "${document.id} => ${document.data}")
                }
            }
            .addOnFailureListener { exception ->
                Log.w("FirestoreTest", "Error getting documents.", exception)
            }

        setContent {
            Nachhilfe_AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Text(
                        text = "Hello Firestore!",
                        modifier = Modifier.padding(innerPadding)
                    )
                }

            }
        }
    }
}
