package com.example.util

import com.example.data.model.FashionCatalogConstants
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import com.example.data.model.StyleProfile

data class SizeFilteredInventory(
    val matchingItems: List<InventoryItem>,
    val excludedItems: List<InventoryItem>
)

object SizeMatchingHelper {

    private val LETTER_SIZE_RANK = mapOf(
        "XXS" to 0,
        "XS" to 1,
        "S" to 2,
        "SM" to 2,
        "M" to 3,
        "MD" to 3,
        "L" to 4,
        "LG" to 4,
        "XL" to 5,
        "XXL" to 6,
        "2XL" to 6,
        "XXXL" to 7,
        "3XL" to 7,
        "1X" to 5,
        "2X" to 6,
        "3X" to 7
    )

    private val RANGE_REGEX = Regex(
        """([A-Za-z0-9]+)\s*(?:-|to|–|—)\s*([A-Za-z0-9]+)"""
    )
    private val NUMBER_REGEX = Regex("""\d+""")

    fun partitionInventoryBySize(
        items: List<InventoryItem>,
        profile: StyleProfile
    ): SizeFilteredInventory {
        val matching = mutableListOf<InventoryItem>()
        val excluded = mutableListOf<InventoryItem>()
        for (item in items) {
            if (item.matchesSavedSizes(profile)) {
                matching.add(item)
            } else {
                excluded.add(item)
            }
        }
        return SizeFilteredInventory(
            matchingItems = matching,
            excludedItems = excluded
        )
    }

    fun partitionInventoryBySizeAndCoverage(
        items: List<InventoryItem>,
        profile: StyleProfile
    ): SizeFilteredInventory {
        val matching = mutableListOf<InventoryItem>()
        val excluded = mutableListOf<InventoryItem>()
        for (item in items) {
            if (item.matchesSavedSizes(profile) && item.matchesCoverageRequirements(profile)) {
                matching.add(item)
            } else {
                excluded.add(item)
            }
        }
        return SizeFilteredInventory(
            matchingItems = matching,
            excludedItems = excluded
        )
    }

    fun InventoryItem.matchesCoverageRequirements(profile: StyleProfile): Boolean {
        val cat = category.trim()
        if (cat.equals("Headwear & Accessory", ignoreCase = true)) {
            return profile.hijabFriendly
        }

        val summary = coverageSummary.trim().lowercase()
        if (summary.isBlank()) return true

        // Neckline check
        val neckPref = profile.necklineRule.lowercase()
        if (neckPref.contains("high") || neckPref.contains("mock") || neckPref.contains("crew")) {
            val hasLowNeck = summary.contains("low neck") ||
                summary.contains("v-neck") ||
                summary.contains("plunge") ||
                summary.contains("strapless")
            if (hasLowNeck) return false
        }

        // Sleeve check
        val sleevePref = profile.sleeveRule.lowercase()
        if (sleevePref.contains("full") || sleevePref.contains("wrist") || sleevePref.contains("long")) {
            val hasShortSleeve = summary.contains("sleeveless") ||
                summary.contains("short sleeve") ||
                summary.contains("cap sleeve")
            if (hasShortSleeve) return false
        }

        // Hemline check for bottoms, dresses, co-ords, and outerwear
        if (cat in setOf("Bottom", "Dress & Abaya", "Set & Co-ord", "Outerwear")) {
            val hemPref = profile.hemlineRule.lowercase()
            val isFloorOnlyPref = hemPref.contains("floor") && !hemPref.contains("ankle")
            if (isFloorOnlyPref) {
                val isMidiOrKnee = summary.contains("midi") || summary.contains("knee")
                if (isMidiOrKnee) return false
                // Floor-length strict filter prefers floor/maxi/full-length silhouettes
                val meetsFloorOrMaxi = summary.contains("floor") ||
                    summary.contains("maxi") ||
                    summary.contains("full-length")
                if (!meetsFloorOrMaxi && (summary.contains("calf") || summary.contains("mid-thigh"))) {
                    return false
                }
            } else if (hemPref.contains("ankle") || hemPref.contains("maxi")) {
                val isShortOrMidi = summary.contains("above knee") ||
                    summary.contains("mini ") ||
                    (summary.contains("midi") && !summary.contains("maxi") && !summary.contains("ankle"))
                if (isShortOrMidi) return false
            }
        }

        return true
    }

