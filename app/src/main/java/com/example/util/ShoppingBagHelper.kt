package com.example.util

import android.content.Context
import com.example.data.model.InventoryItem
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class ShoppingBagItem(
    val id: String,
    val inventoryItemId: String = "",
    val name: String,
    val boutiqueName: String = "Local Atelier",
    val color: String = "",
    val sizeLabel: String = "",
    val category: String = "",
    val unitPriceUsd: Double = 0.0,
    val quantity: Int = 1,
    val inStock: Boolean = true,
    val alterationCostUsd: Double = 0.0
) {
    val lineTotalUsd: Double
        get() = unitPriceUsd.coerceAtLeast(0.0) * quantity.coerceAtLeast(0)

    val lineAlterationTotalUsd: Double
        get() = alterationCostUsd.coerceAtLeast(0.0) * quantity.coerceAtLeast(0)
}

data class ShoppingBagState(
    val items: List<ShoppingBagItem> = emptyList(),
    val appliedPromoCode: String = ""
) {
    val isEmpty: Boolean
        get() = items.isEmpty()

    val totalQuantity: Int
        get() = items.sumOf { it.quantity.coerceAtLeast(0) }

    val distinctCount: Int
        get() = items.size

    val subtotalUsd: Double
        get() = items.sumOf { it.lineTotalUsd }

    val alterationSubtotalUsd: Double
        get() = items.sumOf { it.lineAlterationTotalUsd }

    val boutiqueSubtotals: List<Pair<String, Double>>
        get() = items
            .groupBy { it.boutiqueName.ifBlank { "Local Atelier" } }
            .entries
            .map { (boutique, group) -> boutique to group.sumOf { it.lineTotalUsd } }
            .sortedByDescending { it.second }

    fun quantityForInventoryItem(inventoryItemId: String): Int {
        if (inventoryItemId.isBlank()) return 0
        return items.filter { it.inventoryItemId == inventoryItemId }.sumOf { it.quantity }
    }

    fun evaluatePromo(promos: List<BoutiquePromo>): PromoEvaluation {
        val asChecklist = items.map { bagItem ->
            ShoppingChecklistItem(
                id = bagItem.id,
                name = bagItem.name,
                boutiqueName = bagItem.boutiqueName,
                priceUsd = bagItem.lineTotalUsd,
                sizeNote = bagItem.sizeLabel,
                purchased = false
            )
        }
        return PromoDiscountHelper.evaluate(
            rawCode = appliedPromoCode,
            promos = promos,
            shoppingList = asChecklist
        )
    }

    fun netTotalUsd(promos: List<BoutiquePromo>): Double {
        return evaluatePromo(promos).netTotalUsd + alterationSubtotalUsd
    }

    fun buildShareableSummary(
        promos: List<BoutiquePromo>,
        currency: AppCurrency
    ): String {
        val evaluation = evaluatePromo(promos)
        val lines = mutableListOf<String>()
        lines += "Modest Tailor — Boutique Bag Summary"
        lines += "-----------------------------------"
        for (item in items) {
            val detailParts = buildList {
                if (item.sizeLabel.isNotBlank()) add(item.sizeLabel)
                if (item.color.isNotBlank()) add(item.color)
                if (item.boutiqueName.isNotBlank()) add(item.boutiqueName)
            }
            val meta = if (detailParts.isNotEmpty()) " (${detailParts.joinToString(" • ")})" else ""
            val altSuffix = if (item.lineAlterationTotalUsd > 0.0) {
                " + ${AtelierPlanningHelper.formatUsd(item.lineAlterationTotalUsd, currency)} est. tailoring"
            } else {
                ""
            }
            lines += "${item.quantity}x ${item.name}$meta — ${AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currency)}$altSuffix"
        }
        lines += "-----------------------------------"
        lines += "Subtotal: ${AtelierPlanningHelper.formatUsd(subtotalUsd, currency)}"
        if (evaluation.hasDiscount && evaluation.promo != null) {
            lines += "Promo ${evaluation.normalizedCode} (${evaluation.promo.discountLabel}): -${AtelierPlanningHelper.formatUsd(evaluation.discountUsd, currency)}"
        }
        if (alterationSubtotalUsd > 0.0) {
            lines += "Est. Alterations: +${AtelierPlanningHelper.formatUsd(alterationSubtotalUsd, currency)}"
        }
        lines += "Estimated Total: ${AtelierPlanningHelper.formatUsd(evaluation.netTotalUsd + alterationSubtotalUsd, currency)}"
        return lines.joinToString("\n")
    }
}

interface ShoppingBagStore {
    fun load(): ShoppingBagState
    fun save(state: ShoppingBagState)
}

