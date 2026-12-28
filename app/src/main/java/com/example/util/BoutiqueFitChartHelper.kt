package com.example.util

import com.example.data.model.InventoryItem
import com.example.data.model.StyleProfile
import com.example.util.SizeMatchingHelper.matchesSavedSizes

enum class FitShareBucket {
    FULL_FIT,
    SIZE_GAP,
    OTHER_SIZE,
    UNAVAILABLE
}

sealed class FitChartFilter {
    data class SizeBucket(val key: String, val label: String) : FitChartFilter()
    data class ShareCategory(val bucket: FitShareBucket, val label: String) : FitChartFilter()
    data class RuleGap(val ruleKey: String, val label: String) : FitChartFilter()
}

data class FitSizeBucketSummary(
    val key: String,
    val label: String,
    val isTarget: Boolean,
    val fitCount: Int,
    val gapCount: Int,
    val outOfStockCount: Int
) {
    val totalCount: Int
        get() = fitCount + gapCount + outOfStockCount
}

data class FitRuleCheckSummary(
    val ruleKey: String,
    val ruleValue: String,
    val passCount: Int,
    val totalCount: Int
)

data class BoutiqueFitSummary(
    val totalCount: Int,
    val inStockCount: Int,
    val fullFitCount: Int,
    val sizeGapCount: Int,
    val otherSizeCount: Int,
    val unavailableCount: Int,
    val sizeBuckets: List<FitSizeBucketSummary>,
    val ruleChecks: List<FitRuleCheckSummary>
)

data class ItemRuleCompliance(
    val necklineOk: Boolean,
    val sleeveOk: Boolean,
    val hemlineOk: Boolean,
    val hijabOk: Boolean
) {
    val allOk: Boolean
        get() = necklineOk && sleeveOk && hemlineOk && hijabOk
}

object BoutiqueFitChartHelper {
    private val LETTER_BUCKETS = listOf(
        "XS" to 1,
        "S" to 2,
        "M" to 3,
        "L" to 4,
        "XL" to 5,
        "XXL" to 6,
        "XXXL" to 7
    )

    private val LETTER_RANK = mapOf(
        "XXS" to 0,
        "XS" to 1,
        "S" to 2,
        "SM" to 2,
        "M" to 3,
        "MD" to 3,
        "L" to 4,
        "LG" to 4,
        "XL" to 5,
        "1X" to 5,
        "XXL" to 6,
        "2XL" to 6,
        "2X" to 6,
        "XXXL" to 7,
        "3XL" to 7,
        "3X" to 7
    )

    fun evaluateRules(item: InventoryItem, profile: StyleProfile): ItemRuleCompliance {
        val cat = item.category.trim().lowercase()
        val summary = item.coverageSummary.trim().lowercase()

        val hijabOk = if (cat == "headwear & accessory") profile.hijabFriendly else true

        val neckPref = profile.necklineRule.lowercase()
        val necklineOk = if (summary.isNotEmpty() && (neckPref.contains("high") || neckPref.contains("mock") || neckPref.contains("crew"))) {
            !Regex("(low neck|v-neck|plunge|strapless)").containsMatchIn(summary)
        } else {
            true
        }

        val sleevePref = profile.sleeveRule.lowercase()
        val sleeveOk = if (summary.isNotEmpty() && (sleevePref.contains("full") || sleevePref.contains("wrist") || sleevePref.contains("long"))) {
            !Regex("(sleeveless|short sleeve|cap sleeve)").containsMatchIn(summary)
        } else {
            true
        }

        val hemlineOk = if (summary.isNotEmpty() && cat in setOf("bottom", "dress & abaya", "set & co-ord", "outerwear")) {
            val hemPref = profile.hemlineRule.lowercase()
            val isFloorOnly = hemPref.contains("floor") && !hemPref.contains("ankle")
            when {
                isFloorOnly -> {
                    val hasMidiKnee = Regex("(midi|knee)").containsMatchIn(summary)
                    val meetsFloor = Regex("(floor|maxi|full-length)").containsMatchIn(summary)
                    !hasMidiKnee && (meetsFloor || !Regex("(calf|mid-thigh)").containsMatchIn(summary))
                }
                hemPref.contains("ankle") || hemPref.contains("maxi") -> {
                    val shortHem = summary.contains("above knee") || summary.contains("mini ")
                    val midiOnly = summary.contains("midi") && !summary.contains("maxi") && !summary.contains("ankle")
                    !shortHem && !midiOnly
                }
                else -> true
            }
        } else {
            true
        }

        return ItemRuleCompliance(
            necklineOk = necklineOk,
            sleeveOk = sleeveOk,
            hemlineOk = hemlineOk,
            hijabOk = hijabOk
        )
    }

