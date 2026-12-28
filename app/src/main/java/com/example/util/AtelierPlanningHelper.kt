package com.example.util

import android.content.Context
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import com.example.data.model.StyleProfile
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlin.math.roundToInt

data class FabricComfortGuide(
    val fabricFamily: String,
    val opacityLevel: String,
    val opacityScore: Int,
    val layeringAdvice: String,
    val climateTip: String,
    val careNote: String
)

data class PricedPiece(
    val pieceLabel: String,
    val matchedItem: InventoryItem?,
    val displayName: String,
    val priceUsd: Double,
    val isEstimatedPrice: Boolean,
    val isOwnedOrCloset: Boolean,
    val boutiqueName: String,
    val inStock: Boolean,
    val sizeRange: String,
    val category: String,
    val comfortGuide: FabricComfortGuide
)

data class OutfitPriceBreakdown(
    val pieces: List<PricedPiece>,
    val totalUsd: Double,
    val inStockTotalUsd: Double,
    val hasEstimatedPrices: Boolean,
    val primaryBoutiques: List<String>,
    val comfortGuide: FabricComfortGuide
)

data class ShoppingChecklistItem(
    val id: String = "shop_${UUID.randomUUID()}",
    val name: String,
    val boutiqueName: String = "Local Boutique",
    val priceUsd: Double = 0.0,
    val sizeNote: String = "",
    val sourceOutfitTitle: String = "",
    val category: String = "General",
    val purchased: Boolean = false,
    val alterationCostUsd: Double = 0.0
)

data class TravelCapsuleState(
    val tripName: String = "Weekend Getaway",
    val daysCount: Int = 3,
    val climate: String = "Mild / All-Season",
    val includedOutfitIds: Set<String> = emptySet(),
    val customItems: List<String> = emptyList(),
    val packedItemKeys: Set<String> = emptySet()
)

data class PackingListEntry(
    val key: String,
    val label: String,
    val category: String,
    val qtyHint: String,
    val sourceOutfits: List<String>,
    val isCustom: Boolean,
    val packed: Boolean
)

data class AtelierPlannerState(
    val budgetCapUsd: Double = 350.0,
    val shoppingList: List<ShoppingChecklistItem> = emptyList(),
    val capsule: TravelCapsuleState = TravelCapsuleState(),
    val appliedPromoCode: String = ""
) {
    val plannedTotalUsd: Double
        get() = shoppingList.sumOf { it.priceUsd.coerceAtLeast(0.0) }

    val purchasedTotalUsd: Double
        get() = shoppingList.filter { it.purchased }.sumOf { it.priceUsd.coerceAtLeast(0.0) }

    val unpurchasedTotalUsd: Double
        get() = shoppingList.filterNot { it.purchased }.sumOf { it.priceUsd.coerceAtLeast(0.0) }

    val remainingBudgetUsd: Double
        get() = budgetCapUsd - plannedTotalUsd

    val budgetUtilization: Float
        get() = if (budgetCapUsd > 0.0) (plannedTotalUsd / budgetCapUsd).toFloat().coerceIn(0f, 1.5f) else 0f

    val purchasedCount: Int
        get() = shoppingList.count { it.purchased }

    val alterationTotalUsd: Double
        get() = shoppingList.sumOf { it.alterationCostUsd.coerceAtLeast(0.0) }

    val plannedTotalWithAlterationsUsd: Double
        get() = plannedTotalUsd + alterationTotalUsd

    fun evaluatePromo(promos: List<BoutiquePromo>): PromoEvaluation =
        PromoDiscountHelper.evaluate(appliedPromoCode, promos, shoppingList)

    fun netPlannedTotalUsd(promos: List<BoutiquePromo>): Double =
        evaluatePromo(promos).netTotalUsd + alterationTotalUsd

    fun netRemainingBudgetUsd(promos: List<BoutiquePromo>): Double =
        budgetCapUsd - netPlannedTotalUsd(promos)

    fun netBudgetUtilization(promos: List<BoutiquePromo>): Float =
        if (budgetCapUsd > 0.0) (netPlannedTotalUsd(promos) / budgetCapUsd).toFloat().coerceIn(0f, 1.5f) else 0f
}

