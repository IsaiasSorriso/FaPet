package com.example.aplicativofapet.repository

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreRepository<T : Any>(private val collectionName: String, private val clazz: Class<T>) {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection(collectionName)

    suspend fun getAll(): List<T> {
        return try {
            val snapshot = collection.get().await()
            snapshot.toObjects(clazz).mapIndexed { index, item ->
                // Ensure ID is populated if the model has an 'id' field
                val idField = clazz.getDeclaredField("id")
                idField.isAccessible = true
                idField.set(item, snapshot.documents[index].id)
                item
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun add(item: T) {
        try {
            collection.add(item).await()
        } catch (e: Exception) {
            // Log error
        }
    }

    suspend fun update(id: String, item: T) {
        try {
            collection.document(id).set(item).await()
        } catch (e: Exception) {
            // Log error
        }
    }

    suspend fun delete(id: String) {
        try {
            collection.document(id).delete().await()
        } catch (e: Exception) {
            // Log error
        }
    }
}
