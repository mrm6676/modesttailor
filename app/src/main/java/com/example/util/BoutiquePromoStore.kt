package com.example.util

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

enum class PromoTone {
    ROSEWOOD,
    BRASS,
    SAGE;

    companion object {
        fun fromName(raw: String?): PromoTone {
            return entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: ROSEWOOD
        }
    }
}

data class BoutiquePromo(
    val id: String,
    val title: String,
    val boutiqueName: String,
    val code: String,
    val discountLabel: String,
    val seasonTag: String = "SEASONAL SALE",
    val minSpendUsd: Double = 0.0,
    val expiryLabel: String = "",
    val active: Boolean = true,
    val tone: PromoTone = PromoTone.ROSEWOOD
)

data class BoutiquePromoState(
    val promos: List<BoutiquePromo> = BoutiquePromoDefaults.SAMPLE_PROMOS,
    val bannerDismissed: Boolean = false
) {
    val activePromos: List<BoutiquePromo>
        get() = promos.filter { it.active }
}

object BoutiquePromoDefaults {
    val SAMPLE_PROMOS: List<BoutiquePromo> = listOf(
        BoutiquePromo(
            id = "promo_noor_winter",
            title = "Winter Abayas & Trench Outerwear",
            boutiqueName = "Atelier Noor",
            code = "NOOR20",
            discountLabel = "20% OFF",
            seasonTag = "WINTER EDIT",
            minSpendUsd = 120.0,
            expiryLabel = "Seasonal offer",
            active = true,
            tone = PromoTone.ROSEWOOD
        ),
        BoutiquePromo(
            id = "promo_olive_knit",
            title = "Layered Co-ords & Modest Knits",
            boutiqueName = "Olive & Loom Boutique",
            code = "OLIVE15",
            discountLabel = "15% OFF",
            seasonTag = "BOUTIQUE CODE",
            minSpendUsd = 85.0,
            expiryLabel = "Limited run",
            active = true,
            tone = PromoTone.SAGE
        ),
        BoutiquePromo(
            id = "promo_cedar_family",
            title = "Girls & Teens Occasionwear Event",
            boutiqueName = "Little Cedar Modest Kids",
            code = "CEDAR10",
            discountLabel = "10% OFF",
            seasonTag = "FAMILY SALE",
            minSpendUsd = 60.0,
            expiryLabel = "While stock lasts",
            active = true,
            tone = PromoTone.BRASS
        ),
        BoutiquePromo(
            id = "promo_harir_silk",
            title = "Silk Hijabs & Evening Shawl Trio",
            boutiqueName = "Dar Al-Harir",
            code = "HARIR25",
            discountLabel = "25% OFF",
            seasonTag = "ATELIER SPECIAL",
            minSpendUsd = 150.0,
            expiryLabel = "Select silk lines",
            active = true,
            tone = PromoTone.ROSEWOOD
        )
    )

    fun createCustomPromo(
        title: String,
        boutiqueName: String,
        code: String,
        discountLabel: String,
        seasonTag: String = "BOUTIQUE CODE",
        minSpendUsd: Double = 0.0,
        expiryLabel: String = "",
        tone: PromoTone = PromoTone.ROSEWOOD
    ): BoutiquePromo {
        return BoutiquePromo(
            id = "promo_${UUID.randomUUID().toString().take(8)}",
            title = title.trim().take(80),
            boutiqueName = boutiqueName.trim().ifBlank { "Local Atelier" }.take(60),
            code = code.trim().uppercase().replace(" ", "").take(24),
            discountLabel = discountLabel.trim().ifBlank { "SALE" }.uppercase().take(24),
            seasonTag = seasonTag.trim().ifBlank { "SEASONAL SALE" }.uppercase().take(24),
            minSpendUsd = minSpendUsd.coerceIn(0.0, 50000.0),
            expiryLabel = expiryLabel.trim().take(40),
            active = true,
            tone = tone
        )
    }
}

interface BoutiquePromoStore {
    fun load(): BoutiquePromoState
    fun save(state: BoutiquePromoState)
}

class InMemoryBoutiquePromoStore(
    initial: BoutiquePromoState = BoutiquePromoState()
) : BoutiquePromoStore {
    private var state: BoutiquePromoState = initial

    override fun load(): BoutiquePromoState = state

    override fun save(state: BoutiquePromoState) {
        this.state = state
    }
}

class SharedPreferencesBoutiquePromoStore(context: Context) : BoutiquePromoStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): BoutiquePromoState {
        val raw = prefs.getString(KEY_STATE_JSON, null) ?: return BoutiquePromoState()
        return runCatching { decodeState(raw) }.getOrElse { BoutiquePromoState() }
    }

    override fun save(state: BoutiquePromoState) {
        prefs.edit().putString(KEY_STATE_JSON, encodeState(state)).apply()
    }

    companion object {
        private const val PREFS_NAME = "modest_tailor_promos_prefs"
        private const val KEY_STATE_JSON = "boutique_promos_state_v1"

        fun encodeState(state: BoutiquePromoState): String {
            val array = JSONArray()
            state.promos.forEach { promo ->
                array.put(
                    JSONObject().apply {
                        put("id", promo.id)
                        put("title", promo.title)
                        put("boutiqueName", promo.boutiqueName)
                        put("code", promo.code)
                        put("discountLabel", promo.discountLabel)
                        put("seasonTag", promo.seasonTag)
                        put("minSpendUsd", promo.minSpendUsd)
                        put("expiryLabel", promo.expiryLabel)
                        put("active", promo.active)
                        put("tone", promo.tone.name)
                    }
                )
            }
            return JSONObject().apply {
                put("bannerDismissed", state.bannerDismissed)
                put("promos", array)
            }.toString()
        }

        fun decodeState(rawJson: String): BoutiquePromoState {
            val root = JSONObject(rawJson)
            val dismissed = root.optBoolean("bannerDismissed", false)
            val array = root.optJSONArray("promos") ?: return BoutiquePromoState(bannerDismissed = dismissed)
            val decoded = buildList {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val title = obj.optString("title").trim()
                    val code = obj.optString("code").trim()
                    if (title.isEmpty() || code.isEmpty()) continue
                    add(
                        BoutiquePromo(
                            id = obj.optString("id").ifBlank { "promo_$i" },
                            title = title.take(80),
                            boutiqueName = obj.optString("boutiqueName").ifBlank { "Local Atelier" }.take(60),
                            code = code.uppercase().take(24),
                            discountLabel = obj.optString("discountLabel").ifBlank { "SALE" }.uppercase().take(24),
                            seasonTag = obj.optString("seasonTag").ifBlank { "SEASONAL SALE" }.uppercase().take(24),
                            minSpendUsd = obj.optDouble("minSpendUsd", 0.0).let { if (it.isNaN()) 0.0 else it.coerceIn(0.0, 50000.0) },
                            expiryLabel = obj.optString("expiryLabel").take(40),
                            active = obj.optBoolean("active", true),
                            tone = PromoTone.fromName(obj.optString("tone"))
                        )
                    )
                }
            }
            return BoutiquePromoState(
                promos = decoded,
                bannerDismissed = dismissed
            )
        }
    }
}