interface PlannerStore {
    fun load(): AtelierPlannerState
    fun save(state: AtelierPlannerState)
}

class InMemoryPlannerStore(
    private var state: AtelierPlannerState = AtelierPlannerState()
) : PlannerStore {
    override fun load(): AtelierPlannerState = state
    override fun save(state: AtelierPlannerState) {
        this.state = state
    }
}

class SharedPreferencesPlannerStore(
    context: Context,
    userId: String
) : PlannerStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val storageKey = "planner_state_${userId.ifBlank { "guest" }}"

    override fun load(): AtelierPlannerState {
        val raw = prefs.getString(storageKey, null) ?: return AtelierPlannerState()
        return runCatching { decodeState(raw) }.getOrElse { AtelierPlannerState() }
    }

    override fun save(state: AtelierPlannerState) {
        runCatching {
            prefs.edit().putString(storageKey, encodeState(state)).apply()
        }
    }

    companion object {
        private const val PREFS_NAME = "modest_tailor_planner_prefs"

        fun encodeState(state: AtelierPlannerState): String {
            val root = JSONObject()
            root.put("budgetCapUsd", state.budgetCapUsd)
            root.put("appliedPromoCode", state.appliedPromoCode)

            val shopArray = JSONArray()
            state.shoppingList.forEach { item ->
                shopArray.put(
                    JSONObject().apply {
                        put("id", item.id)
                        put("name", item.name)
                        put("boutiqueName", item.boutiqueName)
                        put("priceUsd", item.priceUsd)
                        put("sizeNote", item.sizeNote)
                        put("sourceOutfitTitle", item.sourceOutfitTitle)
                        put("category", item.category)
                        put("purchased", item.purchased)
                        put("alterationCostUsd", item.alterationCostUsd.coerceIn(0.0, 5000.0))
                    }
                )
            }
            root.put("shoppingList", shopArray)

            val capsuleObj = JSONObject().apply {
                put("tripName", state.capsule.tripName)
                put("daysCount", state.capsule.daysCount)
                put("climate", state.capsule.climate)
                put("includedOutfitIds", JSONArray(state.capsule.includedOutfitIds.toList()))
                put("customItems", JSONArray(state.capsule.customItems))
                put("packedItemKeys", JSONArray(state.capsule.packedItemKeys.toList()))
            }
            root.put("capsule", capsuleObj)
            return root.toString()
        }

        fun encodeShoppingListJson(items: List<ShoppingChecklistItem>): String {
            val shopArray = JSONArray()
            items.forEach { item ->
                shopArray.put(
                    JSONObject().apply {
                        put("id", item.id)
                        put("name", item.name)
                        put("boutiqueName", item.boutiqueName)
                        put("priceUsd", item.priceUsd)
                        put("sizeNote", item.sizeNote)
                        put("sourceOutfitTitle", item.sourceOutfitTitle)
                        put("category", item.category)
                        put("purchased", item.purchased)
                        put("alterationCostUsd", item.alterationCostUsd.coerceIn(0.0, 5000.0))
                    }
                )
            }
            return shopArray.toString()
        }

        fun decodeShoppingListJson(rawJson: String): List<ShoppingChecklistItem> {
            val shopArray = runCatching { JSONArray(rawJson) }.getOrElse { JSONArray() }
            return buildList {
                for (i in 0 until shopArray.length()) {
                    val obj = shopArray.optJSONObject(i) ?: continue
                    val name = obj.optString("name").trim()
                    if (name.isEmpty()) continue
                    add(
                        ShoppingChecklistItem(
                            id = obj.optString("id").ifBlank { "shop_${UUID.randomUUID()}" },
                            name = name,
                            boutiqueName = obj.optString("boutiqueName", "Local Boutique"),
                            priceUsd = obj.optDouble("priceUsd", 0.0).coerceAtLeast(0.0),
                            sizeNote = obj.optString("sizeNote"),
                            sourceOutfitTitle = obj.optString("sourceOutfitTitle"),
                            category = obj.optString("category", "General"),
                            purchased = obj.optBoolean("purchased", false),
                            alterationCostUsd = obj.optDouble("alterationCostUsd", 0.0).let {
                                if (it.isNaN()) 0.0 else it.coerceIn(0.0, 5000.0)
                            }
                        )
                    )
                }
            }
        }

        fun encodeCapsuleJson(capsule: TravelCapsuleState): String {
            return JSONObject().apply {
                put("tripName", capsule.tripName)
                put("daysCount", capsule.daysCount)
                put("climate", capsule.climate)
                put("includedOutfitIds", JSONArray(capsule.includedOutfitIds.toList()))
                put("customItems", JSONArray(capsule.customItems))
                put("packedItemKeys", JSONArray(capsule.packedItemKeys.toList()))
            }.toString()
        }

        fun decodeCapsuleJson(rawJson: String): TravelCapsuleState {
            val capsuleObj = runCatching { JSONObject(rawJson) }.getOrNull() ?: return TravelCapsuleState()
            return TravelCapsuleState(
                tripName = capsuleObj.optString("tripName", "Weekend Getaway").ifBlank { "Weekend Getaway" },
                daysCount = capsuleObj.optInt("daysCount", 3).coerceIn(1, 30),
                climate = capsuleObj.optString("climate", "Mild / All-Season").ifBlank { "Mild / All-Season" },
                includedOutfitIds = capsuleObj.optJSONArray("includedOutfitIds").toStringSet(),
                customItems = capsuleObj.optJSONArray("customItems").toStringList(),
                packedItemKeys = capsuleObj.optJSONArray("packedItemKeys").toStringSet()
            )
        }

        fun decodeState(raw: String): AtelierPlannerState {
            val root = JSONObject(raw)
            val budgetCap = root.optDouble("budgetCapUsd", 350.0).let {
                if (it.isNaN() || it <= 0.0) 350.0 else it
            }
            val appliedPromoCode = PromoDiscountHelper.normalizeCode(root.optString("appliedPromoCode", ""))

            val shopArray = root.optJSONArray("shoppingList") ?: JSONArray()
            val shopItems = decodeShoppingListJson(shopArray.toString())

            val capsuleObj = root.optJSONObject("capsule")
            val capsule = if (capsuleObj != null) {
                decodeCapsuleJson(capsuleObj.toString())
            } else {
                TravelCapsuleState()
            }

            return AtelierPlannerState(
                budgetCapUsd = budgetCap,
                shoppingList = shopItems,
                capsule = capsule,
                appliedPromoCode = appliedPromoCode
            )
        }

        private fun JSONArray?.toStringList(): List<String> {
            if (this == null) return emptyList()
            return buildList {
                for (i in 0 until length()) {
                    val value = optString(i).trim()
                    if (value.isNotEmpty()) add(value)
                }
            }
        }

        private fun JSONArray?.toStringSet(): Set<String> = toStringList().toSet()
    }
}

