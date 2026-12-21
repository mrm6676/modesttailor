package com.example.data.ai

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.util.Log
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import com.example.data.model.StyleProfile
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ImagePart
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

enum class TryOnMode {
    MY_PHOTO,
    STUDIO_MODEL
}

sealed interface TryOnTarget {
    val id: String
    val title: String
    val audience: String
    val subtitle: String
    val coverageSummary: String
    val pieces: List<String>
    val boutiques: List<String>
    val colorOrTrendHint: String

    data class OutfitTarget(
        override val id: String,
        override val title: String,
        override val audience: String,
        override val subtitle: String,
        override val coverageSummary: String,
        override val pieces: List<String>,
        override val boutiques: List<String>,
        override val colorOrTrendHint: String,
        val stylingNotes: String = ""
    ) : TryOnTarget

    data class GarmentTarget(
        override val id: String,
        override val title: String,
        override val audience: String,
        override val subtitle: String,
        override val coverageSummary: String,
        override val pieces: List<String>,
        override val boutiques: List<String>,
        override val colorOrTrendHint: String,
        val category: String = "",
        val sizeRange: String = ""
    ) : TryOnTarget
}

fun AiCuratedOutfit.toTryOnTarget(idHint: String = title): TryOnTarget.OutfitTarget =
    TryOnTarget.OutfitTarget(
        id = idHint,
        title = title,
        audience = audience.ifBlank { "Ladies" },
        subtitle = occasion.ifBlank { "Curated Edit" },
        coverageSummary = coverageVerification,
        pieces = matchedPieces,
        boutiques = boutiqueSources,
        colorOrTrendHint = trendHighlight,
        stylingNotes = stylingNotes
    )

fun SavedOutfit.toTryOnTarget(): TryOnTarget.OutfitTarget =
    TryOnTarget.OutfitTarget(
        id = id,
        title = title,
        audience = audience.ifBlank { "Ladies" },
        subtitle = occasion.ifBlank { "Saved Look" },
        coverageSummary = coverageVerification,
        pieces = matchedPieces,
        boutiques = boutiqueSources,
        colorOrTrendHint = trendHighlight,
        stylingNotes = stylingNotes
    )

fun InventoryItem.toTryOnTarget(): TryOnTarget.GarmentTarget =
    TryOnTarget.GarmentTarget(
        id = id,
        title = name,
        audience = audience.ifBlank { "Ladies" },
        subtitle = listOfNotNull(
            category.takeIf { it.isNotBlank() },
            boutiqueName.takeIf { it.isNotBlank() }
        ).joinToString(" • "),
        coverageSummary = coverageSummary,
        pieces = listOf(name),
        boutiques = listOfNotNull(boutiqueName.takeIf { it.isNotBlank() }),
        colorOrTrendHint = listOfNotNull(
            color.takeIf { it.isNotBlank() },
            trendTag.takeIf { it.isNotBlank() }
        ).joinToString(" • "),
        category = category,
        sizeRange = sizeRange
    )

object VirtualTryOnPromptBuilder {
    fun buildTryOnPrompt(
        target: TryOnTarget,
        mode: TryOnMode,
        hasGarmentReference: Boolean,
        profile: StyleProfile?,
        customTweakNote: String
    ): String = buildString {
        if (mode == TryOnMode.MY_PHOTO) {
            appendLine("Virtual modest fashion try-on photo edit.")
            appendLine("Preserve the exact person from the first photo: keep their face, identity, expression, skin tone, hair or hijab placement, pose, proportions, and background naturally unchanged.")
            if (hasGarmentReference) {
                appendLine("Dress the person in the garment shown in the second reference photo, seamlessly blended with realistic fabric drape, lighting, and shadows matching the first photo.")
            } else {
                appendLine("Realistically replace only their outfit so they are wearing the modest fashion ensemble described below, with natural fabric folds, drape, shadows, and lighting matching the first photo.")
            }
        } else {
            appendLine("High-resolution editorial modest fashion lookbook photograph, full-body portrait framed cleanly from head to shoes in a softly lit warm ivory minimalist boutique atelier studio.")
            val wearerDesc = when {
                target.audience.contains("Girls", ignoreCase = true) && !target.audience.contains("Ladies", ignoreCase = true) ->
                    "A young girl wearing age-appropriate modest fashion"
                target.audience.contains("Teens", ignoreCase = true) && !target.audience.contains("Ladies", ignoreCase = true) ->
                    "A teenage modest fashion model"
                else -> "A poised modest fashion model"
            }
            appendLine("$wearerDesc wearing the ensemble described below.")
            if (hasGarmentReference) {
                appendLine("Match the silhouette, texture, and color of the garment shown in the attached reference photo.")
            }
        }

        appendLine()
        appendLine("=== TARGET ENSEMBLE ===")
        appendLine("Title: ${target.title}")
        appendLine("Wearer: ${target.audience}")
        if (target.subtitle.isNotBlank()) {
            appendLine("Context: ${target.subtitle}")
        }
        if (target.pieces.isNotEmpty()) {
            appendLine("Pieces to render: ${target.pieces.joinToString(", ")}")
        }
        if (target.colorOrTrendHint.isNotBlank()) {
            appendLine("Color / Trend Direction: ${target.colorOrTrendHint}")
        }
        if (target is TryOnTarget.OutfitTarget && target.stylingNotes.isNotBlank()) {
            appendLine("Styling Notes: ${target.stylingNotes}")
        }

        appendLine()
        appendLine("=== MODEST COVERAGE REQUIREMENTS (STRICT) ===")
        val neckline = profile?.necklineRule?.takeIf { it.isNotBlank() } ?: "High collarbone / mock-neck coverage"
        val sleeves = profile?.sleeveRule?.takeIf { it.isNotBlank() } ?: "Full wrist-length sleeves"
        val hemline = profile?.hemlineRule?.takeIf { it.isNotBlank() } ?: "Ankle / maxi length"
        val fit = profile?.fitRule?.takeIf { it.isNotBlank() } ?: "Relaxed, non-clingy tailored drape"
        appendLine("- Neckline: $neckline")
        appendLine("- Sleeves: $sleeves")
        appendLine("- Hemline: $hemline")
        appendLine("- Silhouette & Fit: $fit")
        appendLine("- Fabrics must appear completely opaque and modest (add a matching inner slip/base layer if the garment looks lightweight).")
        if (profile?.hijabFriendly == true && !target.audience.equals("Girls", ignoreCase = true)) {
            appendLine("- Coordinate an opaque matching hijab/headscarf drape cleanly around the neckline.")
        }
        if (target.coverageSummary.isNotBlank()) {
            appendLine("- Piece Coverage Verification: ${target.coverageSummary}")
        }

        if (customTweakNote.isNotBlank()) {
            appendLine()
            appendLine("=== USER STYLING TWEAK ===")
            appendLine(customTweakNote.trim())
        }

        appendLine()
        appendLine("Photorealistic editorial finish. No text overlays, no watermarks, no split collages, no extra logos.")
    }.trim()
}

