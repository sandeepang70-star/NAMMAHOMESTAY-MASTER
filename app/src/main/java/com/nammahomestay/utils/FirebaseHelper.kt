package com.nammahomestay.utils

import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.nammahomestay.model.HomeStay
import com.nammahomestay.model.Inquiry
import com.nammahomestay.model.LocalSpot
import com.nammahomestay.model.MenuItem
import kotlinx.coroutines.tasks.await

object FirebaseHelper {

    private val db = Firebase.firestore
    private val storage = Firebase.storage

    const val HOST_ID = "host_001" // In production, use Auth UID

    // ── HomeStay Profile ──────────────────────────────────────────────────────

    suspend fun getHomeStay(): HomeStay? {
        return try {
            val doc = db.collection("homestays").document(HOST_ID).get().await()
            doc.toObject(HomeStay::class.java)
        } catch (e: Exception) { null }
    }

    suspend fun saveHomeStay(homeStay: HomeStay) {
        db.collection("homestays").document(HOST_ID).set(homeStay).await()
    }

    // ── Daily Menu ────────────────────────────────────────────────────────────

    suspend fun getMenuItems(): List<MenuItem> {
        return try {
            val snapshot = db.collection("homestays").document(HOST_ID)
                .collection("menu").get().await()
            snapshot.documents.mapNotNull { it.toObject(MenuItem::class.java) }
        } catch (e: Exception) { emptyList() }
    }

    suspend fun saveMenuItem(item: MenuItem) {
        db.collection("homestays").document(HOST_ID)
            .collection("menu").document(item.id).set(item).await()
    }

    suspend fun deleteMenuItem(itemId: String) {
        db.collection("homestays").document(HOST_ID)
            .collection("menu").document(itemId).delete().await()
    }

    // ── Inquiries ─────────────────────────────────────────────────────────────

    suspend fun getInquiries(): List<Inquiry> {
        return try {
            val snapshot = db.collection("homestays").document(HOST_ID)
                .collection("inquiries")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get().await()
            snapshot.documents.mapNotNull { it.toObject(Inquiry::class.java) }
        } catch (e: Exception) { emptyList() }
    }

    suspend fun markInquiryRead(inquiryId: String) {
        db.collection("homestays").document(HOST_ID)
            .collection("inquiries").document(inquiryId)
            .update("isRead", true).await()
    }

    // ── Local Spots ───────────────────────────────────────────────────────────

    suspend fun getLocalSpots(): List<LocalSpot> {
        return try {
            val snapshot = db.collection("homestays").document(HOST_ID)
                .collection("spots").get().await()
            snapshot.documents.mapNotNull { it.toObject(LocalSpot::class.java) }
        } catch (e: Exception) { emptyList() }
    }

    suspend fun saveLocalSpot(spot: LocalSpot) {
        db.collection("homestays").document(HOST_ID)
            .collection("spots").document(spot.id).set(spot).await()
    }

    suspend fun deleteLocalSpot(spotId: String) {
        db.collection("homestays").document(HOST_ID)
            .collection("spots").document(spotId).delete().await()
    }
}