object AtelierPlanningHelper {
    val TRIP_CLIMATE_OPTIONS = listOf(
        "Mild / All-Season",
        "Warm & Breezy",
        "Crisp Autumn",
        "Cool Winter Layering",
        "Humid Coastal"
    )

    private val PAREN_REGEX = Regex("""\([^)]*\)""")

    fun formatUsd(amount: Double, currency: AppCurrency = AppCurrency.USD): String {
        if (currency != AppCurrency.USD) {
            return currency.formatFromUsd(amount)
        }
        val safe = if (amount.isNaN()) 0.0 else amount
        val absVal = abs(safe)
        val rounded = absVal.roundToInt().toDouble()
        val numberStr = if (abs(absVal - rounded) < 0.005) {
            rounded.roundToInt().toString()
        } else {
            String.format(Locale.US, "%.2f", absVal)
        }
        return if (safe < -0.005) "-$$numberStr" else "$$numberStr"
    }

    fun formatAmount(amountUsd: Double, currency: AppCurrency): String {
        return currency.formatFromUsd(amountUsd)
    }

    fun inferPieceCategory(pieceText: String): String {
        val lower = pieceText.lowercase(Locale.US)
        return when {
            lower.containsAny("hijab", "shawl", "scarf", "wrap", "headscarf", "undercap", "khimar", "brooch", "bag", "tote", "belt", "shoe", "loafer", "flat", "sandal", "sneaker", "boot") ->
                "Headwear & Accessory"
            lower.containsAny("abaya", "maxi dress", "midi dress", "dress", "kaftan", "gown", "jumpsuit", "sundress") ->
                "Dress & Abaya"
            lower.containsAny("trench", "coat", "blazer", "cardigan", "jacket", "kimono", "duster", "vest", "outerwear", "cape") ->
                "Outerwear"
            lower.containsAny("co-ord", "coord", "two-piece", "2-piece", "set", "matching set") ->
                "Set & Co-ord"
            lower.containsAny("skirt", "trouser", "pant", "culotte", "palazzo", "jean", "denim", "slack") ->
                "Bottom"
            lower.containsAny("blouse", "shirt", "tunic", "top", "knit", "sweater", "pullover", "tee", "shell", "camisole", "slip") ->
                "Top"
            else -> "General"
        }
    }

