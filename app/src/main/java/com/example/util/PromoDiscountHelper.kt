package com.example.util

import java.util.Locale

enum class PromoStatusKind {
    NONE,
    APPLIED,
    INVALID_CODE,
    INACTIVE,
    EMPTY_LIST,
    MIN_SPEND_NOT_MET,
    BOUTIQUE_NO_MATCH,
    NO_NUMERIC_VALUE
}

sealed class ParsedDiscount {
    data class Percent(val percent: Double) : ParsedDiscount()
    data class FlatUsd(val amountUsd: Double) : ParsedDiscount()
}

data class PromoEvaluation(
    val promo: BoutiquePromo? = null,
    val normalizedCode: String = "",
    val isEligible: Boolean = false,
    val boutiqueScoped: Boolean = false,
    val eligibleSubtotalUsd: Double = 0.0,
    val rawSubtotalUsd: Double = 0.0,
    val discountUsd: Double = 0.0,
    val netTotalUsd: Double = 0.0,
    val minSpendShortfallUsd: Double = 0.0,
    val statusKind: PromoStatusKind = PromoStatusKind.NONE
) {
    val hasDiscount: Boolean
        get() = isEligible && discountUsd > 0.004
}

object PromoDiscountHelper {
    private val PERCENT_REGEX = Regex("""(\d+(?:\.\d+)?)\s*%""")
    private val DOLLAR_PREFIX_REGEX = Regex("""(?:\$|USD\s*)(\d+(?:\.\d+)?)""", RegexOption.IGNORE_CASE)
    private val OFF_SUFFIX_REGEX = Regex("""(\d+(?:\.\d+)?)\s*(?:USD|DOLLARS?)\s*OFF""", RegexOption.IGNORE_CASE)
    private val ALL_BOUTIQUES_TOKENS = setOf("all", "all boutiques", "any", "any boutique", "local atelier", "storewide")

    fun normalizeCode(raw: String): String = raw.trim().uppercase(Locale.US).replace(" ", "").take(24)

    fun parseDiscount(discountLabel: String): ParsedDiscount? {
        val cleaned = discountLabel.trim()
        if (cleaned.isEmpty()) return null

        PERCENT_REGEX.find(cleaned)?.groupValues?.getOrNull(1)?.toDoubleOrNull()?.let { pct ->
            if (pct > 0.0 && pct <= 95.0) {
                return ParsedDiscount.Percent(pct)
            }
        }
        DOLLAR_PREFIX_REGEX.find(cleaned)?.groupValues?.getOrNull(1)?.toDoubleOrNull()?.let { flat ->
            if (flat > 0.0) {
                return ParsedDiscount.FlatUsd(flat.coerceAtMost(50_000.0))
            }
        }
        OFF_SUFFIX_REGEX.find(cleaned)?.groupValues?.getOrNull(1)?.toDoubleOrNull()?.let { flat ->
            if (flat > 0.0) {
                return ParsedDiscount.FlatUsd(flat.coerceAtMost(50_000.0))
            }
        }
        return null
    }

    fun isBoutiqueWide(boutiqueName: String): Boolean {
        val norm = boutiqueName.trim().lowercase(Locale.US)
        return norm.isEmpty() || norm in ALL_BOUTIQUES_TOKENS
    }

    fun matchesBoutique(itemBoutique: String, promoBoutique: String): Boolean {
        if (isBoutiqueWide(promoBoutique)) return true
        val itemNorm = itemBoutique.trim().lowercase(Locale.US)
        val promoNorm = promoBoutique.trim().lowercase(Locale.US)
        if (itemNorm.isEmpty()) return false
        return itemNorm.contains(promoNorm) || promoNorm.contains(itemNorm)
    }

    fun evaluate(
        rawCode: String,
        promos: List<BoutiquePromo>,
        shoppingList: List<ShoppingChecklistItem>
    ): PromoEvaluation {
        val rawSubtotal = shoppingList.sumOf { it.priceUsd.coerceAtLeast(0.0) }
        val code = normalizeCode(rawCode)
        if (code.isEmpty()) {
            return PromoEvaluation(
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                statusKind = PromoStatusKind.NONE
            )
        }

        val promo = promos.firstOrNull { normalizeCode(it.code) == code }
            ?: return PromoEvaluation(
                normalizedCode = code,
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                statusKind = PromoStatusKind.INVALID_CODE
            )

        if (!promo.active) {
            return PromoEvaluation(
                promo = promo,
                normalizedCode = code,
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                statusKind = PromoStatusKind.INACTIVE
            )
        }

        val parsed = parseDiscount(promo.discountLabel)
            ?: return PromoEvaluation(
                promo = promo,
                normalizedCode = code,
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                statusKind = PromoStatusKind.NO_NUMERIC_VALUE
            )

        if (shoppingList.isEmpty()) {
            return PromoEvaluation(
                promo = promo,
                normalizedCode = code,
                rawSubtotalUsd = 0.0,
                netTotalUsd = 0.0,
                statusKind = PromoStatusKind.EMPTY_LIST
            )
        }

        val boutiqueWide = isBoutiqueWide(promo.boutiqueName)
        val eligibleItems = if (boutiqueWide) {
            shoppingList
        } else {
            shoppingList.filter { matchesBoutique(it.boutiqueName, promo.boutiqueName) }
        }

        if (eligibleItems.isEmpty()) {
            return PromoEvaluation(
                promo = promo,
                normalizedCode = code,
                boutiqueScoped = true,
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                statusKind = PromoStatusKind.BOUTIQUE_NO_MATCH
            )
        }

        val eligibleSubtotal = eligibleItems.sumOf { it.priceUsd.coerceAtLeast(0.0) }
        if (eligibleSubtotal + 0.004 < promo.minSpendUsd) {
            return PromoEvaluation(
                promo = promo,
                normalizedCode = code,
                boutiqueScoped = !boutiqueWide,
                eligibleSubtotalUsd = eligibleSubtotal,
                rawSubtotalUsd = rawSubtotal,
                netTotalUsd = rawSubtotal,
                minSpendShortfallUsd = (promo.minSpendUsd - eligibleSubtotal).coerceAtLeast(0.0),
                statusKind = PromoStatusKind.MIN_SPEND_NOT_MET
            )
        }

        val discount = when (parsed) {
            is ParsedDiscount.Percent -> (eligibleSubtotal * (parsed.percent / 100.0))
            is ParsedDiscount.FlatUsd -> parsed.amountUsd
        }.coerceIn(0.0, eligibleSubtotal)

        val netTotal = (rawSubtotal - discount).coerceAtLeast(0.0)
        return PromoEvaluation(
            promo = promo,
            normalizedCode = code,
            isEligible = true,
            boutiqueScoped = !boutiqueWide,
            eligibleSubtotalUsd = eligibleSubtotal,
            rawSubtotalUsd = rawSubtotal,
            discountUsd = discount,
            netTotalUsd = netTotal,
            statusKind = PromoStatusKind.APPLIED
        )
    }
}
