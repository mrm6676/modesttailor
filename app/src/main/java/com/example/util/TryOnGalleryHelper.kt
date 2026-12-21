package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import com.example.data.ai.TryOnMode
import com.example.data.ai.TryOnTarget
import com.example.data.model.SavedTryOnLook
import com.google.firebase.Timestamp
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Compresses and decodes virtual try-on thumbnails so saved looks fit safely
 * inside Firestore documents (< 1 MB limit) and SharedPreferences guest storage.
 */
object TryOnImageCodec {
    private const val MAX_ENCODED_BYTES = 135_000
    private const val MIN_QUALITY = 42

    fun encodeBitmapToBase64(
        bitmap: Bitmap,
        maxEdge: Int = 560,
        initialQuality: Int = 78
    ): String {
        val scaled = scaleDownIfNeeded(bitmap, maxEdge)
        var quality = initialQuality.coerceIn(MIN_QUALITY, 92)
        var bytes = compressJpeg(scaled, quality)
        while (bytes.size > MAX_ENCODED_BYTES && quality > MIN_QUALITY) {
            quality = (quality - 10).coerceAtLeast(MIN_QUALITY)
            bytes = compressJpeg(scaled, quality)
        }
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }

    fun decodeBase64ToBitmap(base64: String): Bitmap? {
        if (base64.isBlank()) return null
        return runCatching {
            val decoded = Base64.decode(base64, Base64.NO_WRAP)
            BitmapFactory.decodeByteArray(decoded, 0, decoded.size)
        }.getOrNull()
    }

    private fun scaleDownIfNeeded(bitmap: Bitmap, maxEdge: Int): Bitmap {
        val w = bitmap.width
        val h = bitmap.height
        val longest = max(w, h)
        if (longest <= maxEdge || w <= 0 || h <= 0) return bitmap
        val ratio = maxEdge.toFloat() / longest.toFloat()
        val targetW = (w * ratio).roundToInt().coerceAtLeast(1)
        val targetH = (h * ratio).roundToInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(bitmap, targetW, targetH, true)
    }

    private fun compressJpeg(bitmap: Bitmap, quality: Int): ByteArray {
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, stream)
        return stream.toByteArray()
    }
}

fun SavedTryOnLook.toTryOnTarget(): TryOnTarget = TryOnTarget.OutfitTarget(
    id = id.ifBlank { title },
    title = title.ifBlank { "Saved Try-On Look" },
    audience = audience.ifBlank { "Ladies" },
    subtitle = targetSubtitle.ifBlank { "Try-On Gallery" },
    coverageSummary = coverageSummary,
    pieces = pieces,
    boutiques = emptyList(),
    colorOrTrendHint = "",
    stylingNotes = tweakNote
)

fun SavedTryOnLook.displayDateLabel(): String {
    val date = createdAt?.toDate() ?: return "Saved recently"
    return SimpleDateFormat("MMM d", Locale.getDefault()).format(date)
}

fun SavedTryOnLook.displayModeLabel(): String {
    return if (mode.equals(TryOnMode.MY_PHOTO.name, ignoreCase = true)) {
        "My Photo"
    } else {
        "Studio Preview"
    }
}

interface TryOnGalleryStore {
    fun load(): List<SavedTryOnLook>
    fun save(looks: List<SavedTryOnLook>)
}

class InMemoryTryOnGalleryStore(
    initial: List<SavedTryOnLook> = emptyList()
) : TryOnGalleryStore {
    private var cached: List<SavedTryOnLook> = initial
    override fun load(): List<SavedTryOnLook> = cached
    override fun save(looks: List<SavedTryOnLook>) {
        cached = looks
    }
}

class SharedPreferencesTryOnGalleryStore(
    context: Context,
    scopeKey: String
) : TryOnGalleryStore {
    private val prefs = context.applicationContext.getSharedPreferences(
        "modest_tailor_try_on_gallery_$scopeKey",
        Context.MODE_PRIVATE
    )

    override fun load(): List<SavedTryOnLook> {
        val raw = prefs.getString(KEY_LOOKS, null).orEmpty()
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val piecesArray = obj.optJSONArray("pieces") ?: JSONArray()
                    val piecesList = buildList {
                        for (j in 0 until piecesArray.length()) {
                            piecesArray.optString(j).takeIf { it.isNotBlank() }?.let(::add)
                        }
                    }
                    val createdMillis = obj.optLong("createdAtMillis", 0L)
                    val ts = if (createdMillis > 0L) Timestamp(Date(createdMillis)) else null
                    add(
                        SavedTryOnLook(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", "guest"),
                            title = obj.optString("title", "Saved Try-On Look"),
                            audience = obj.optString("audience", "Ladies"),
                            targetSubtitle = obj.optString("targetSubtitle"),
                            mode = obj.optString("mode", TryOnMode.STUDIO_MODEL.name),
                            coverageSummary = obj.optString("coverageSummary"),
                            tweakNote = obj.optString("tweakNote"),
                            pieces = piecesList,
                            imageBase64 = obj.optString("imageBase64"),
                            createdAt = ts,
                            updatedAt = ts
                        )
                    )
                }
            }.sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
        }.getOrDefault(emptyList())
    }

    override fun save(looks: List<SavedTryOnLook>) {
        val capped = looks.take(MAX_GUEST_LOOKS)
        val array = JSONArray()
        capped.forEach { look ->
            val obj = JSONObject()
                .put("id", look.id)
                .put("userId", look.userId)
                .put("title", look.title)
                .put("audience", look.audience)
                .put("targetSubtitle", look.targetSubtitle)
                .put("mode", look.mode)
                .put("coverageSummary", look.coverageSummary)
                .put("tweakNote", look.tweakNote)
                .put("pieces", JSONArray(look.pieces))
                .put("imageBase64", look.imageBase64)
                .put("createdAtMillis", look.createdAt?.toDate()?.time ?: System.currentTimeMillis())
            array.put(obj)
        }
        prefs.edit().putString(KEY_LOOKS, array.toString()).apply()
    }

    private companion object {
        const val KEY_LOOKS = "saved_try_on_looks_json"
        const val MAX_GUEST_LOOKS = 18
    }
}