    fun estimateFallbackPriceUsd(category: String, pieceText: String = ""): Double {
        val lower = pieceText.lowercase(Locale.US)
        if (lower.containsAny("shoe", "loafer", "boot", "flat", "sandal")) return 74.0
        if (lower.containsAny("bag", "tote", "crossbody")) return 64.0
        if (lower.containsAny("silk", "velvet", "cashmere")) {
            return when (category) {
                "Dress & Abaya" -> 158.0
                "Outerwear" -> 142.0
                "Top" -> 86.0
                "Headwear & Accessory" -> 42.0
                else -> 98.0
            }
        }
        return when (category) {
            "Dress & Abaya" -> 125.0
            "Outerwear" -> 110.0
            "Set & Co-ord" -> 88.0
            "Bottom" -> 68.0
            "Top" -> 58.0
            "Headwear & Accessory" -> 28.0
            else -> 62.0
        }
    }

    fun resolveFabricComfortGuide(
        text: String,
        season: String = "",
        profile: StyleProfile? = null
    ): FabricComfortGuide {
        val lower = "$text $season".lowercase(Locale.US)
        val sleeveNote = profile?.sleeveRule?.takeIf { it.isNotBlank() }?.let { "($it)" } ?: ""
        val neckNote = profile?.necklineRule?.takeIf { it.isNotBlank() }?.let { "($it)" } ?: ""

        val base = when {
            lower.containsAny("chiffon", "georgette", "organza", "tulle", "voile") -> FabricComfortGuide(
                fabricFamily = "Chiffon / Georgette",
                opacityLevel = "Semi-Sheer — Layer Slip",
                opacityScore = 1,
                layeringAdvice = "Pair with a breathable full-length cotton or bamboo slip plus an opaque under-top to keep coverage seamless $neckNote.".trim(),
                climateTip = "Airy and featherlight in warm weather; add a matte blazer or trench indoors.",
                careNote = "Hand wash cold or delicate bag; steam upright to keep drape crisp."
            )
            lower.containsAny("linen", "chambray") -> FabricComfortGuide(
                fabricFamily = "Breathable Linen",
                opacityLevel = "Opaque (Light Weave)",
                opacityScore = 2,
                layeringAdvice = "Darker dyes are opaque; for ivory or cream linen, wear a nude seamless under-layer or camisole $sleeveNote.".trim(),
                climateTip = "Top airflow for sunlit spring and humid summer days; softens beautifully with wear.",
                careNote = "Wash cool on gentle cycle and hang dry slightly damp to reduce creases."
            )
            lower.containsAny("satin", "silk", "charmeuse") -> FabricComfortGuide(
                fabricFamily = "Silk / Satin Drape",
                opacityLevel = "Opaque (Fluid Drape)",
                opacityScore = 2,
                layeringAdvice = "Wear a smooth matte base shell beneath open collars and choose a relaxed cut so satin glides rather than clings.",
                climateTip = "Naturally temperature-balancing for evening events, formal dinners, and AC venues.",
                careNote = "Dry clean or cold hand wash with mild soap; steam from the reverse side."
            )
            lower.containsAny("wool", "tweed", "knit", "ribbed", "cashmere", "fleece", "corduroy", "twill") -> FabricComfortGuide(
                fabricFamily = "Structured Knit / Wool",
                opacityLevel = "Fully Opaque",
                opacityScore = 3,
                layeringAdvice = "Thick weave provides reliable coverage on its own; add a thin cotton mock-neck beneath V-knits or open trenches.",
                climateTip = "Ideal insulation for crisp autumn commutes and cool winter layering.",
                careNote = "Air out between wears; fold knits flat instead of hanging to preserve shoulders."
            )
            lower.containsAny("denim", "canvas", "gabardine", "trench") -> FabricComfortGuide(
                fabricFamily = "Cotton Twill / Denim",
                opacityLevel = "Fully Opaque",
                opacityScore = 3,
                layeringAdvice = "Zero sheer risk—use as your structured outer or bottom anchor over lighter blouses or modal tees.",
                climateTip = "Wind-resistant across shoulder seasons; pair with breathable inner layers.",
                careNote = "Wash inside out in cold water to preserve deep dyes and crisp structure."
            )
            lower.containsAny("crepe", "nidha", "medina", "ponte", "scuba") -> FabricComfortGuide(
                fabricFamily = "Medina Crepe / Nidha",
                opacityLevel = "Fully Opaque",
                opacityScore = 3,
                layeringAdvice = "Naturally matte and non-clingy; minimal under-layering needed for everyday modest wear.",
                climateTip = "All-season hero weave—wrinkle-resistant for workdays and suitcase travel.",
                careNote = "Machine wash cold delicate and hang on padded hangers; rarely needs ironing."
            )
            lower.containsAny("modal", "jersey", "viscose", "rayon", "bamboo") -> FabricComfortGuide(
                fabricFamily = "Modal / Soft Jersey",
                opacityLevel = "Opaque (Drape Layer)",
                opacityScore = 2,
                layeringAdvice = "Great breathable base or hijab; choose a slightly relaxed fit over light undergarments to prevent static cling.",
                climateTip = "Ultra-soft and moisture-wicking for full-day comfort and travel.",
                careNote = "Wash cold without fabric softener; lay flat or line dry in shade."
            )
            else -> FabricComfortGuide(
                fabricFamily = "Cotton / Poplin Blend",
                opacityLevel = "Opaque (Everyday)",
                opacityScore = 3,
                layeringAdvice = "Crisp everyday coverage—add a cropped cardigan, vest, or longline topper if adjusting sleeve or neck coverage $sleeveNote.".trim(),
                climateTip = "Versatile year-round comfort; breathes well indoors and layers easily outdoors.",
                careNote = "Cold gentle wash and low tumble or hang dry to keep seams sharp."
            )
        }

        val seasonBoost = when {
            season.contains("winter", ignoreCase = true) || season.contains("autumn", ignoreCase = true) ->
                " Layer tip: keep a thermal cotton tee ready underneath for crisp air."
            season.contains("summer", ignoreCase = true) || season.contains("warm", ignoreCase = true) ->
                " Layer tip: choose breathable natural fibers for base layers."
            else -> ""
        }
        return if (seasonBoost.isNotEmpty() && !base.climateTip.contains(seasonBoost.trim())) {
            base.copy(climateTip = base.climateTip + seasonBoost)
        } else {
            base
        }
    }