    fun InventoryItem.matchesSavedSizes(profile: StyleProfile): Boolean {
        val rawRange = sizeRange.trim()
        if (rawRange.isBlank()) return true

        val normalizedRange = rawRange.lowercase()
        if (
            normalizedRange.contains("one size") ||
            normalizedRange.contains("free size") ||
            normalizedRange.contains("all sizes") ||
            normalizedRange == "os"
        ) {
            return true
        }

        val itemAudience = audience.trim()
        val profileAudience = profile.audience.trim()
        val girlsPref = profile.girlsSize.trim()
        val hasGirlsOrTeensPref = girlsPref.isNotBlank() &&
            !girlsPref.equals("Not Needed", ignoreCase = true)

        if (itemAudience.equals("Girls", ignoreCase = true)) {
            if (!hasGirlsOrTeensPref) {
                return false
            }
            if (girlsPref.startsWith("Teens", ignoreCase = true) &&
                normalizedRange.contains("girls")
            ) {
                return false
            }
            return matchesYouthSize(rawRange, girlsPref)
        }

        if (itemAudience.equals("Teens", ignoreCase = true)) {
            if (girlsPref.startsWith("Teens", ignoreCase = true)) {
                return matchesTeensSize(rawRange, girlsPref)
            }
            if (profileAudience.equals("Teens", ignoreCase = true)) {
                return matchesLadiesSize(rawRange, profile.topSize) ||
                    matchesLadiesSize(rawRange, profile.bottomSize)
            }
            if (!hasGirlsOrTeensPref && profileAudience.equals("Ladies", ignoreCase = true)) {
                return false
            }
            return matchesYouthSize(rawRange, girlsPref) ||
                matchesLadiesSize(rawRange, profile.topSize)
        }

        // Ladies items
        if (profileAudience.equals("Girls", ignoreCase = true)) {
            return false
        }

        // Check abaya/dress length ranges like "52 - 58 Length" or "54"
        if (isAbayaLengthRange(rawRange)) {
            return matchesAbayaLength(rawRange, profile.dressAbayaLength)
        }

        return when (category.trim()) {
            "Bottom" -> matchesLadiesSize(rawRange, profile.bottomSize)
            "Top", "Outerwear" -> matchesLadiesSize(rawRange, profile.topSize)
            "Set & Co-ord", "Dress & Abaya" -> {
                matchesLadiesSize(rawRange, profile.topSize) ||
                    matchesLadiesSize(rawRange, profile.bottomSize)
            }
            else -> true
        }
    }

    private fun isAbayaLengthRange(rawRange: String): Boolean {
        val lower = rawRange.lowercase()
        if (lower.contains("length") || lower.contains("\"")) return true
        val nums = NUMBER_REGEX.findAll(rawRange).mapNotNull { it.value.toIntOrNull() }.toList()
        return nums.isNotEmpty() && nums.all { it in 46..66 }
    }

    private fun matchesAbayaLength(rawRange: String, savedLengthRaw: String): Boolean {
        val targetLength = NUMBER_REGEX.find(savedLengthRaw)?.value?.toIntOrNull() ?: return true
        val rangeMatch = RANGE_REGEX.find(rawRange)
        if (rangeMatch != null) {
            val start = rangeMatch.groupValues[1].toIntOrNull()
            val end = rangeMatch.groupValues[2].toIntOrNull()
            if (start != null && end != null) {
                val low = minOf(start, end)
                val high = maxOf(start, end)
                return targetLength in low..high
            }
        }
        val nums = NUMBER_REGEX.findAll(rawRange).mapNotNull { it.value.toIntOrNull() }.toList()
        return nums.isEmpty() || targetLength in nums
    }

    private fun matchesYouthSize(rawRange: String, savedYouthSize: String): Boolean {
        val savedNums = NUMBER_REGEX.findAll(savedYouthSize).mapNotNull { it.value.toIntOrNull() }.toList()
        val itemRangeMatch = RANGE_REGEX.find(rawRange)
        if (savedNums.isNotEmpty() && itemRangeMatch != null) {
            val start = itemRangeMatch.groupValues[1].toIntOrNull()
            val end = itemRangeMatch.groupValues[2].toIntOrNull()
            if (start != null && end != null) {
                val itemMin = minOf(start, end)
                val itemMax = maxOf(start, end)
                val savedMin = savedNums.min()
                val savedMax = savedNums.max()
                return savedMax >= itemMin && savedMin <= itemMax
            }
        }
        val itemNums = NUMBER_REGEX.findAll(rawRange).mapNotNull { it.value.toIntOrNull() }.toList()
        if (savedNums.isNotEmpty() && itemNums.isNotEmpty()) {
            return savedNums.any { it in itemNums }
        }
        return false
    }