interface TryOnGenerator {
    suspend fun generateTryOn(
        target: TryOnTarget,
        mode: TryOnMode,
        userPhoto: Bitmap?,
        garmentReferencePhoto: Bitmap?,
        profile: StyleProfile?,
        customTweakNote: String
    ): Bitmap
}

class VirtualTryOnService : TryOnGenerator {

    // Lazy initialization ensures Firebase.ai is only evaluated upon first try-on inference
    private val imageModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = IMAGE_MODEL_NAME,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.IMAGE)
            }
        )
    }

    override suspend fun generateTryOn(
        target: TryOnTarget,
        mode: TryOnMode,
        userPhoto: Bitmap?,
        garmentReferencePhoto: Bitmap?,
        profile: StyleProfile?,
        customTweakNote: String
    ): Bitmap {
        if (mode == TryOnMode.MY_PHOTO && userPhoto == null) {
            throw IllegalArgumentException("Please select a photo of yourself first, or switch to Studio Preview mode.")
        }

        val promptText = VirtualTryOnPromptBuilder.buildTryOnPrompt(
            target = target,
            mode = mode,
            hasGarmentReference = garmentReferencePhoto != null,
            profile = profile,
            customTweakNote = customTweakNote
        )

        val requestContent = withContext(Dispatchers.IO) {
            val scaledUser = userPhoto?.let { scaleBitmapSafely(it, MAX_INPUT_EDGE_PX) }
            val scaledGarment = garmentReferencePhoto?.let { scaleBitmapSafely(it, MAX_INPUT_EDGE_PX) }
            content {
                if (mode == TryOnMode.MY_PHOTO && scaledUser != null) {
                    image(scaledUser)
                }
                if (scaledGarment != null) {
                    image(scaledGarment)
                }
                text(promptText)
            }
        }

        return try {
            val response = imageModel.generateContent(requestContent)
            val imagePart = response.candidates.firstOrNull()
                ?.content?.parts?.filterIsInstance<ImagePart>()
                ?.firstOrNull()
            imagePart?.image
                ?: throw IllegalStateException("The try-on model did not return an image. Please try adjusting your photo or styling note.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Virtual try-on image generation failed", e)
            throw e
        }
    }

    private fun scaleBitmapSafely(source: Bitmap, maxEdge: Int): Bitmap {
        val width = source.width
        val height = source.height
        if (width <= maxEdge && height <= maxEdge) return source
        val ratio = width.toFloat() / height.toFloat()
        val (targetW, targetH) = if (width >= height) {
            maxEdge to (maxEdge / ratio).toInt().coerceAtLeast(1)
        } else {
            (maxEdge * ratio).toInt().coerceAtLeast(1) to maxEdge
        }
        return Bitmap.createScaledBitmap(source, targetW, targetH, true)
    }

    companion object {
        private const val TAG = "VirtualTryOnService"
        private const val IMAGE_MODEL_NAME = "gemini-nano-banana-2.1"
        private const val MAX_INPUT_EDGE_PX = 1024

        suspend fun createTryOnShareIntent(
            context: Context,
            bitmap: Bitmap,
            targetTitle: String
        ): Intent = withContext(Dispatchers.IO) {
            val shareDir = File(context.cacheDir, "shared_outfits").apply { mkdirs() }
            val outFile = File(shareDir, "modest_tryon_${System.currentTimeMillis()}.png")
            FileOutputStream(outFile).use { stream ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, stream)
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile
            )
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_SUBJECT, "Virtual Try-On: $targetTitle")
                putExtra(Intent.EXTRA_TEXT, "Styled with Modest Tailor Virtual Try-On — $targetTitle")
                putExtra(Intent.EXTRA_STREAM, uri)
                clipData = ClipData.newRawUri(targetTitle, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            Intent.createChooser(
                sendIntent,
                context.getString(R.string.try_on_share_chooser_title)
            )
        }
    }
}