    fun estimateOutfitPriceBreakdown(
        pieces: List<String>,
        boutiqueSources: List<String>,
        coverageText: String = "",
        stylingNotes: String = "",
        season: String = "",
        inventory: List<InventoryItem> = emptyList(),
        profile: StyleProfile? = null
    ): OutfitPriceBreakdown {
        val pricedPieces = pieces.mapIndexed { idx, rawPiece ->
            val matched = SizeMatchingHelper.findMatchingInventoryItem(rawPiece, inventory)
            val cleanLabel = PAREN_REGEX.replace(rawPiece, " ").replace(Regex("""\s+"""), " ").trim()
                .ifBlank { rawPiece.trim() }
            val category = matched?.category?.takeIf { it.isNotBlank() } ?: inferPieceCategory(cleanLabel)
            val isOwned = matched != null && matched.priceUsd <= 0.0
            val price = when {
                matched != null -> matched.priceUsd.coerceAtLeast(0.0)
                else -> estimateFallbackPriceUsd(category, cleanLabel)
            }
            val boutique = when {
                matched != null && matched.boutiqueName.isNotBlank() -> matched.boutiqueName
                boutiqueSources.isNotEmpty() -> boutiqueSources[idx % boutiqueSources.size]
                else -> "Local Atelier"
            }
            val pieceComfort = resolveFabricComfortGuide(
                text = listOfNotNull(
                    cleanLabel,
                    matched?.name,
                    matched?.coverageSummary,
                    matched?.trendTag
                ).joinToString(" "),
                season = season,
                profile = profile
            )
            PricedPiece(
                pieceLabel = rawPiece,
                matchedItem = matched,
                displayName = matched?.name ?: cleanLabel,
                priceUsd = price,
                isEstimatedPrice = matched == null,
                isOwnedOrCloset = isOwned,
                boutiqueName = boutique,
                inStock = matched?.inStock ?: true,
                sizeRange = matched?.sizeRange.orEmpty(),
                category = category,
                comfortGuide = pieceComfort
            )
        }

        val total = pricedPieces.sumOf { it.priceUsd }
        val inStockTotal = pricedPieces.filter { it.inStock }.sumOf { it.priceUsd }
        val hasEstimated = pricedPieces.any { it.isEstimatedPrice }
        val boutiques = pricedPieces.map { it.boutiqueName }
            .filter { it.isNotBlank() }
            .distinct()
            .ifEmpty { boutiqueSources.filter { it.isNotBlank() }.distinct() }

        // Pick the most cautious opacity guide (e.g., if any piece is Semi-Sheer, surface layering advice)
        val combinedText = (pieces + listOf(coverageText, stylingNotes)).joinToString(" ")
        val lowestOpacityPieceGuide = pricedPieces.minByOrNull { it.comfortGuide.opacityScore }?.comfortGuide
        val overallGuide = if (lowestOpacityPieceGuide != null && lowestOpacityPieceGuide.opacityScore == 1) {
            lowestOpacityPieceGuide
        } else {
            resolveFabricComfortGuide(combinedText, season = season, profile = profile)
        }

        return OutfitPriceBreakdown(
            pieces = pricedPieces,
            totalUsd = total,
            inStockTotalUsd = inStockTotal,
            hasEstimatedPrices = hasEstimated,
            primaryBoutiques = boutiques,
            comfortGuide = overallGuide
        )
    }