    private fun matchesTeensSize(rawRange: String, savedTeensSize: String): Boolean {
        val cleanSavedLetter = savedTeensSize.uppercase()
            .removePrefix("TEENS")
            .trim()
        return matchesLadiesSize(rawRange, cleanSavedLetter)
    }

    internal fun matchesLadiesSize(rawRange: String, savedSizeRaw: String): Boolean {
        val targetRanks = resolveTargetRanks(savedSizeRaw)
        if (targetRanks.isEmpty()) return true

        val cleanedRange = rawRange.uppercase()
            .replace("TEENS", "")
            .replace("LADIES", "")
            .trim()

        val rangeMatch = RANGE_REGEX.find(cleanedRange)
        if (rangeMatch != null) {
            val startToken = rangeMatch.groupValues[1].trim()
            val endToken = rangeMatch.groupValues[2].trim()
            val startRank = LETTER_SIZE_RANK[startToken]
            val endRank = LETTER_SIZE_RANK[endToken]
            if (startRank != null && endRank != null) {
                val low = minOf(startRank, endRank)
                val high = maxOf(startRank, endRank)
                return targetRanks.any { it in low..high }
            }
        }

        // Check discrete size tokens (e.g., "S, M, L" or "M" or "Plus 1X-3X")
        val tokens = Regex("""[A-Z0-9]+""")
            .findAll(cleanedRange)
            .map { it.value }
            .toList()
        val itemRanks = tokens.mapNotNull { LETTER_SIZE_RANK[it] }.toSet()
        if (itemRanks.isNotEmpty()) {
            return targetRanks.any { it in itemRanks }
        }

        return false
    }

    private fun resolveTargetRanks(savedSizeRaw: String): Set<Int> {
        val upper = savedSizeRaw.uppercase().trim()
        if (upper.contains("PLUS") || upper.contains("1X") || upper.contains("2X") || upper.contains("3X")) {
            return setOf(6, 7)
        }
        val single = LETTER_SIZE_RANK[upper]
        if (single != null) return setOf(single)

        val rangeMatch = RANGE_REGEX.find(upper)
        if (rangeMatch != null) {
            val s = LETTER_SIZE_RANK[rangeMatch.groupValues[1]]
            val e = LETTER_SIZE_RANK[rangeMatch.groupValues[2]]
            if (s != null && e != null) {
                return (minOf(s, e)..maxOf(s, e)).toSet()
            }
        }
        return emptySet()
    }

    private val EXPLICIT_LENGTH_RANGE_REGEX = Regex(
        """(?i)\b(50|52|54|56|58|60)\s*[-–—]\s*(50|52|54|56|58|60)\s*(?:"|in(?:ch(?:es)?)?|length)\b"""
    )
    private val EXPLICIT_LENGTH_SINGLE_REGEX = Regex(
        """(?i)(?:\blength\s*:?\s*(50|52|54|56|58|60)\b|\b(50|52|54|56|58|60)\s*(?:"|inches\b|inch\b|in\.?\b|\s*length\b))"""
    )
    private val EXPLICIT_GIRLS_SIZE_REGEX = Regex(
        """(?i)\bgirls\s+(\d+(?:\s*[-–—]\s*\d+)?)\b"""
    )
    private val EXPLICIT_TEENS_SIZE_REGEX = Regex(
        """(?i)\bteens\s+(XXS|XS|S|M|L|XL|XXL|\d+(?:\s*[-–—]\s*\d+)?)\b"""
    )
    private val PAREN_CONTENT_REGEX = Regex("""\(([^)]+)\)""")
    private val EXPLICIT_LETTER_CLAUSE_REGEX = Regex(
        """(?i)(?:^|[\s,/;])((?:Plus\s*)?(?:XXS|XS|S|M|L|XL|XXL|2XL|3XL|1X|2X|3X)(?:\s*[-–—]\s*(?:XXS|XS|S|M|L|XL|XXL|2XL|3XL|1X|2X|3X))?)(?:\s+(top|blouse|shirt|tunic|outerwear|coat|trench|cardigan|jacket|skirt|bottom|trouser|pants|dress|abaya|kaftan|co-ord|set))?(?=$|[\s,/;])"""
    )
    private val STOP_PIECE_WORDS = setOf("set", "and", "with", "the", "for", "open", "long", "trim", "trimmed")

