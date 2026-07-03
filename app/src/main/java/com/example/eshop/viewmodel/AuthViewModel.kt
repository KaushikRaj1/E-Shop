package com.example.eshop.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.eshop.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()

    private val fireStore = Firebase.firestore

    fun login(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }

    fun signup(
        email: String,
        name: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        Log.e("AuthViewModel", "signup() called with email: $email, name: $name")
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                Log.e("AuthViewModel", "Auth task completed. Success: ${it.isSuccessful}")
                if (it.isSuccessful) {
                    val userId = it.result?.user?.uid
                    Log.e("AuthViewModel", "Auth signup successful. UID: $userId")

                    val userModel = UserModel(name, email, userId!!)
                    Log.e("AuthViewModel", "Saving user to Firestore...")
                    fireStore.collection("users").document(userId)
                        .set(userModel)
                        .addOnCompleteListener { dbTask ->
                            if (dbTask.isSuccessful) {
                                Log.e("AuthViewModel", "Firestore save successful")
                                onResult(true, null)
                            } else {
                                Log.e("AuthViewModel", "Firestore save failed: ${dbTask.exception?.localizedMessage}")
                                onResult(false, "Something went wrong")
                            }
                        }
                } else {
                    Log.e("AuthViewModel", "Auth signup failed: ${it.exception?.localizedMessage}")
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }
}