    fun estimateForSavedOutfit(
        outfit: SavedOutfit,
        inventory: List<InventoryItem>,
        profile: StyleProfile? = null
    ): OutfitPriceBreakdown = estimateOutfitPriceBreakdown(
        pieces = outfit.matchedPieces,
        boutiqueSources = outfit.boutiqueSources,
        coverageText = outfit.coverageVerification,
        stylingNotes = outfit.stylingNotes,
        season = outfit.occasion,
        inventory = inventory,
        profile = profile
    )

    fun estimateForCuratedOutfit(
        outfit: AiCuratedOutfit,
        inventory: List<InventoryItem>,
        profile: StyleProfile? = null,
        season: String = ""
    ): OutfitPriceBreakdown = estimateOutfitPriceBreakdown(
        pieces = outfit.matchedPieces,
        boutiqueSources = outfit.boutiqueSources,
        coverageText = outfit.coverageVerification,
        stylingNotes = outfit.stylingNotes,
        season = season.ifBlank { outfit.occasion },
        inventory = inventory,
        profile = profile
    )

    fun shoppingItemsFromBreakdown(
        outfitTitle: String,
        breakdown: OutfitPriceBreakdown,
        profile: StyleProfile? = null
    ): List<ShoppingChecklistItem> {
        return breakdown.pieces.map { piece ->
            val sizeNote = piece.sizeRange.ifBlank {
                when (piece.category) {
                    "Top", "Outerwear" -> profile?.topSize.orEmpty()
                    "Bottom" -> profile?.bottomSize.orEmpty()
                    else -> ""
                }
            }
            ShoppingChecklistItem(
                name = piece.displayName,
                boutiqueName = piece.boutiqueName,
                priceUsd = piece.priceUsd,
                sizeNote = sizeNote,
                sourceOutfitTitle = outfitTitle,
                category = piece.category,
                purchased = piece.isOwnedOrCloset
            )
        }
    }