    fun SavedOutfit.matchesExactSizes(
        profile: StyleProfile,
        inventory: List<InventoryItem> = emptyList()
    ): Boolean {
        val outfitAudience = audience.trim()
        val profileAudience = profile.audience.trim()
        val girlsPref = profile.girlsSize.trim()
        val hasYouthPref = girlsPref.isNotBlank() && !girlsPref.equals("Not Needed", ignoreCase = true)

        // 1. Audience compatibility against profile's configured size scopes
        if (outfitAudience.equals("Girls", ignoreCase = true)) {
            if (!hasYouthPref || girlsPref.startsWith("Teens", ignoreCase = true)) {
                return false
            }
        } else if (outfitAudience.equals("Teens", ignoreCase = true)) {
            if (!hasYouthPref && profileAudience.equals("Ladies", ignoreCase = true)) {
                return false
            }
            if (profileAudience.equals("Girls", ignoreCase = true) &&
                !girlsPref.startsWith("Teens", ignoreCase = true)
            ) {
                return false
            }
        } else if (outfitAudience.equals("Ladies", ignoreCase = true)) {
            if (profileAudience.equals("Girls", ignoreCase = true)) {
                return false
            }
        }

        // 2. Build reference catalog (live user inventory takes precedence over starter defaults)
        val referenceCatalog = (inventory + FashionCatalogConstants.starterBoutiqueItems("ref", profile.cityOrArea))
            .distinctBy { it.name.trim().lowercase() }

        // 3. Evaluate explicit size tags in matched pieces & coverage verification
        val textsToInspect = buildList {
            matchedPieces.forEach { add(it to it) }
            if (coverageVerification.isNotBlank()) add(coverageVerification to "")
        }

        for ((rawText, pieceContext) in textsToInspect) {
            if (!matchesExplicitLengths(rawText, profile)) return false
            if (!matchesExplicitYouthTags(rawText, profile, hasYouthPref)) return false
            if (!matchesExplicitLadiesParenTags(rawText, pieceContext, profile, referenceCatalog)) return false
        }

        // 4. Evaluate each paired piece against catalog/inventory size ranges
        for (piece in matchedPieces) {
            val matchedItem = findMatchingInventoryItem(piece, referenceCatalog)
            if (matchedItem != null && !matchedItem.matchesSavedSizes(profile)) {
                return false
            }
        }

        return true
    }

    private fun matchesExplicitLengths(text: String, profile: StyleProfile): Boolean {
        val rangeMatches = EXPLICIT_LENGTH_RANGE_REGEX.findAll(text).toList()
        for (match in rangeMatches) {
            val rangeToken = "${match.groupValues[1]} - ${match.groupValues[2]}"
            if (!matchesAbayaLength(rangeToken, profile.dressAbayaLength)) {
                return false
            }
        }
        val stripped = EXPLICIT_LENGTH_RANGE_REGEX.replace(text, " ")
        for (match in EXPLICIT_LENGTH_SINGLE_REGEX.findAll(stripped)) {
            val len = match.groupValues[1].ifBlank { match.groupValues[2] }
            if (len.isNotBlank() && !matchesAbayaLength(len, profile.dressAbayaLength)) {
                return false
            }
        }
        return true
    }

    private fun matchesExplicitYouthTags(
        text: String,
        profile: StyleProfile,
        hasYouthPref: Boolean
    ): Boolean {
        val girlsPref = profile.girlsSize.trim()
        for (match in EXPLICIT_GIRLS_SIZE_REGEX.findAll(text)) {
            if (!hasYouthPref || girlsPref.startsWith("Teens", ignoreCase = true)) {
                return false
            }
            if (!matchesYouthSize(match.value, girlsPref)) {
                return false
            }
        }
        for (match in EXPLICIT_TEENS_SIZE_REGEX.findAll(text)) {
            val sizeToken = match.groupValues[1]
            val ok = when {
                girlsPref.startsWith("Teens", ignoreCase = true) -> matchesTeensSize(sizeToken, girlsPref)
                profile.audience.equals("Teens", ignoreCase = true) ->
                    matchesLadiesSize(sizeToken, profile.topSize) || matchesLadiesSize(sizeToken, profile.bottomSize)
                profile.audience.contains("Girls", ignoreCase = true) && hasYouthPref ->
                    matchesYouthSize(sizeToken, girlsPref)
                else -> false
            }
            if (!ok) return false
        }
        return true
    }