    fun expandBuckets(item: InventoryItem): List<String> {
        val raw = item.sizeRange.trim()
        val lower = raw.lowercase()
        val audience = item.audience.trim().lowercase()

        if (raw.isEmpty() || lower.contains("one size") || lower.contains("free size") || lower.contains("all sizes") || lower == "os") {
            return listOf("One Size")
        }
        if (audience == "girls" || (lower.contains("girls") && lower.any { it.isDigit() })) {
            return listOf("Girls")
        }
        if (lower.contains("length") || lower.contains("\"")) {
            return listOf("Length")
        }

        val cleaned = raw.uppercase()
            .replace("TEENS", "")
            .replace("LADIES", "")
            .trim()
        val rangeMatch = Regex("([A-Z0-9]+)\\s*(?:-|TO|–|—)\\s*([A-Z0-9]+)").find(cleaned)
        if (rangeMatch != null) {
            val s = LETTER_RANK[rangeMatch.groupValues[1]]
            val e = LETTER_RANK[rangeMatch.groupValues[2]]
            if (s != null && e != null) {
                val low = minOf(s, e)
                val high = maxOf(s, e)
                val matched = LETTER_BUCKETS.filter { it.second in low..high }.map { it.first }
                if (matched.isNotEmpty()) return matched
            }
        }
        val tokens = Regex("[A-Z0-9]+").findAll(cleaned).mapNotNull { LETTER_RANK[it.value] }.toSet()
        if (tokens.isNotEmpty()) {
            val matched = LETTER_BUCKETS.filter { it.second in tokens }.map { it.first }
            if (matched.isNotEmpty()) return matched
        }
        return listOf("One Size")
    }

    private fun resolveTargetRanks(raw: String): Set<Int> {
        val upper = raw.uppercase().trim()
        if (upper.contains("PLUS") || upper.contains("1X") || upper.contains("2X") || upper.contains("3X")) {
            return setOf(6, 7)
        }
        LETTER_RANK[upper]?.let { return setOf(it) }
        val match = Regex("([A-Z0-9]+)\\s*(?:-|TO|–|—)\\s*([A-Z0-9]+)").find(upper) ?: return emptySet()
        val s = LETTER_RANK[match.groupValues[1]] ?: return emptySet()
        val e = LETTER_RANK[match.groupValues[2]] ?: return emptySet()
        return (minOf(s, e)..maxOf(s, e)).toSet()
    }

