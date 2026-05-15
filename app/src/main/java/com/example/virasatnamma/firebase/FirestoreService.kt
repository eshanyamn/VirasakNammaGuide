package com.example.virasatnamma.firebase

import com.example.virasatnamma.model.CheckIn
import com.example.virasatnamma.model.HeritageSite
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import kotlinx.coroutines.tasks.await

object FirestoreService {

    private val db: FirebaseFirestore by lazy {
        val firestore = FirebaseFirestore.getInstance()
        val settings = FirebaseFirestoreSettings.Builder()
            .setPersistenceEnabled(true)
            .build()
        firestore.firestoreSettings = settings
        firestore
    }

    suspend fun getHeritageSites(): List<HeritageSite> {
        return try {
            val snapshot = db.collection("heritage_sites").get().await()
            snapshot.documents.mapNotNull { doc ->
                doc.toObject(HeritageSite::class.java)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getHeritageSiteById(id: String): HeritageSite? {
        return try {
            val snapshot = db.collection("heritage_sites")
                .whereEqualTo("id", id)
                .get()
                .await()
            snapshot.documents.firstOrNull()?.toObject(HeritageSite::class.java)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun saveCheckIn(checkIn: CheckIn): Boolean {
        return try {
            db.collection("checkins")
                .document(checkIn.id)
                .set(checkIn)
                .await()
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun getCheckIns(): List<CheckIn> {
        return try {
            val snapshot = db.collection("checkins")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            snapshot.documents.mapNotNull { doc ->
                doc.toObject(CheckIn::class.java)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