    private fun matchesExplicitLadiesParenTags(
        rawText: String,
        pieceContext: String,
        profile: StyleProfile,
        catalog: List<InventoryItem>
    ): Boolean {
        val parens = PAREN_CONTENT_REGEX.findAll(rawText).map { it.groupValues[1] }.toList()
        for (inner in parens) {
            // Skip dimension/youth tags already handled separately
            val lowerInner = inner.lowercase()
            if (lowerInner.contains("cm") || lowerInner.contains("one size") || lowerInner.contains("girls")) {
                continue
            }
            val cleanedInner = EXPLICIT_TEENS_SIZE_REGEX.replace(inner, " ")
            for (clause in EXPLICIT_LETTER_CLAUSE_REGEX.findAll(cleanedInner)) {
                val sizeExpr = clause.groupValues[1].trim()
                if (sizeExpr.isBlank()) continue
                val roleHint = (clause.groupValues[2].ifBlank { pieceContext }).lowercase()
                val matches = evaluateLadiesSizeForHint(sizeExpr, roleHint, profile, catalog)
                if (!matches) return false
            }
        }
        return true
    }

    private fun evaluateLadiesSizeForHint(
        sizeExpr: String,
        roleHint: String,
        profile: StyleProfile,
        catalog: List<InventoryItem>
    ): Boolean {
        if (roleHint.contains("skirt") || roleHint.contains("bottom") ||
            roleHint.contains("trouser") || roleHint.contains("pant")
        ) {
            return matchesLadiesSize(sizeExpr, profile.bottomSize)
        }
        if (roleHint.contains("blouse") || roleHint.contains("top") ||
            roleHint.contains("shirt") || roleHint.contains("tunic") ||
            roleHint.contains("coat") || roleHint.contains("trench") ||
            roleHint.contains("cardigan") || roleHint.contains("jacket") ||
            roleHint.contains("outerwear")
        ) {
            return matchesLadiesSize(sizeExpr, profile.topSize)
        }
        val matchedItem = if (roleHint.isNotBlank()) findMatchingInventoryItem(roleHint, catalog) else null
        return when (matchedItem?.category?.trim()) {
            "Bottom" -> matchesLadiesSize(sizeExpr, profile.bottomSize)
            "Top", "Outerwear" -> matchesLadiesSize(sizeExpr, profile.topSize)
            else -> matchesLadiesSize(sizeExpr, profile.topSize) || matchesLadiesSize(sizeExpr, profile.bottomSize)
        }
    }

    internal fun findMatchingInventoryItem(
        rawPiece: String,
        catalog: List<InventoryItem>
    ): InventoryItem? {
        val cleanPiece = PAREN_CONTENT_REGEX.replace(rawPiece, " ")
            .replace(Regex("""\s+"""), " ")
            .trim()
        if (cleanPiece.isBlank()) return null
        val lowerPiece = cleanPiece.lowercase()

        catalog.firstOrNull { it.name.trim().equals(cleanPiece, ignoreCase = true) }?.let { return it }

        catalog.firstOrNull { item ->
            val lowerItem = item.name.trim().lowercase()
            lowerItem.isNotBlank() &&
                minOf(lowerItem.length, lowerPiece.length) >= 8 &&
                (lowerItem.contains(lowerPiece) || lowerPiece.contains(lowerItem))
        }?.let { return it }

        val pieceTokens = tokenizeForMatch(cleanPiece)
        if (pieceTokens.size < 2) return null

        var bestItem: InventoryItem? = null
        var bestScore = 0
        for (item in catalog) {
            val itemTokens = tokenizeForMatch(item.name)
            val overlap = pieceTokens.count { it in itemTokens }
            val minNeeded = if (pieceTokens.size <= 2) 2 else 3
            val ratio = overlap.toDouble() / pieceTokens.size.toDouble()
            if (overlap >= minNeeded && ratio >= 0.65 && overlap > bestScore) {
                bestScore = overlap
                bestItem = item
            }
        }
        return bestItem
    }

    private fun tokenizeForMatch(input: String): Set<String> {
        return input.lowercase()
            .replace("'", "")
            .split(Regex("""[^a-z0-9]+"""))
            .filter { it.length >= 3 && it !in STOP_PIECE_WORDS }
            .toSet()
    }
}

