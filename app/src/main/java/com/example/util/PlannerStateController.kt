package com.example.util

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

/**
 * Shared mutation controller for budget, shopping checklist, and travel capsule state.
 * Used identically by both GuestAtelierViewModel and ModestTailorViewModel.
 */
class PlannerStateController(
    private val store: PlannerStore,
    private val onStatusMessage: (String) -> Unit,
    private val onStateChanged: (AtelierPlannerState) -> Unit = {}
) {
    private val _state = MutableStateFlow(store.load())
    val state: StateFlow<AtelierPlannerState> = _state.asStateFlow()

    private fun update(transform: (AtelierPlannerState) -> AtelierPlannerState) {
        val next = transform(_state.value)
        _state.value = next
        store.save(next)
        onStateChanged(next)
    }

    fun replaceStateFromCloud(next: AtelierPlannerState) {
        _state.value = next
        store.save(next)
    }

    fun applyPromoCode(rawCode: String) {
        val normalized = PromoDiscountHelper.normalizeCode(rawCode)
        update { it.copy(appliedPromoCode = normalized) }
        if (normalized.isNotEmpty()) {
            onStatusMessage("Applied promo code $normalized in Planner.")
        }
    }

    fun clearPromoCode() {
        val previous = _state.value.appliedPromoCode
        update { it.copy(appliedPromoCode = "") }
        if (previous.isNotEmpty()) {
            onStatusMessage("Removed promo code $previous.")
        }
    }

    fun setBudgetCap(budgetCapUsd: Double) {
        val normalized = budgetCapUsd.coerceIn(10.0, 50_000.0)
        update { it.copy(budgetCapUsd = normalized) }
        onStatusMessage("Updated wardrobe budget to ${AtelierPlanningHelper.formatUsd(normalized)}.")
    }

    fun addShoppingItemsFromOutfit(
        outfitTitle: String,
        breakdown: OutfitPriceBreakdown,
        profile: com.example.data.model.StyleProfile? = null
    ) {
        val candidates = AtelierPlanningHelper.shoppingItemsFromBreakdown(outfitTitle, breakdown, profile)
        if (candidates.isEmpty()) return

        var addedCount = 0
        update { current ->
            val existingKeys = current.shoppingList.map {
                "${it.name.trim().lowercase()}|${it.sourceOutfitTitle.trim().lowercase()}"
            }.toSet()
            val fresh = candidates.filter { item ->
                val key = "${item.name.trim().lowercase()}|${item.sourceOutfitTitle.trim().lowercase()}"
                key !in existingKeys
            }
            addedCount = fresh.size
            if (fresh.isEmpty()) current else current.copy(shoppingList = fresh + current.shoppingList)
        }

        if (addedCount > 0) {
            onStatusMessage("Added $addedCount item${if (addedCount == 1) "" else "s"} from \"$outfitTitle\" to Shopping List.")
        } else {
            onStatusMessage("Pieces from \"$outfitTitle\" are already on your Shopping List.")
        }
    }

    fun addCustomShoppingItem(
        name: String,
        boutiqueName: String,
        priceUsd: Double,
        sizeNote: String = "",
        category: String = ""
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        val resolvedCategory = category.trim().ifBlank { AtelierPlanningHelper.inferPieceCategory(cleanName) }
        val newItem = ShoppingChecklistItem(
            id = "shop_${UUID.randomUUID()}",
            name = cleanName,
            boutiqueName = boutiqueName.trim().ifBlank { "Local Boutique" },
            priceUsd = priceUsd.coerceAtLeast(0.0),
            sizeNote = sizeNote.trim(),
            sourceOutfitTitle = "Custom",
            category = resolvedCategory,
            purchased = false
        )
        update { it.copy(shoppingList = listOf(newItem) + it.shoppingList) }
        onStatusMessage("Added \"$cleanName\" (${AtelierPlanningHelper.formatUsd(newItem.priceUsd)}) to Shopping List.")
    }

    fun importShoppingBagItems(bagState: ShoppingBagState) {
        if (bagState.items.isEmpty()) return
        var addedCount = 0
        var updatedCount = 0
        update { current ->
            val nextList = current.shoppingList.toMutableList()
            for (bagItem in bagState.items) {
                val label = if (bagItem.quantity > 1) {
                    "${bagItem.name} (x${bagItem.quantity})"
                } else {
                    bagItem.name
                }
                val matchIndex = nextList.indexOfFirst {
                    it.name.equals(bagItem.name, ignoreCase = true) &&
                        it.boutiqueName.equals(bagItem.boutiqueName, ignoreCase = true)
                }
                if (matchIndex >= 0) {
                    val existing = nextList[matchIndex]
                    nextList[matchIndex] = existing.copy(
                        name = label,
                        priceUsd = bagItem.lineTotalUsd,
                        sizeNote = bagItem.sizeLabel.ifBlank { existing.sizeNote },
                        purchased = false,
                        alterationCostUsd = bagItem.lineAlterationTotalUsd
                    )
                    updatedCount++
                } else {
                    val existingLabelIdx = nextList.indexOfFirst {
                        it.name.equals(label, ignoreCase = true) &&
                            it.boutiqueName.equals(bagItem.boutiqueName, ignoreCase = true)
                    }
                    if (existingLabelIdx >= 0) {
                        val existing = nextList[existingLabelIdx]
                        nextList[existingLabelIdx] = existing.copy(
                            priceUsd = bagItem.lineTotalUsd,
                            sizeNote = bagItem.sizeLabel.ifBlank { existing.sizeNote },
                            purchased = false,
                            alterationCostUsd = bagItem.lineAlterationTotalUsd
                        )
                        updatedCount++
                    } else {
                        nextList.add(
                            0,
                            ShoppingChecklistItem(
                                id = "shop_${UUID.randomUUID()}",
                                name = label,
                                boutiqueName = bagItem.boutiqueName.ifBlank { "Local Atelier" },
                                priceUsd = bagItem.lineTotalUsd,
                                sizeNote = bagItem.sizeLabel,
                                category = bagItem.category.ifBlank {
                                    AtelierPlanningHelper.inferPieceCategory(bagItem.name)
                                },
                                purchased = false,
                                alterationCostUsd = bagItem.lineAlterationTotalUsd
                            )
                        )
                        addedCount++
                    }
                }
            }
            val nextPromo = bagState.appliedPromoCode.ifBlank { current.appliedPromoCode }
            current.copy(
                shoppingList = nextList,
                appliedPromoCode = PromoDiscountHelper.normalizeCode(nextPromo)
            )
        }
        val summary = buildString {
            append("Moved ${bagState.totalQuantity} bag item")
            if (bagState.totalQuantity != 1) append("s")
            append(" to Shopping List")
            if (bagState.appliedPromoCode.isNotBlank()) {
                append(" with code ${bagState.appliedPromoCode}")
            }
            append(".")
        }
        onStatusMessage(summary)
    }

    fun toggleShoppingPurchased(itemId: String) {
        update { current ->
            current.copy(
                shoppingList = current.shoppingList.map { item ->
                    if (item.id == itemId) item.copy(purchased = !item.purchased) else item
                }
            )
        }
    }

    fun deleteShoppingItem(itemId: String) {
        update { current ->
            current.copy(shoppingList = current.shoppingList.filterNot { it.id == itemId })
        }
    }

    fun clearPurchasedShoppingItems() {
        var removed = 0
        update { current ->
            val remaining = current.shoppingList.filterNot { it.purchased }
            removed = current.shoppingList.size - remaining.size
            current.copy(shoppingList = remaining)
        }
        if (removed > 0) {
            onStatusMessage("Cleared $removed purchased item${if (removed == 1) "" else "s"}.")
        }
    }

    fun updateCapsuleMeta(tripName: String, daysCount: Int, climate: String) {
        update { current ->
            current.copy(
                capsule = current.capsule.copy(
                    tripName = tripName.trim().ifBlank { "Weekend Getaway" },
                    daysCount = daysCount.coerceIn(1, 30),
                    climate = climate.trim().ifBlank { "Mild / All-Season" }
                )
            )
        }
    }

    fun toggleOutfitInCapsule(outfitId: String, outfitTitle: String = "") {
        var added = false
        update { current ->
            val exists = outfitId in current.capsule.includedOutfitIds
            added = !exists
            val nextIds = if (exists) {
                current.capsule.includedOutfitIds - outfitId
            } else {
                current.capsule.includedOutfitIds + outfitId
            }
            current.copy(capsule = current.capsule.copy(includedOutfitIds = nextIds))
        }
        if (outfitTitle.isNotBlank()) {
            onStatusMessage(
                if (added) {
                    "Added \"$outfitTitle\" to Travel Capsule."
                } else {
                    "Removed \"$outfitTitle\" from Travel Capsule."
                }
            )
        }
    }

    fun addCustomPackingItem(label: String) {
        val clean = label.trim()
        if (clean.isEmpty()) return
        update { current ->
            if (current.capsule.customItems.any { it.equals(clean, ignoreCase = true) }) {
                current
            } else {
                current.copy(
                    capsule = current.capsule.copy(customItems = current.capsule.customItems + clean)
                )
            }
        }
    }

    fun removeCustomPackingItem(label: String) {
        update { current ->
            val key = "custom:${label.trim().lowercase()}"
            current.copy(
                capsule = current.capsule.copy(
                    customItems = current.capsule.customItems.filterNot { it.equals(label, ignoreCase = true) },
                    packedItemKeys = current.capsule.packedItemKeys - key
                )
            )
        }
    }

    fun togglePackingItemPacked(key: String) {
        update { current ->
            val nextPacked = if (key in current.capsule.packedItemKeys) {
                current.capsule.packedItemKeys - key
            } else {
                current.capsule.packedItemKeys + key
            }
            current.copy(capsule = current.capsule.copy(packedItemKeys = nextPacked))
        }
    }
}

data class PlannerActions(
    val onSetBudgetCap: (Double) -> Unit = {},
    val onAddShoppingFromOutfit: (outfitTitle: String, breakdown: OutfitPriceBreakdown) -> Unit = { _, _ -> },
    val onAddCustomShoppingItem: (name: String, boutique: String, priceUsd: Double, sizeNote: String) -> Unit = { _, _, _, _ -> },
    val onToggleShoppingPurchased: (itemId: String) -> Unit = {},
    val onDeleteShoppingItem: (itemId: String) -> Unit = {},
    val onClearPurchasedShopping: () -> Unit = {},
    val onUpdateCapsuleMeta: (tripName: String, daysCount: Int, climate: String) -> Unit = { _, _, _ -> },
    val onToggleOutfitInCapsule: (outfitId: String, outfitTitle: String) -> Unit = { _, _ -> },
    val onAddCustomPackingItem: (label: String) -> Unit = {},
    val onRemoveCustomPackingItem: (label: String) -> Unit = {},
    val onTogglePackingItemPacked: (key: String) -> Unit = {},
    val onApplyPromoCode: (String) -> Unit = {},
    val onClearPromoCode: () -> Unit = {}
)
