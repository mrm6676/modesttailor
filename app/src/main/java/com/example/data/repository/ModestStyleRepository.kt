package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.model.FashionCatalogConstants
import com.example.data.model.FeedbackVote
import com.example.data.model.InventoryItem
import com.example.data.model.OutfitFeedback
import com.example.data.model.SavedOutfit
import com.example.data.model.SavedTryOnLook
import com.example.data.model.StyleProfile
import com.example.data.model.outfitFeedbackDocId
import com.example.util.AtelierPlannerState
import com.example.util.BoutiquePromo
import com.example.util.BoutiquePromoDefaults
import com.example.util.OperationType
import com.example.util.PromoDiscountHelper
import com.example.util.PromoTone
import com.example.util.SharedPreferencesPlannerStore
import com.example.util.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class ModestStyleRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        ),
        Firebase.auth
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    // --- 1. StyleProfile (/users/{userId}) ---

    fun observeStyleProfile(userId: String): Flow<StyleProfile?> {
        val docRef = db.collection("users").document(userId)
        return docRef.snapshots()
            .map { snapshot ->
                if (snapshot.exists()) {
                    snapshot.toObject(
                        StyleProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                } else {
                    null
                }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.GET, docRef.path)
                }
                throw error
            }
    }

    suspend fun getStyleProfile(userId: String): Result<StyleProfile?> = runCatching {
        val docRef = db.collection("users").document(userId)
        try {
            val snapshot = docRef.get().await()
            if (snapshot.exists()) {
                snapshot.toObject(
                    StyleProfile::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            } else {
                null
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docRef.path)
            throw e
        }
    }

    suspend fun saveStyleProfile(profile: StyleProfile): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid)
        try {
            val existingSnap = docRef.get().await()
            val sanitizedTrends = profile.trendTags
                .map { it.trim().take(160) }
                .filter { it.isNotEmpty() }
                .take(10)
            val sanitizedColors = profile.favoriteColors
                .map { it.trim().take(160) }
                .filter { it.isNotEmpty() }
                .take(10)

            val safeName = profile.displayName.trim().ifBlank { "Modest Stylist" }.take(80)
            val safeAudience = if (profile.audience in FashionCatalogConstants.AUDIENCE_PROFILE_OPTIONS) {
                profile.audience
            } else {
                "Ladies & Girls"
            }
            val safeTopSize = profile.topSize.trim().ifBlank { "M" }.take(24)
            val safeBottomSize = profile.bottomSize.trim().ifBlank { "M" }.take(24)
            val safeLength = profile.dressAbayaLength.trim().ifBlank { "54" }.take(24)
            val safeGirlsSize = profile.girlsSize.trim().ifBlank { "Not Needed" }.take(24)
            val m = profile.measurements
            val sanitizedMeasurements = mapOf(
                "unit" to if (m.unit.equals("cm", ignoreCase = true)) "cm" else "in",
                "bust" to m.bust.trim().take(16),
                "waist" to m.waist.trim().take(16),
                "hips" to m.hips.trim().take(16),
                "shoulderWidth" to m.shoulderWidth.trim().take(16),
                "sleeveLength" to m.sleeveLength.trim().take(16),
                "hollowToHem" to m.hollowToHem.trim().take(16),
                "inseam" to m.inseam.trim().take(16),
                "tailoringNotes" to m.tailoringNotes.trim().take(240)
            )

            if (existingSnap.exists()) {
                val existingCreatedAt = existingSnap.getTimestamp("createdAt")
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "audience" to safeAudience,
                    "necklineRule" to profile.necklineRule.trim().ifBlank { "High Crew / Mock Neck" }.take(60),
                    "sleeveRule" to profile.sleeveRule.trim().ifBlank { "Full Wrist-Length" }.take(60),
                    "hemlineRule" to profile.hemlineRule.trim().ifBlank { "Maxi / Ankle-Length" }.take(60),
                    "fitRule" to profile.fitRule.trim().ifBlank { "Flowy & Relaxed Drape" }.take(60),
                    "hijabFriendly" to profile.hijabFriendly,
                    "cityOrArea" to profile.cityOrArea.trim().take(80),
                    "trendTags" to sanitizedTrends,
                    "favoriteColors" to sanitizedColors,
                    "topSize" to safeTopSize,
                    "bottomSize" to safeBottomSize,
                    "dressAbayaLength" to safeLength,
                    "girlsSize" to safeGirlsSize,
                    "measurements" to sanitizedMeasurements,
                    "createdAt" to (existingCreatedAt ?: FieldValue.serverTimestamp()),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "audience" to safeAudience,
                    "necklineRule" to profile.necklineRule.trim().ifBlank { "High Crew / Mock Neck" }.take(60),
                    "sleeveRule" to profile.sleeveRule.trim().ifBlank { "Full Wrist-Length" }.take(60),
                    "hemlineRule" to profile.hemlineRule.trim().ifBlank { "Maxi / Ankle-Length" }.take(60),
                    "fitRule" to profile.fitRule.trim().ifBlank { "Flowy & Relaxed Drape" }.take(60),
                    "hijabFriendly" to profile.hijabFriendly,
                    "cityOrArea" to profile.cityOrArea.trim().take(80),
                    "trendTags" to sanitizedTrends,
                    "favoriteColors" to sanitizedColors,
                    "topSize" to safeTopSize,
                    "bottomSize" to safeBottomSize,
                    "dressAbayaLength" to safeLength,
                    "girlsSize" to safeGirlsSize,
                    "measurements" to sanitizedMeasurements,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    // --- 2. InventoryItem (/users/{userId}/inventory/{itemId}) ---

    fun observeInventory(userId: String): Flow<List<InventoryItem>> {
        val collectionPath = "users/$userId/inventory"
        return db.collection("users")
            .document(userId)
            .collection("inventory")
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    InventoryItem::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun getInventoryItemById(targetUserId: String, itemId: String): Result<InventoryItem?> = runCatching {
        val docRef = db.collection("users")
            .document(targetUserId)
            .collection("inventory")
            .document(itemId)
        try {
            val snap = docRef.get().await()
            snap.toObject(
                InventoryItem::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docRef.path)
            throw e
        }
    }

    suspend fun addInventoryItem(item: InventoryItem): Result<String> = runCatching {
        val uid = requireUserId()
        val collectionRef = db.collection("users").document(uid).collection("inventory")
        val docRef = collectionRef.document()
        try {
            val safeCategory = if (item.category in FashionCatalogConstants.CATEGORY_OPTIONS) {
                item.category
            } else {
                "Dress & Abaya"
            }
            val safeAudience = if (item.audience in FashionCatalogConstants.ITEM_AUDIENCE_OPTIONS) {
                item.audience
            } else {
                "Ladies"
            }
            val payload = mapOf(
                "userId" to uid,
                "name" to item.name.trim().ifBlank { "Modest Apparel Piece" }.take(100),
                "category" to safeCategory,
                "audience" to safeAudience,
                "boutiqueName" to item.boutiqueName.trim().ifBlank { "Personal Wardrobe" }.take(80),
                "neighborhood" to item.neighborhood.trim().take(80),
                "priceUsd" to item.priceUsd.coerceIn(0.0, 50000.0),
                "color" to item.color.trim().ifBlank { "Neutral" }.take(50),
                "sizeRange" to item.sizeRange.trim().ifBlank { "One Size" }.take(60),
                "coverageSummary" to item.coverageSummary.trim().ifBlank { "Modest opaque full coverage" }.take(240),
                "trendTag" to item.trendTag.trim().ifBlank { "Contemporary Modest" }.take(60),
                "inStock" to item.inStock,
                "wishlist" to item.wishlist,
                "desiredSizeNote" to item.desiredSizeNote.trim().take(40),
                "alterationNote" to item.alterationNote.trim().take(180),
                "alterationStatus" to if (item.alterationStatus in FashionCatalogConstants.ALTERATION_STATUS_OPTIONS) item.alterationStatus else "None",
                "alterationCostUsd" to item.alterationCostUsd.coerceIn(0.0, 5000.0),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            docRef.id
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            throw e
        }
    }

    suspend fun toggleInventoryStock(itemId: String, inStock: Boolean): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("inventory").document(itemId)
        try {
            docRef.update(
                mapOf(
                    "inStock" to inStock,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun toggleInventoryWishlist(itemId: String, wishlist: Boolean): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("inventory").document(itemId)
        try {
            docRef.update(
                mapOf(
                    "wishlist" to wishlist,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun updateInventoryItemDetails(item: InventoryItem): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("inventory").document(item.id)
        try {
            val safeCategory = if (item.category in FashionCatalogConstants.CATEGORY_OPTIONS) {
                item.category
            } else {
                "Dress & Abaya"
            }
            val safeAudience = if (item.audience in FashionCatalogConstants.ITEM_AUDIENCE_OPTIONS) {
                item.audience
            } else {
                "Ladies"
            }
            docRef.update(
                mapOf(
                    "name" to item.name.trim().ifBlank { "Modest Apparel Piece" }.take(100),
                    "category" to safeCategory,
                    "audience" to safeAudience,
                    "boutiqueName" to item.boutiqueName.trim().ifBlank { "Personal Wardrobe" }.take(80),
                    "neighborhood" to item.neighborhood.trim().take(80),
                    "priceUsd" to item.priceUsd.coerceIn(0.0, 50000.0),
                    "color" to item.color.trim().ifBlank { "Neutral" }.take(50),
                    "sizeRange" to item.sizeRange.trim().ifBlank { "One Size" }.take(60),
                    "coverageSummary" to item.coverageSummary.trim().ifBlank { "Modest opaque full coverage" }.take(240),
                    "trendTag" to item.trendTag.trim().ifBlank { "Contemporary Modest" }.take(60),
                    "inStock" to item.inStock,
                    "wishlist" to item.wishlist,
                    "desiredSizeNote" to item.desiredSizeNote.trim().take(40),
                    "alterationNote" to item.alterationNote.trim().take(180),
                    "alterationStatus" to if (item.alterationStatus in FashionCatalogConstants.ALTERATION_STATUS_OPTIONS) item.alterationStatus else "None",
                    "alterationCostUsd" to item.alterationCostUsd.coerceIn(0.0, 5000.0),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun deleteInventoryItem(itemId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("inventory").document(itemId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    suspend fun seedStarterBoutiqueInventory(district: String): Result<Int> = runCatching {
        val uid = requireUserId()
        val items = FashionCatalogConstants.starterBoutiqueItems(uid, district)
        val batch = db.batch()
        val collectionRef = db.collection("users").document(uid).collection("inventory")
        for (item in items) {
            val docRef = collectionRef.document()
            batch.set(
                docRef,
                mapOf(
                    "userId" to uid,
                    "name" to item.name.take(100),
                    "category" to item.category,
                    "audience" to item.audience,
                    "boutiqueName" to item.boutiqueName.take(80),
                    "neighborhood" to item.neighborhood.take(80),
                    "priceUsd" to item.priceUsd,
                    "color" to item.color.take(50),
                    "sizeRange" to item.sizeRange.take(60),
                    "coverageSummary" to item.coverageSummary.take(240),
                    "trendTag" to item.trendTag.take(60),
                    "inStock" to true,
                    "wishlist" to false,
                    "desiredSizeNote" to "",
                    "alterationNote" to "",
                    "alterationStatus" to "None",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
        }
        try {
            batch.commit().await()
            items.size
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, collectionRef.path)
            throw e
        }
    }

    // --- 3. SavedOutfit (/users/{userId}/saved_outfits/{outfitId}) ---

    fun observeSavedOutfits(userId: String): Flow<List<SavedOutfit>> {
        val collectionPath = "users/$userId/saved_outfits"
        return db.collection("users")
            .document(userId)
            .collection("saved_outfits")
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    SavedOutfit::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedWith(
                    compareByDescending<SavedOutfit> { it.favorite }
                        .thenByDescending { it.createdAt ?: Timestamp(0, 0) }
                )
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun saveOutfit(outfit: SavedOutfit): Result<String> = runCatching {
        val uid = requireUserId()
        val collectionRef = db.collection("users").document(uid).collection("saved_outfits")
        val docRef = collectionRef.document()
        try {
            val safeAudience = if (outfit.audience in FashionCatalogConstants.AUDIENCE_PROFILE_OPTIONS) {
                outfit.audience
            } else {
                "Ladies"
            }
            val payload = mapOf(
                "userId" to uid,
                "title" to outfit.title.trim().ifBlank { "Curated Modest Look" }.take(120),
                "audience" to safeAudience,
                "occasion" to outfit.occasion.trim().ifBlank { "Everyday Chic" }.take(80),
                "trendHighlight" to outfit.trendHighlight.trim().ifBlank { "Contemporary modest silhouette" }.take(240),
                "coverageVerification" to outfit.coverageVerification.trim().ifBlank { "Meets full modest coverage preferences" }.take(400),
                "stylingNotes" to outfit.stylingNotes.trim().ifBlank { "Layer gracefully for effortless movement." }.take(600),
                "matchedPieces" to outfit.matchedPieces.map { it.trim().take(160) }.filter { it.isNotEmpty() }.take(12),
                "boutiqueSources" to outfit.boutiqueSources.map { it.trim().take(160) }.filter { it.isNotEmpty() }.take(12),
                "favorite" to outfit.favorite,
                "wearCount" to outfit.wearCount.coerceIn(0, 9999),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            docRef.id
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            throw e
        }
    }

    suspend fun toggleOutfitFavorite(outfitId: String, favorite: Boolean): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("saved_outfits").document(outfitId)
        try {
            docRef.update(
                mapOf(
                    "favorite" to favorite,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun updateSavedOutfitNotes(
        outfitId: String,
        title: String,
        stylingNotes: String,
        favorite: Boolean
    ): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("saved_outfits").document(outfitId)
        try {
            docRef.update(
                mapOf(
                    "title" to title.trim().ifBlank { "Curated Modest Look" }.take(120),
                    "stylingNotes" to stylingNotes.trim().ifBlank { "Layer gracefully for effortless movement." }.take(600),
                    "favorite" to favorite,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun updateOutfitWear(
        outfitId: String,
        wearCount: Int,
        stampLastWornNow: Boolean
    ): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("saved_outfits").document(outfitId)
        try {
            val safeCount = wearCount.coerceIn(0, 9999)
            val updates = mutableMapOf<String, Any?>(
                "wearCount" to safeCount,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (stampLastWornNow && safeCount > 0) {
                updates["lastWornAt"] = FieldValue.serverTimestamp()
            } else if (safeCount == 0) {
                updates["lastWornAt"] = null
            }
            docRef.update(updates).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun deleteSavedOutfit(outfitId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("saved_outfits").document(outfitId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    // --- 4. OutfitFeedback (/users/{userId}/outfit_feedback/{feedbackId}) ---

    fun observeOutfitFeedback(userId: String): Flow<List<OutfitFeedback>> {
        val collectionPath = "users/$userId/outfit_feedback"
        return db.collection("users")
            .document(userId)
            .collection("outfit_feedback")
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    OutfitFeedback::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedByDescending { it.updatedAt ?: it.createdAt ?: Timestamp(0, 0) }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun upsertOutfitFeedback(feedback: OutfitFeedback): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeDateKey = feedback.dateKey.trim().ifBlank { "daily" }.take(20)
        val safeTitle = feedback.outfitTitle.trim().ifBlank { "Curated Modest Look" }.take(120)
        val docId = feedback.id.ifBlank { outfitFeedbackDocId(safeDateKey, safeTitle) }
        val docRef = db.collection("users")
            .document(uid)
            .collection("outfit_feedback")
            .document(docId)

        try {
            val safeVote = FeedbackVote.fromRaw(feedback.vote)?.name ?: FeedbackVote.UP.name
            val safeAudience = if (feedback.audience in FashionCatalogConstants.AUDIENCE_PROFILE_OPTIONS) {
                feedback.audience
            } else {
                "Ladies"
            }
            val safePieces = feedback.matchedPieces
                .map { it.trim().take(160) }
                .filter { it.isNotEmpty() }
                .take(12)
            val safeTrend = feedback.trendHighlight.trim().take(240)
            val existingSnap = docRef.get().await()

            if (existingSnap.exists()) {
                docRef.update(
                    mapOf(
                        "vote" to safeVote,
                        "trendHighlight" to safeTrend,
                        "matchedPieces" to safePieces,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "outfitTitle" to safeTitle,
                        "vote" to safeVote,
                        "dateKey" to safeDateKey,
                        "audience" to safeAudience,
                        "occasion" to feedback.occasion.trim().take(80),
                        "trendHighlight" to safeTrend,
                        "matchedPieces" to safePieces,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun deleteOutfitFeedback(feedbackId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users")
            .document(uid)
            .collection("outfit_feedback")
            .document(feedbackId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    // --- 5. SavedTryOnLook (/users/{userId}/try_on_looks/{lookId}) ---

    fun observeTryOnLooks(userId: String): Flow<List<SavedTryOnLook>> {
        val collectionPath = "users/$userId/try_on_looks"
        return db.collection("users")
            .document(userId)
            .collection("try_on_looks")
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    SavedTryOnLook::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun saveTryOnLook(look: SavedTryOnLook): Result<String> = runCatching {
        val uid = requireUserId()
        val collectionRef = db.collection("users").document(uid).collection("try_on_looks")
        val docRef = collectionRef.document()
        try {
            val safeAudience = if (look.audience in FashionCatalogConstants.AUDIENCE_PROFILE_OPTIONS) {
                look.audience
            } else {
                "Ladies"
            }
            val safeMode = if (look.mode == "MY_PHOTO" || look.mode == "STUDIO_MODEL") {
                look.mode
            } else {
                "STUDIO_MODEL"
            }
            val safeBase64 = look.imageBase64.take(350_000)
            require(safeBase64.isNotBlank()) { "Try-on image payload cannot be empty." }
            val payload = mapOf(
                "userId" to uid,
                "title" to look.title.trim().ifBlank { "Saved Try-On Look" }.take(120),
                "audience" to safeAudience,
                "targetSubtitle" to look.targetSubtitle.trim().take(100),
                "mode" to safeMode,
                "coverageSummary" to look.coverageSummary.trim().take(400),
                "tweakNote" to look.tweakNote.trim().take(300),
                "pieces" to look.pieces.map { it.trim().take(160) }.filter { it.isNotEmpty() }.take(12),
                "imageBase64" to safeBase64,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            docRef.id
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            throw e
        }
    }

    suspend fun deleteTryOnLook(lookId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("try_on_looks").document(lookId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    // --- 6. PlannerState (/users/{userId}/planner/default) ---

    fun observePlannerState(userId: String): Flow<AtelierPlannerState?> {
        val docRef = db.collection("users")
            .document(userId)
            .collection("planner")
            .document(PLANNER_DOC_ID)
        return docRef.snapshots()
            .map { snapshot ->
                if (!snapshot.exists()) return@map null
                val budget = (snapshot.getDouble("budgetCapUsd") ?: 350.0).coerceIn(10.0, 50_000.0)
                val promoCode = PromoDiscountHelper.normalizeCode(snapshot.getString("appliedPromoCode").orEmpty())
                val shopJson = snapshot.getString("shoppingListJson").orEmpty()
                val capsuleJson = snapshot.getString("capsuleJson").orEmpty()
                AtelierPlannerState(
                    budgetCapUsd = budget,
                    shoppingList = SharedPreferencesPlannerStore.decodeShoppingListJson(shopJson),
                    capsule = SharedPreferencesPlannerStore.decodeCapsuleJson(capsuleJson),
                    appliedPromoCode = promoCode
                )
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.GET, docRef.path)
                }
                throw error
            }
    }

    suspend fun savePlannerState(state: AtelierPlannerState): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users")
            .document(uid)
            .collection("planner")
            .document(PLANNER_DOC_ID)
        try {
            val safeBudget = state.budgetCapUsd.let {
                if (it.isNaN()) 350.0 else it.coerceIn(10.0, 50_000.0)
            }
            val safePromoCode = PromoDiscountHelper.normalizeCode(state.appliedPromoCode)
            val safeShoppingJson = SharedPreferencesPlannerStore.encodeShoppingListJson(state.shoppingList).take(40_000)
            val safeCapsuleJson = SharedPreferencesPlannerStore.encodeCapsuleJson(state.capsule).take(16_000)
            val existingSnap = docRef.get().await()

            if (existingSnap.exists()) {
                docRef.update(
                    mapOf(
                        "budgetCapUsd" to safeBudget,
                        "appliedPromoCode" to safePromoCode,
                        "shoppingListJson" to safeShoppingJson,
                        "capsuleJson" to safeCapsuleJson,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "budgetCapUsd" to safeBudget,
                        "appliedPromoCode" to safePromoCode,
                        "shoppingListJson" to safeShoppingJson,
                        "capsuleJson" to safeCapsuleJson,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    // --- 7. BoutiquePromo (/users/{userId}/promos/{promoId}) ---

    fun observePromos(userId: String): Flow<List<BoutiquePromo>> {
        val collectionPath = "users/$userId/promos"
        return db.collection("users")
            .document(userId)
            .collection("promos")
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.documents.mapNotNull { doc ->
                    val title = doc.getString("title")?.trim().orEmpty()
                    val code = doc.getString("code")?.trim().orEmpty()
                    if (title.isEmpty() || code.isEmpty()) return@mapNotNull null
                    BoutiquePromo(
                        id = doc.id,
                        title = title.take(80),
                        boutiqueName = doc.getString("boutiqueName")?.trim().orEmpty().ifBlank { "Local Atelier" }.take(60),
                        code = PromoDiscountHelper.normalizeCode(code),
                        discountLabel = doc.getString("discountLabel")?.trim().orEmpty().ifBlank { "SALE" }.uppercase().take(24),
                        seasonTag = doc.getString("seasonTag")?.trim().orEmpty().take(24),
                        minSpendUsd = (doc.getDouble("minSpendUsd") ?: 0.0).coerceIn(0.0, 50_000.0),
                        expiryLabel = doc.getString("expiryLabel")?.trim().orEmpty().take(40),
                        active = doc.getBoolean("active") ?: true,
                        tone = PromoTone.fromName(doc.getString("tone"))
                    )
                }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun upsertPromo(promo: BoutiquePromo): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeId = promo.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").ifBlank { "promo_custom" }.take(128)
        val docRef = db.collection("users").document(uid).collection("promos").document(safeId)
        try {
            val safeTitle = promo.title.trim().ifBlank { "Boutique Offer" }.take(80)
            val safeBoutique = promo.boutiqueName.trim().ifBlank { "Local Atelier" }.take(60)
            val safeCode = PromoDiscountHelper.normalizeCode(promo.code).ifBlank { "SALE10" }
            val safeDiscount = promo.discountLabel.trim().ifBlank { "10% OFF" }.uppercase().take(24)
            val safeSeason = promo.seasonTag.trim().uppercase().take(24)
            val safeMinSpend = promo.minSpendUsd.let { if (it.isNaN()) 0.0 else it.coerceIn(0.0, 50_000.0) }
            val safeExpiry = promo.expiryLabel.trim().take(40)
            val existingSnap = docRef.get().await()

            if (existingSnap.exists()) {
                docRef.update(
                    mapOf(
                        "title" to safeTitle,
                        "boutiqueName" to safeBoutique,
                        "code" to safeCode,
                        "discountLabel" to safeDiscount,
                        "seasonTag" to safeSeason,
                        "minSpendUsd" to safeMinSpend,
                        "expiryLabel" to safeExpiry,
                        "active" to promo.active,
                        "tone" to promo.tone.name,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "title" to safeTitle,
                        "boutiqueName" to safeBoutique,
                        "code" to safeCode,
                        "discountLabel" to safeDiscount,
                        "seasonTag" to safeSeason,
                        "minSpendUsd" to safeMinSpend,
                        "expiryLabel" to safeExpiry,
                        "active" to promo.active,
                        "tone" to promo.tone.name,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun togglePromoActive(promoId: String, active: Boolean): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeId = promoId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
        val docRef = db.collection("users").document(uid).collection("promos").document(safeId)
        try {
            docRef.update(
                mapOf(
                    "active" to active,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            throw e
        }
    }

    suspend fun deletePromo(promoId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeId = promoId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
        val docRef = db.collection("users").document(uid).collection("promos").document(safeId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    suspend fun seedDefaultPromos(): Result<Unit> = runCatching {
        val uid = requireUserId()
        val collectionRef = db.collection("users").document(uid).collection("promos")
        try {
            val existing = collectionRef.get().await()
            val batch = db.batch()
            existing.documents.forEach { batch.delete(it.reference) }
            BoutiquePromoDefaults.SAMPLE_PROMOS.forEach { promo ->
                val docRef = collectionRef.document(promo.id)
                batch.set(
                    docRef,
                    mapOf(
                        "userId" to uid,
                        "title" to promo.title.take(80),
                        "boutiqueName" to promo.boutiqueName.take(60),
                        "code" to PromoDiscountHelper.normalizeCode(promo.code),
                        "discountLabel" to promo.discountLabel.uppercase().take(24),
                        "seasonTag" to promo.seasonTag.uppercase().take(24),
                        "minSpendUsd" to promo.minSpendUsd.coerceIn(0.0, 50_000.0),
                        "expiryLabel" to promo.expiryLabel.take(40),
                        "active" to promo.active,
                        "tone" to promo.tone.name,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
            batch.commit().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, collectionRef.path)
            throw e
        }
    }

    // --- 8. ShoppingBagState (/users/{userId}/bag/{docId}) ---

    fun observeShoppingBag(userId: String): Flow<com.example.util.ShoppingBagState?> {
        val docRef = db.collection("users")
            .document(userId)
            .collection("bag")
            .document(BAG_DOC_ID)
        return docRef.snapshots()
            .map { snapshot ->
                if (!snapshot.exists()) return@map null
                val itemsJson = snapshot.getString("itemsJson").orEmpty()
                val promoCode = com.example.util.PromoDiscountHelper.normalizeCode(
                    snapshot.getString("appliedPromoCode").orEmpty()
                )
                com.example.util.ShoppingBagState(
                    items = com.example.util.SharedPreferencesShoppingBagStore.decodeItemsJson(itemsJson),
                    appliedPromoCode = promoCode
                )
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.GET, docRef.path)
                }
                throw error
            }
    }

    suspend fun saveShoppingBag(state: com.example.util.ShoppingBagState): Result<Unit> = runCatching {
        val uid = requireUserId()
        val docRef = db.collection("users")
            .document(uid)
            .collection("bag")
            .document(BAG_DOC_ID)
        try {
            val safePromoCode = com.example.util.PromoDiscountHelper.normalizeCode(state.appliedPromoCode)
            val safeItemsJson = com.example.util.SharedPreferencesShoppingBagStore
                .encodeItemsJson(state.items)
                .take(40_000)
            val existingSnap = docRef.get().await()

            if (existingSnap.exists()) {
                docRef.update(
                    mapOf(
                        "appliedPromoCode" to safePromoCode,
                        "itemsJson" to safeItemsJson,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "appliedPromoCode" to safePromoCode,
                        "itemsJson" to safeItemsJson,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    // --- 9. BoutiqueReservations (/users/{userId}/reservations/{reservationId}) ---

    fun observeReservations(userId: String): Flow<List<com.example.util.BoutiqueReservation>> {
        val collectionRef = db.collection("users")
            .document(userId)
            .collection("reservations")
            .whereEqualTo("userId", userId)
        val collectionPath = "users/$userId/reservations"
        return collectionRef.snapshots()
            .map { snapshot ->
                snapshot.documents.mapNotNull { doc ->
                    val itemsJson = doc.getString("itemsJson").orEmpty()
                    val boutiques = (doc.get("boutiques") as? List<*>)
                        ?.filterIsInstance<String>()
                        .orEmpty()
                    val createdMs = doc.getTimestamp("createdAt")?.toDate()?.time
                        ?: System.currentTimeMillis()
                    com.example.util.BoutiqueReservation(
                        id = doc.id,
                        createdAtMs = createdMs,
                        status = com.example.util.ReservationStatus.fromRaw(doc.getString("status")),
                        items = com.example.util.SharedPreferencesShoppingBagStore.decodeItemsJson(itemsJson),
                        appliedPromoCode = com.example.util.PromoDiscountHelper.normalizeCode(
                            doc.getString("appliedPromoCode").orEmpty()
                        ),
                        subtotalUsd = doc.getDouble("subtotalUsd") ?: 0.0,
                        discountUsd = doc.getDouble("discountUsd") ?: 0.0,
                        alterationCostUsd = doc.getDouble("alterationCostUsd") ?: 0.0,
                        netTotalUsd = doc.getDouble("netTotalUsd") ?: 0.0,
                        pickupNotes = doc.getString("pickupNotes").orEmpty(),
                        pickupSlotMs = com.example.util.PickupSlotHelper.sanitize(doc.getLong("pickupSlotMs")),
                        boutiques = boutiques
                    )
                }.sortedByDescending { it.createdAtMs }
            }
            .catch { error ->
                if (error is Exception) {
                    handleFirestoreError(error, OperationType.LIST, collectionPath)
                }
                throw error
            }
    }

    suspend fun upsertReservation(reservation: com.example.util.BoutiqueReservation): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeId = reservation.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").ifBlank { "res_default" }.take(120)
        val docRef = db.collection("users")
            .document(uid)
            .collection("reservations")
            .document(safeId)
        try {
            val safeItemsJson = com.example.util.SharedPreferencesShoppingBagStore
                .encodeItemsJson(reservation.items)
                .take(40_000)
            val existingSnap = docRef.get().await()
            if (existingSnap.exists()) {
                docRef.update(
                    mapOf(
                        "status" to reservation.status.raw,
                        "pickupNotes" to reservation.pickupNotes.trim().take(300),
                        "pickupSlotMs" to com.example.util.PickupSlotHelper.sanitize(reservation.pickupSlotMs),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mutableMapOf<String, Any?>(
                    "userId" to uid,
                    "status" to reservation.status.raw,
                    "appliedPromoCode" to com.example.util.PromoDiscountHelper.normalizeCode(reservation.appliedPromoCode),
                    "itemsJson" to safeItemsJson,
                    "subtotalUsd" to reservation.subtotalUsd.coerceIn(0.0, 100_000.0),
                    "discountUsd" to reservation.discountUsd.coerceIn(0.0, 100_000.0),
                    "alterationCostUsd" to reservation.alterationCostUsd.coerceIn(0.0, 25_000.0),
                    "netTotalUsd" to reservation.netTotalUsd.coerceIn(0.0, 125_000.0),
                    "pickupNotes" to reservation.pickupNotes.trim().take(300),
                    "boutiques" to reservation.boutiques.take(20),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                com.example.util.PickupSlotHelper.sanitize(reservation.pickupSlotMs)?.let {
                    payload["pickupSlotMs"] = it
                }
                docRef.set(payload).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun deleteReservation(reservationId: String): Result<Unit> = runCatching {
        val uid = requireUserId()
        val safeId = reservationId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
        val docRef = db.collection("users")
            .document(uid)
            .collection("reservations")
            .document(safeId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    private companion object {
        const val PLANNER_DOC_ID = "default"
        const val BAG_DOC_ID = "default"
    }
}
