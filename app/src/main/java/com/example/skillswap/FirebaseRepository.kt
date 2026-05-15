package com.example.skillswap

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun registerUser(
        email: String,
        password: String,
        onSuccess: (String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {

                val userId = auth.currentUser?.uid ?: ""

                onSuccess(userId)
            }
            .addOnFailureListener {

                onFailure(it.message ?: "Registration Failed")
            }
    }

    fun createUserProfile(
        user: User,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("users")
            .document(user.userId)
            .set(user)
            .addOnSuccessListener {

                onSuccess()
            }
            .addOnFailureListener {

                onFailure(it.message ?: "Profile Creation Failed")
            }
    }
}