    fun buildPackingList(
        capsule: TravelCapsuleState,
        savedOutfits: List<SavedOutfit>
    ): List<PackingListEntry> {
        val selectedOutfits = savedOutfits.filter { it.id in capsule.includedOutfitIds }
        val grouped = linkedMapOf<String, MutableList<Pair<String, String>>>()

        selectedOutfits.forEach { outfit ->
            outfit.matchedPieces.forEach { raw ->
                val clean = PAREN_REGEX.replace(raw, " ").replace(Regex("""\s+"""), " ").trim()
                    .ifBlank { raw.trim() }
                if (clean.isEmpty()) return@forEach
                val key = "piece:${clean.lowercase(Locale.US)}"
                grouped.getOrPut(key) { mutableListOf() }.add(clean to outfit.title)
            }
        }

        val entries = mutableListOf<PackingListEntry>()
        grouped.forEach { (key, refs) ->
            val label = refs.first().first
            val sources = refs.map { it.second }.distinct()
            val category = inferPieceCategory(label)
            val qtyHint = if (sources.size > 1) "Wear ×${sources.size}" else "1 pc"
            entries += PackingListEntry(
                key = key,
                label = label,
                category = category,
                qtyHint = qtyHint,
                sourceOutfits = sources,
                isCustom = false,
                packed = key in capsule.packedItemKeys
            )
        }

        capsule.customItems.forEach { item ->
            val trimmed = item.trim()
            if (trimmed.isEmpty()) return@forEach
            val key = "custom:${trimmed.lowercase(Locale.US)}"
            entries += PackingListEntry(
                key = key,
                label = trimmed,
                category = inferPieceCategory(trimmed),
                qtyHint = "Custom",
                sourceOutfits = emptyList(),
                isCustom = true,
                packed = key in capsule.packedItemKeys
            )
        }

        // Smart modest travel essentials if at least one outfit is selected and none added yet
        if (entries.isNotEmpty() && entries.none { it.label.contains("slip", ignoreCase = true) }) {
            val essentials = listOf(
                "Slip / layering tee" to "essential:layering_slip",
                "Hijab pins & undercap" to "essential:hijab_kit"
            )
            essentials.forEach { (label, key) ->
                entries += PackingListEntry(
                    key = key,
                    label = label,
                    category = "Travel Essential",
                    qtyHint = if (label.contains("Slip")) "${maxOf(1, capsule.daysCount / 2)} pcs" else "Kit",
                    sourceOutfits = emptyList(),
                    isCustom = false,
                    packed = key in capsule.packedItemKeys
                )
            }
        }

        return entries.sortedWith(
            compareBy<PackingListEntry> { it.packed }
                .thenBy { categorySortOrder(it.category) }
                .thenBy { it.label.lowercase(Locale.US) }
        )
    }

    private fun categorySortOrder(category: String): Int = when (category) {
        "Dress & Abaya" -> 0
        "Set & Co-ord" -> 1
        "Outerwear" -> 2
        "Top" -> 3
        "Bottom" -> 4
        "Headwear & Accessory" -> 5
        "Travel Essential" -> 6
        else -> 7
    }

    private fun String.containsAny(vararg keywords: String): Boolean =
        keywords.any { this.contains(it) }
}