class InMemoryShoppingBagStore(
    initial: ShoppingBagState = ShoppingBagState()
) : ShoppingBagStore {
    private var current: ShoppingBagState = initial
    override fun load(): ShoppingBagState = current
    override fun save(state: ShoppingBagState) {
        current = state
    }
}

class SharedPreferencesShoppingBagStore(
    context: Context,
    scopeKey: String = "guest"
) : ShoppingBagStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val storageKey = "bag_state_${scopeKey.ifBlank { "guest" }}"

    override fun load(): ShoppingBagState {
        val raw = prefs.getString(storageKey, null).orEmpty()
        return decodeState(raw)
    }

    override fun save(state: ShoppingBagState) {
        prefs.edit().putString(storageKey, encodeState(state)).apply()
    }

    companion object {
        private const val PREFS_NAME = "modest_tailor_shopping_bag"

        fun encodeItemsJson(items: List<ShoppingBagItem>): String {
            val array = JSONArray()
            for (item in items.take(MAX_BAG_ITEMS)) {
                array.put(
                    JSONObject().apply {
                        put("id", item.id.take(80))
                        put("inventoryItemId", item.inventoryItemId.take(128))
                        put("name", item.name.take(120))
                        put("boutiqueName", item.boutiqueName.take(80))
                        put("color", item.color.take(50))
                        put("sizeLabel", item.sizeLabel.take(40))
                        put("category", item.category.take(40))
                        put("unitPriceUsd", item.unitPriceUsd.coerceIn(0.0, 50_000.0))
                        put("quantity", item.quantity.coerceIn(1, MAX_ITEM_QTY))
                        put("inStock", item.inStock)
                        put("alterationCostUsd", item.alterationCostUsd.coerceIn(0.0, 5000.0))
                    }
                )
            }
            return array.toString()
        }

        fun decodeItemsJson(raw: String): List<ShoppingBagItem> {
            if (raw.isBlank()) return emptyList()
            return try {
                val array = JSONArray(raw)
                val results = mutableListOf<ShoppingBagItem>()
                for (i in 0 until array.length().coerceAtMost(MAX_BAG_ITEMS)) {
                    val obj = array.optJSONObject(i) ?: continue
                    val name = obj.optString("name", "").trim()
                    if (name.isEmpty()) continue
                    results += ShoppingBagItem(
                        id = obj.optString("id", "").ifBlank { "bag_$i" },
                        inventoryItemId = obj.optString("inventoryItemId", ""),
                        name = name,
                        boutiqueName = obj.optString("boutiqueName", "Local Atelier").ifBlank { "Local Atelier" },
                        color = obj.optString("color", ""),
                        sizeLabel = obj.optString("sizeLabel", ""),
                        category = obj.optString("category", ""),
                        unitPriceUsd = obj.optDouble("unitPriceUsd", 0.0).let {
                            if (it.isNaN()) 0.0 else it.coerceIn(0.0, 50_000.0)
                        },
                        quantity = obj.optInt("quantity", 1).coerceIn(1, MAX_ITEM_QTY),
                        inStock = obj.optBoolean("inStock", true),
                        alterationCostUsd = obj.optDouble("alterationCostUsd", 0.0).let {
                            if (it.isNaN()) 0.0 else it.coerceIn(0.0, 5000.0)
                        }
                    )
                }
                results
            } catch (_: Exception) {
                emptyList()
            }
        }

        fun encodeState(state: ShoppingBagState): String {
            return JSONObject().apply {
                put("appliedPromoCode", PromoDiscountHelper.normalizeCode(state.appliedPromoCode))
                put("items", JSONArray(encodeItemsJson(state.items)))
            }.toString()
        }

        fun decodeState(raw: String): ShoppingBagState {
            if (raw.isBlank()) return ShoppingBagState()
            return try {
                val obj = JSONObject(raw)
                val promo = PromoDiscountHelper.normalizeCode(obj.optString("appliedPromoCode", ""))
                val itemsRaw = obj.optJSONArray("items")?.toString().orEmpty()
                ShoppingBagState(
                    items = decodeItemsJson(itemsRaw),
                    appliedPromoCode = promo
                )
            } catch (_: Exception) {
                ShoppingBagState()
            }
        }

        const val MAX_BAG_ITEMS = 60
        const val MAX_ITEM_QTY = 99
    }
}

