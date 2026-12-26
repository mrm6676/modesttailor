package com.example.util

import com.example.data.model.FashionCatalogConstants
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import kotlin.math.roundToInt

data class ColorDistributionEntry(
    val colorName: String,
    val count: Int,
    val percentage: Int
)

data class BoutiqueBreakdownEntry(
    val boutiqueName: String,
    val favoriteCount: Int,
    val otherCount: Int
) {
    val totalCount: Int get() = favoriteCount + otherCount
}

data class ClosetAnalyticsSummary(
    val colorDistribution: List<ColorDistributionEntry>,
    val boutiqueBreakdown: List<BoutiqueBreakdownEntry>,
    val topColor: String?,
    val topFavoriteBoutique: String?
)

object ClosetAnalyticsHelper {

    private data class ColorRule(
        val canonicalName: String,
        val regex: Regex
    )

    private val COLOR_RULES = listOf(
        ColorRule("Rosewood", Regex("""\brosewood\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Silk Ivory", Regex("""\b(?:silk ivory|ivory|cream)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Sage Olive", Regex("""\b(?:sage olive|sage|olive)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Warm Camel", Regex("""\b(?:warm camel|camel|khaki|tan)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Dusty Mauve", Regex("""\b(?:dusty mauve|dusty rose|mauve|blush)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Chambray Blue", Regex("""\b(?:chambray blue|chambray|denim|navy|blue)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Espresso", Regex("""\b(?:espresso|chocolate|mocha)\b""", RegexOption.IGNORE_CASE)),
        ColorRule("Champagne Gold", Regex("""\b(?:champagne gold|champagne|gold|brass)\b""", RegexOption.IGNORE_CASE))
    )

    fun analyzeCloset(
        outfits: List<SavedOutfit>,
        inventory: List<InventoryItem> = emptyList()
    ): ClosetAnalyticsSummary {
        if (outfits.isEmpty()) {
            return ClosetAnalyticsSummary(
                colorDistribution = emptyList(),
                boutiqueBreakdown = emptyList(),
                topColor = null,
                topFavoriteBoutique = null
            )
        }

        val referenceCatalog = (inventory + FashionCatalogConstants.starterBoutiqueItems("ref", ""))
            .distinctBy { it.name.trim().lowercase() }

        val colorCounts = linkedMapOf<String, Int>()
        val boutiqueCounts = linkedMapOf<String, Pair<Int, Int>>() // fav to other

        for (outfit in outfits) {
            // 1. Extract unique palette colors represented in this saved outfit
            val outfitColors = linkedSetOf<String>()

            for (piece in outfit.matchedPieces) {
                val matchedItem = SizeMatchingHelper.findMatchingInventoryItem(piece, referenceCatalog)
                val itemColor = matchedItem?.color?.trim().orEmpty()
                if (itemColor.isNotEmpty()) {
                    outfitColors.add(itemColor)
                }
            }

            val corpus = buildString {
                append(outfit.title).append(' ')
                append(outfit.trendHighlight).append(' ')
                append(outfit.stylingNotes).append(' ')
                append(outfit.matchedPieces.joinToString(" "))
            }
            for (rule in COLOR_RULES) {
                if (rule.regex.containsMatchIn(corpus)) {
                    outfitColors.add(rule.canonicalName)
                }
            }
            if (outfitColors.isEmpty()) {
                outfitColors.add("Warm Neutrals")
            }

            for (color in outfitColors) {
                colorCounts[color] = (colorCounts[color] ?: 0) + 1
            }

            // 2. Track boutique representation & favorite pins
            val sources = outfit.boutiqueSources
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .distinct()
                .ifEmpty { listOf("Local Atelier") }

            for (boutique in sources) {
                val (prevFav, prevOther) = boutiqueCounts[boutique] ?: (0 to 0)
                boutiqueCounts[boutique] = if (outfit.favorite) {
                    (prevFav + 1) to prevOther
                } else {
                    prevFav to (prevOther + 1)
                }
            }
        }

        val totalColorHits = colorCounts.values.sum().coerceAtLeast(1)
        val colorEntries = colorCounts.entries
            .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
            .map { (name, count) ->
                ColorDistributionEntry(
                    colorName = name,
                    count = count,
                    percentage = ((count * 100.0) / totalColorHits).roundToInt()
                )
            }

        val boutiqueEntries = boutiqueCounts.entries
            .map { (name, counts) ->
                BoutiqueBreakdownEntry(
                    boutiqueName = name,
                    favoriteCount = counts.first,
                    otherCount = counts.second
                )
            }
            .sortedWith(
                compareByDescending<BoutiqueBreakdownEntry> { it.favoriteCount }
                    .thenByDescending { it.totalCount }
                    .thenBy { it.boutiqueName }
            )

        return ClosetAnalyticsSummary(
            colorDistribution = colorEntries,
            boutiqueBreakdown = boutiqueEntries,
            topColor = colorEntries.firstOrNull()?.colorName,
            topFavoriteBoutique = boutiqueEntries.firstOrNull { it.favoriteCount > 0 }?.boutiqueName
                ?: boutiqueEntries.firstOrNull()?.boutiqueName
        )
    }

    /**
     * Checks whether a garment's color label matches a selected palette hue.
     * Supports exact case-insensitive matches, substring fallback, and canonical
     * color family aliases (e.g. "Olive" matches "Sage Olive").
     */
    fun matchesColorFilter(itemColor: String, selectedColor: String): Boolean {
        val target = selectedColor.trim()
        if (target.isEmpty()) return true
        val actual = itemColor.trim()
        if (actual.isEmpty()) return false
        if (actual.equals(target, ignoreCase = true)) return true
        if (actual.contains(target, ignoreCase = true) || target.contains(actual, ignoreCase = true)) {
            return true
        }
        val targetRule = COLOR_RULES.firstOrNull { it.canonicalName.equals(target, ignoreCase = true) }
        if (targetRule != null && targetRule.regex.containsMatchIn(actual)) {
            return true
        }
        return false
    }

    fun matchesAnyColor(itemColor: String, selectedColors: Collection<String>): Boolean {
        if (selectedColors.isEmpty()) return true
        return selectedColors.any { matchesColorFilter(itemColor, it) }
    }

    /**
     * Returns the canonical atelier palette followed by any additional unique custom
     * hues discovered in the given inventory items.
     */
    fun buildInventoryColorOptions(inventory: List<InventoryItem>): List<String> {
        val options = linkedMapOf<String, String>()
        for (color in FashionCatalogConstants.COLOR_PALETTE) {
            options[color.lowercase()] = color
        }
        for (item in inventory) {
            val cleaned = item.color.trim()
            if (cleaned.isNotEmpty()) {
                val matchedCanonical = options.keys.any { existingKey ->
                    matchesColorFilter(cleaned, options[existingKey].orEmpty())
                }
                if (!matchedCanonical) {
                    options[cleaned.lowercase()] = cleaned
                }
            }
        }
        return options.values.toList()
    }
}
