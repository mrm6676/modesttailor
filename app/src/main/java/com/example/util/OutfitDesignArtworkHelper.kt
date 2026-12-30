package com.example.util

import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.InventoryItem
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
        ArtworkTemplate(
            resId = R.drawable.img_design_girls_winter_camel_1798627428948,
            isStarterSample = false,
            audienceTags = setOf("girls", "teens"),
            primaryKeywords = listOf(
                "girls", "girl", "plaid", "tartan", "winter skirt", "skirt set", "2-piece",
                "two-piece", "cable-knit", "camel", "wool-blend", "cozy winter"
            ),
            secondaryKeywords = listOf("winter", "sweater", "pleated", "maxi skirt", "warm", "school", "autumn")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_girls_winter_mauve_1798627430214,
            isStarterSample = false,
            audienceTags = setOf("girls", "teens"),
            primaryKeywords = listOf(
                "girls", "girl", "corduroy", "berry", "dusty mauve", "ribbed knit",
                "winter skirt", "skirt set", "2-piece", "two-piece", "tiered"
            ),
            secondaryKeywords = listOf("winter", "rosewood", "mauve", "cozy", "pullover", "maxi skirt", "warm")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_sage_velvet_abaya_v2_1798627442326,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "velvet-cuff", "velvet abaya", "closed abaya", "sage olive abaya",
                "sage abaya", "olive abaya", "winter abaya", "crepe abaya"
            ),
            secondaryKeywords = listOf("abaya", "sage", "olive", "velvet", "winter", "modest", "crepe", "eid")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_pearl_bisht_abaya_1798627430544,
            isStarterSample = false,
            audienceTags = setOf("ladies"),
            primaryKeywords = listOf(
                "bisht", "pearl-cuff", "pearl abaya", "beaded abaya", "taupe-espresso",
                "evening abaya", "occasion abaya", "open bisht"
            ),
            secondaryKeywords = listOf("abaya", "pearl", "champagne", "taupe", "espresso", "wedding", "eid", "festive")
        ),
        ArtworkTemplate(
            resId = R.drawable.img_design_mauve_pleated_set,
            isStarterSample = false,
            audienceTags = setOf("ladies", "teens"),
            primaryKeywords = listOf(
                "dusty mauve satin", "bishop blouse", "pleated maxi set", "accordion-pleated",
                "mauve set", "mauve satin"
            ),
            secondaryKeywords = listOf("mauve", "rosewood", "pleated", "satin", "blouse", "skirt", "hijab", "studio")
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

    @DrawableRes
    fun resolveInventoryItemImage(item: InventoryItem): Int {
        val nameLower = item.name.lowercase().trim()
        when {
            nameLower.contains("rosewood") && (nameLower.contains("skirt") || nameLower.contains("satin")) ->
                return R.drawable.img_design_rosewood_satin_1795595866206
            nameLower.contains("silk ivory") && nameLower.contains("blouse") ->
                return R.drawable.monochrome_ivory_1797421691478
            nameLower.contains("sage") && nameLower.contains("trench") ->
                return R.drawable.img_design_sage_trench_1795595866152
            nameLower.contains("champagne") && (nameLower.contains("hijab") || nameLower.contains("shawl")) ->
                return R.drawable.champagne_kaftan_1797421692630
            nameLower.contains("chambray") && nameLower.contains("peter-pan") ->
                return R.drawable.img_design_girls_garden_1795595867765
            nameLower.contains("girls") && (nameLower.contains("cardigan") || nameLower.contains("pointelle")) ->
                return R.drawable.girls_pastel_spring_1797421692893
            nameLower.contains("teens") && nameLower.contains("denim") ->
                return R.drawable.img_design_teens_denim_1795595867918
            nameLower.contains("espresso") && nameLower.contains("abaya") && !nameLower.contains("bisht") && !nameLower.contains("pearl") ->
                return R.drawable.img_design_espresso_abaya_1795595866796
            nameLower.contains("girls") && nameLower.contains("plaid") ->
                return R.drawable.img_design_girls_winter_camel_1798627428948
            nameLower.contains("girls") && nameLower.contains("corduroy") ->
                return R.drawable.img_design_girls_winter_mauve_1798627430214
            nameLower.contains("sage olive") && nameLower.contains("abaya") ->
                return R.drawable.img_design_sage_velvet_abaya_v2_1798627442326
            nameLower.contains("bisht") && nameLower.contains("abaya") ->
                return R.drawable.img_design_pearl_bisht_abaya_1798627430544
            nameLower.contains("dusty mauve") && nameLower.contains("bishop") ->
                return R.drawable.img_design_mauve_pleated_set
        }

        return resolveByAttributes(
            title = item.name,
            audience = item.audience,
            occasion = item.category,
            trendHighlight = item.trendTag,
            pieces = listOfNotNull(
                item.category.takeIf { it.isNotBlank() },
                item.color.takeIf { it.isNotBlank() },
                item.boutiqueName.takeIf { it.isNotBlank() }
            ),
            stylingNotes = item.coverageSummary,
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