    fun analyze(items: List<InventoryItem>, profile: StyleProfile): BoutiqueFitSummary {
        val includeLadies = !profile.audience.equals("Girls", ignoreCase = true)
        val targetRanks = if (includeLadies) {
            resolveTargetRanks(profile.topSize) + resolveTargetRanks(profile.bottomSize)
        } else {
            emptySet()
        }
        val hasGirlsTarget = profile.girlsSize.isNotBlank() && !profile.girlsSize.equals("Not Needed", ignoreCase = true)
        val hasLengthTarget = includeLadies && profile.dressAbayaLength.any { it.isDigit() }
        val hasOneSizeTarget = profile.hijabFriendly

        val orderedKeys = LETTER_BUCKETS.map { it.first } + listOf("Length", "Girls", "One Size")
        val fitMap = mutableMapOf<String, Int>()
        val gapMap = mutableMapOf<String, Int>()
        val oosMap = mutableMapOf<String, Int>()

        var inStockCount = 0
        var fullFitCount = 0
        var sizeGapCount = 0
        var otherSizeCount = 0
        var unavailableCount = 0
        var necklinePass = 0
        var sleevePass = 0
        var hemlinePass = 0
        var hijabPass = 0

        for (item in items) {
            val rules = evaluateRules(item, profile)
            val sizeMatch = item.matchesSavedSizes(profile)
            if (item.inStock) {
                inStockCount++
                if (rules.necklineOk) necklinePass++
                if (rules.sleeveOk) sleevePass++
                if (rules.hemlineOk) hemlinePass++
                if (rules.hijabOk) hijabPass++
                when {
                    sizeMatch && rules.allOk -> fullFitCount++
                    sizeMatch && !rules.allOk -> sizeGapCount++
                    !sizeMatch && rules.allOk -> otherSizeCount++
                    else -> unavailableCount++
                }
            } else {
                unavailableCount++
            }
            for (bucket in expandBuckets(item)) {
                when {
                    !item.inStock -> oosMap[bucket] = (oosMap[bucket] ?: 0) + 1
                    rules.allOk -> fitMap[bucket] = (fitMap[bucket] ?: 0) + 1
                    else -> gapMap[bucket] = (gapMap[bucket] ?: 0) + 1
                }
            }
        }

        val sizeBuckets = orderedKeys.mapNotNull { key ->
            val fit = fitMap[key] ?: 0
            val gap = gapMap[key] ?: 0
            val oos = oosMap[key] ?: 0
            val total = fit + gap + oos
            val rank = LETTER_BUCKETS.firstOrNull { it.first == key }?.second
            val isTarget = when {
                rank != null -> rank in targetRanks
                key == "Length" -> hasLengthTarget
                key == "Girls" -> hasGirlsTarget
                key == "One Size" -> hasOneSizeTarget
                else -> false
            }
            if ((key == "XXXL" || key == "Length" || key == "Girls" || key == "One Size") && total == 0 && !isTarget) {
                null
            } else {
                FitSizeBucketSummary(
                    key = key,
                    label = if (isTarget) "$key ★" else key,
                    isTarget = isTarget,
                    fitCount = fit,
                    gapCount = gap,
                    outOfStockCount = oos
                )
            }
        }

        return BoutiqueFitSummary(
            totalCount = items.size,
            inStockCount = inStockCount,
            fullFitCount = fullFitCount,
            sizeGapCount = sizeGapCount,
            otherSizeCount = otherSizeCount,
            unavailableCount = unavailableCount,
            sizeBuckets = sizeBuckets,
            ruleChecks = listOf(
                FitRuleCheckSummary("neckline", profile.necklineRule, necklinePass, inStockCount),
                FitRuleCheckSummary("sleeves", profile.sleeveRule, sleevePass, inStockCount),
                FitRuleCheckSummary("hemline", profile.hemlineRule, hemlinePass, inStockCount),
                FitRuleCheckSummary("hijab", if (profile.hijabFriendly) "Included" else "Excluded", hijabPass, inStockCount)
            )
        )
    }

    fun matchesFilter(item: InventoryItem, profile: StyleProfile, filter: FitChartFilter?): Boolean {
        if (filter == null) return true
        return when (filter) {
            is FitChartFilter.SizeBucket -> filter.key in expandBuckets(item)
            is FitChartFilter.ShareCategory -> {
                val rules = evaluateRules(item, profile)
                val sizeMatch = item.matchesSavedSizes(profile)
                when (filter.bucket) {
                    FitShareBucket.FULL_FIT -> item.inStock && sizeMatch && rules.allOk
                    FitShareBucket.SIZE_GAP -> item.inStock && sizeMatch && !rules.allOk
                    FitShareBucket.OTHER_SIZE -> item.inStock && !sizeMatch && rules.allOk
                    FitShareBucket.UNAVAILABLE -> !item.inStock || (!sizeMatch && !rules.allOk)
                }
            }
            is FitChartFilter.RuleGap -> {
                if (!item.inStock) return false
                val rules = evaluateRules(item, profile)
                when (filter.ruleKey) {
                    "neckline" -> !rules.necklineOk
                    "sleeves" -> !rules.sleeveOk
                    "hemline" -> !rules.hemlineOk
                    "hijab" -> !rules.hijabOk
                    else -> false
                }
            }
        }
    }
}