class ShoppingBagController(
    private val store: ShoppingBagStore,
    private val onStatusMessage: (String) -> Unit,
    private val onStateChanged: ((ShoppingBagState) -> Unit)? = null
) {
    private val _state = kotlinx.coroutines.flow.MutableStateFlow(store.load())
    val state: kotlinx.coroutines.flow.StateFlow<ShoppingBagState> = _state

    private fun commit(next: ShoppingBagState, notifyCloud: Boolean = true) {
        _state.value = next
        store.save(next)
        if (notifyCloud) {
            onStateChanged?.invoke(next)
        }
    }

    /**
     * Replaces local bag state from a cloud snapshot without re-triggering onStateChanged.
     */
    fun replaceStateFromCloud(cloudState: ShoppingBagState) {
        commit(cloudState, notifyCloud = false)
    }

    fun addFromInventory(item: InventoryItem) {
        val current = _state.value
        val existing = current.items.firstOrNull {
            (item.id.isNotBlank() && it.inventoryItemId == item.id) ||
                (it.name.equals(item.name, ignoreCase = true) &&
                    it.boutiqueName.equals(item.boutiqueName, ignoreCase = true))
        }
        val nextItems = if (existing != null) {
            val nextQty = (existing.quantity + 1).coerceAtMost(SharedPreferencesShoppingBagStore.MAX_ITEM_QTY)
            current.items.map {
                if (it.id == existing.id) {
                    it.copy(
                        quantity = nextQty,
                        unitPriceUsd = item.priceUsd.coerceAtLeast(0.0),
                        inStock = item.inStock,
                        alterationCostUsd = item.alterationCostUsd.coerceAtLeast(0.0)
                    )
                } else {
                    it
                }
            }
        } else {
            val newBagItem = ShoppingBagItem(
                id = "bag_${UUID.randomUUID().toString().take(10)}",
                inventoryItemId = item.id,
                name = item.name.trim().ifBlank { "Boutique Garment" },
                boutiqueName = item.boutiqueName.trim().ifBlank { "Local Atelier" },
                color = item.color.trim(),
                sizeLabel = item.sizeRange.trim(),
                category = item.category.trim(),
                unitPriceUsd = item.priceUsd.coerceAtLeast(0.0),
                quantity = 1,
                inStock = item.inStock,
                alterationCostUsd = item.alterationCostUsd.coerceAtLeast(0.0)
            )
            (current.items + newBagItem).take(SharedPreferencesShoppingBagStore.MAX_BAG_ITEMS)
        }
        commit(current.copy(items = nextItems))
        val msg = if (existing != null) {
            "Updated \"${item.name}\" quantity in Shopping Bag."
        } else {
            "Added \"${item.name}\" to Shopping Bag."
        }
        onStatusMessage(msg)
    }

    fun increment(itemId: String) {
        val current = _state.value
        val nextItems = current.items.map { item ->
            if (item.id == itemId) {
                item.copy(quantity = (item.quantity + 1).coerceAtMost(SharedPreferencesShoppingBagStore.MAX_ITEM_QTY))
            } else {
                item
            }
        }
        commit(current.copy(items = nextItems))
    }

    fun decrement(itemId: String) {
        val current = _state.value
        val target = current.items.firstOrNull { it.id == itemId } ?: return
        val nextItems = if (target.quantity <= 1) {
            current.items.filterNot { it.id == itemId }
        } else {
            current.items.map { item ->
                if (item.id == itemId) item.copy(quantity = item.quantity - 1) else item
            }
        }
        commit(current.copy(items = nextItems))
    }

    fun removeItem(itemId: String) {
        val current = _state.value
        val target = current.items.firstOrNull { it.id == itemId } ?: return
        commit(current.copy(items = current.items.filterNot { it.id == itemId }))
        onStatusMessage("Removed \"${target.name}\" from Shopping Bag.")
    }

    fun clearBag() {
        val current = _state.value
        if (current.items.isEmpty() && current.appliedPromoCode.isBlank()) return
        commit(ShoppingBagState())
        onStatusMessage("Cleared Shopping Bag.")
    }

    fun applyPromoCode(rawCode: String) {
        val normalized = PromoDiscountHelper.normalizeCode(rawCode)
        val current = _state.value
        if (normalized == current.appliedPromoCode) return
        commit(current.copy(appliedPromoCode = normalized))
        if (normalized.isNotBlank()) {
            onStatusMessage("Applied code $normalized in Shopping Bag.")
        }
    }

    fun clearPromoCode() {
        val current = _state.value
        if (current.appliedPromoCode.isBlank()) return
        commit(current.copy(appliedPromoCode = ""))
        onStatusMessage("Removed promo code from Shopping Bag.")
    }
}

data class ShoppingBagActions(
    val onAddFromInventory: (InventoryItem) -> Unit = {},
    val onIncrement: (String) -> Unit = {},
    val onDecrement: (String) -> Unit = {},
    val onRemoveItem: (String) -> Unit = {},
    val onClearBag: () -> Unit = {},
    val onApplyPromoCode: (String) -> Unit = {},
    val onClearPromoCode: () -> Unit = {},
    val onMoveToPlanner: () -> Unit = {}
)
