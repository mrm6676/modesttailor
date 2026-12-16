package com.example.util

import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.SavedOutfit

object OutfitDesignArtworkHelper {

    private data class ArtworkTemplate(
        @DrawableRes val resId: Int,
        val isStarterSample: Boolean,
        val audienceTags: Set<String>,
        val primaryKeywords: List<String>,
        val secondaryKeywords: List<String> = emptyList()
    )

    private val artworkCatalog: List<ArtworkTemplate> = listOf(
        // Bespoke non-sample artwork generated for tailored notes, fabrics, palettes & seasons
        ArtworkTemplate(
            resId = R.drawable.camel_wool_coat_1797421691661,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "camel", "warm camel", "wool", "overcoat", "wool coat", "tailored coat",
                "turtleneck", "tailored", "tan", "oat", "sand", "autumn", "crisp autumn"
            ),
            secondaryKeywords = listOf("work", "studio", "office", "trousers", "wide-leg", "layer")
        ),
        ArtworkTemplate(
            resId = R.drawable.monochrome_ivory_1797421691478,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "monochrome", "ivory", "silk ivory", "cream", "ecru", "off-white", "white",
                "linen", "palazzo", "quiet luxury", "minimalist", "co-ord", "tunic"
            ),
            secondaryKeywords = listOf("summer", "sunlit", "spring", "breezy", "relaxed", "modal")
        ),
        ArtworkTemplate(
            resId = R.drawable.dusty_mauve_pleats_1797421691701,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "mauve", "dusty mauve", "dusty rose", "blush", "lilac", "plum", "pink",
                "accordion", "bishop", "chiffon", "romantic", "flowy"
            ),
            secondaryKeywords = listOf("pleated", "satin", "skirt", "blouse", "brunch", "tea", "spring")
        ),
        ArtworkTemplate(
            resId = R.drawable.champagne_kaftan_1797421692630,
            isStarterSample = false,
            audienceTags = setOf("ladies"),
            primaryKeywords = listOf(
                "champagne", "gold", "pearl", "kaftan", "festive", "celebration", "eid",
                "wedding", "gala", "ceremony", "embroidered", "shimmer", "evening"
            ),
            secondaryKeywords = listOf("silk", "occasion", "draped", "formal", "party")
        ),
        ArtworkTemplate(
            resId = R.drawable.winter_knit_coat_1797421706604,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "winter", "knit", "cable-knit", "chunky", "cashmere", "cozy", "taupe",
                "oatmeal", "ribbed", "sweater", "cardigan", "column", "cold"
            ),
            secondaryKeywords = listOf("warm", "layered", "espresso", "cream", "wool")
        ),
        ArtworkTemplate(
            resId = R.drawable.girls_pastel_spring_1797421692893,
            isStarterSample = false,
            audienceTags = setOf("girls", "teens"),
            primaryKeywords = listOf(
                "girl", "girls", "pastel", "floral", "flower", "tiered", "ruffle",
                "blush", "spring", "sunday", "cotton", "playful", "youth", "daughter"
            ),
            secondaryKeywords = listOf("sage", "maxi", "dress", "garden", "brunch", "long-sleeve")
        ),

        // Starter boutique sample artwork
        ArtworkTemplate(
            resId = R.drawable.img_design_rosewood_satin_1795595866206,
            isStarterSample = true,
            audienceTags = setOf("ladies"),
            primaryKeywords = listOf("rosewood", "mock-neck", "burgundy", "wine", "atelier noor"),
            secondaryKeywords = listOf("satin", "pleated", "blouse", "skirt", "studio")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_sage_trench_1795595866152,
            isStarterSample = true,
            audienceTags = setOf("ladies"),
            primaryKeywords = listOf("sage trench", "sage belted", "olive & loom", "utility", "duster", "storm cuff", "olive", "khaki"),
            secondaryKeywords = listOf("trench", "sage", "linen", "everyday")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_espresso_abaya_1795595866796,
            isStarterSample = true,
            audienceTags = setOf("ladies"),
            primaryKeywords = listOf("espresso satin-trimmed", "open abaya", "dar al-harir", "kimono", "abaya", "crepe"),
            secondaryKeywords = listOf("espresso", "evening", "festive", "celebration")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_girls_garden_1795595867765,
            isStarterSample = true,
            audienceTags = setOf("girls"),
            primaryKeywords = listOf("peter-pan", "cottagecore", "pointelle", "little cedar", "chambray tiered"),
            secondaryKeywords = listOf("girls", "garden", "cardigan", "chambray", "brunch")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_teens_denim_1795595867918,
            isStarterSample = true,
            audienceTags = setOf("teens", "ladies"),
            primaryKeywords = listOf("teen", "teens", "denim", "campus", "school", "wide-leg co-ord"),
            secondaryKeywords = listOf("chambray", "tunic", "relaxed")
        )
    )

    @DrawableRes
    fun resolveOutfitImage(
        outfit: AiCuratedOutfit,
        customNote: String = "",
        excludedDrawableIds: Set<Int> = emptySet(),
        preferBespokeNonSample: Boolean = customNote.isNotBlank()
    ): Int {
        return resolveByAttributes(
            title = outfit.title,
            audience = outfit.audience,
            occasion = outfit.occasion,
            trendHighlight = outfit.trendHighlight,
            pieces = outfit.matchedPieces,
            stylingNotes = outfit.stylingNotes,
            customNote = customNote,
            excludedDrawableIds = excludedDrawableIds,
            preferBespokeNonSample = preferBespokeNonSample
        )
    }

    @DrawableRes
    fun resolveOutfitImage(
        outfit: SavedOutfit,
        excludedDrawableIds: Set<Int> = emptySet()
    ): Int {
        return resolveByAttributes(
            title = outfit.title,
            audience = outfit.audience,
            occasion = outfit.occasion,
            trendHighlight = outfit.trendHighlight,
            pieces = outfit.matchedPieces,
            stylingNotes = outfit.stylingNotes,
            excludedDrawableIds = excludedDrawableIds,
            preferBespokeNonSample = false
        )
    }

    /**
     * Resolves distinct, note-aligned drawable resource IDs for a list of outfits so no two
     * sibling cards repeat the same illustration when alternative designs exist.
     */
    fun resolveOutfitImagesForList(
        outfits: List<AiCuratedOutfit>,
        customNote: String = "",
        preferBespokeNonSample: Boolean = true
    ): List<Int> {
        val used = mutableSetOf<Int>()
        return outfits.map { outfit ->
            val resolved = resolveOutfitImage(
                outfit = outfit,
                customNote = customNote,
                excludedDrawableIds = used,
                preferBespokeNonSample = preferBespokeNonSample
            )
            used.add(resolved)
            resolved
        }
    }

    @DrawableRes
    fun resolveByAttributes(
        title: String,
        audience: String,
        occasion: String = "",
        trendHighlight: String = "",
        pieces: List<String> = emptyList(),
        stylingNotes: String = "",
        customNote: String = "",
        excludedDrawableIds: Set<Int> = emptySet(),
        preferBespokeNonSample: Boolean = customNote.isNotBlank()
    ): Int {
        val noteLower = customNote.lowercase().trim()
        val outfitCorpus = buildString {
            append(title).append(' ')
            append(audience).append(' ')
            append(occasion).append(' ')
            append(trendHighlight).append(' ')
            append(stylingNotes).append(' ')
            append(pieces.joinToString(" "))
        }.lowercase()
        val combinedCorpus = "$noteLower $outfitCorpus".trim()
        val audienceLower = audience.lowercase()

        val candidates = artworkCatalog
            .filter { it.resId !in excludedDrawableIds }
            .ifEmpty { artworkCatalog }

        var bestTemplate = candidates.first()
        var bestScore = Int.MIN_VALUE

        for (template in candidates) {
            var score = 0

            // Strong user-note signals
            if (noteLower.isNotBlank()) {
                for (kw in template.primaryKeywords) {
                    if (noteLower.contains(kw)) score += 9
                }
                for (kw in template.secondaryKeywords) {
                    if (noteLower.contains(kw)) score += 4
                }
            }

            // Outfit content & attribute signals
            for (kw in template.primaryKeywords) {
                if (outfitCorpus.contains(kw)) score += 6
            }
            for (kw in template.secondaryKeywords) {
                if (outfitCorpus.contains(kw)) score += 3
            }

            // Audience compatibility
            val matchesAudience = template.audienceTags.any { audienceLower.contains(it) }
            if (matchesAudience) {
                score += 6
            } else if (audienceLower.contains("girls") && !template.audienceTags.contains("girls")) {
                score -= 10
            } else if (audienceLower.contains("ladies") && template.audienceTags == setOf("girls")) {
                score -= 8
            }

            // Prioritize fresh non-sample artwork when tailored notes or bespoke generation are active,
            // unless the text explicitly matches a starter sample garment name.
            val explicitSampleMention = template.isStarterSample &&
                template.primaryKeywords.any { combinedCorpus.contains(it) }
            if (preferBespokeNonSample && !template.isStarterSample) {
                score += 5
            } else if (explicitSampleMention) {
                score += 4
            }

            if (score > bestScore) {
                bestScore = score
                bestTemplate = template
            }
        }

        return bestTemplate.resId
    }
}
