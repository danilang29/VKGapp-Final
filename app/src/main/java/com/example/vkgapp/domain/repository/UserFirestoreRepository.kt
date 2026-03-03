package com.example.vkgapp.domain.repository

import com.example.vkgapp.domain.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserFirestoreRepository(val firestore: FirebaseFirestore) {

    private val usersCollection = firestore.collection("users")

    suspend fun save(user: User): Boolean {
        return try {
            if (user.id.isEmpty() || user.id == "0") {
                usersCollection.add(user).await()
            } else {
                usersCollection.document(user.id).set(user).await()
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun getUserByEmail(email: String): User? {
        return try {
            val querySnapshot = usersCollection
                .whereEqualTo("email", email.lowercase().trim())
                .get()
                .await()
            if (!querySnapshot.isEmpty) {
                querySnapshot.documents[0].toObject(User::class.java)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}