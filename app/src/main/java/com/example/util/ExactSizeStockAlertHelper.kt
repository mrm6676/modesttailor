package com.example.util

import android.content.Context
import com.example.data.model.InventoryItem
import com.example.data.model.StyleProfile

data class StockAlertSnapshot(
    val initialized: Boolean = false,
    val acknowledgedIds: Set<String> = emptySet(),
    val pendingAlertIds: Set<String> = emptySet()
)

interface StockAlertStore {
    fun load(): StockAlertSnapshot
    fun save(snapshot: StockAlertSnapshot)
}

class InMemoryStockAlertStore(
    initialSnapshot: StockAlertSnapshot = StockAlertSnapshot()
) : StockAlertStore {
    private var snapshot: StockAlertSnapshot = initialSnapshot

    override fun load(): StockAlertSnapshot = snapshot

    override fun save(snapshot: StockAlertSnapshot) {
        this.snapshot = snapshot
    }
}

class SharedPreferencesStockAlertStore(
    context: Context,
    userId: String
) : StockAlertStore {
    private val safeUserId = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
    private val prefs = context.getSharedPreferences(
        "modest_tailor_stock_alerts_$safeUserId",
        Context.MODE_PRIVATE
    )

    override fun load(): StockAlertSnapshot {
        val initialized = prefs.getBoolean(KEY_INITIALIZED, false)
        val acknowledged = prefs.getStringSet(KEY_ACKNOWLEDGED_IDS, emptySet())?.toSet() ?: emptySet()
        val pending = prefs.getStringSet(KEY_PENDING_ALERT_IDS, emptySet())?.toSet() ?: emptySet()
        return StockAlertSnapshot(
            initialized = initialized,
            acknowledgedIds = acknowledged,
            pendingAlertIds = pending
        )
    }

    override fun save(snapshot: StockAlertSnapshot) {
        prefs.edit()
            .putBoolean(KEY_INITIALIZED, snapshot.initialized)
            .putStringSet(KEY_ACKNOWLEDGED_IDS, snapshot.acknowledgedIds)
            .putStringSet(KEY_PENDING_ALERT_IDS, snapshot.pendingAlertIds)
            .apply()
    }

    private companion object {
        const val KEY_INITIALIZED = "alerts_initialized"
        const val KEY_ACKNOWLEDGED_IDS = "acknowledged_stock_ids"
        const val KEY_PENDING_ALERT_IDS = "pending_alert_stock_ids"
    }
}

data class ExactSizeStockAlertState(
    val newMatchingItems: List<InventoryItem> = emptyList(),
    val unreadCount: Int = 0,
    val newItemIds: Set<String> = emptySet()
)

class ExactSizeStockAlertTracker(
    private val store: StockAlertStore = InMemoryStockAlertStore()
) {
    @Synchronized
    fun evaluate(
        inventory: List<InventoryItem>,
        profile: StyleProfile
    ): ExactSizeStockAlertState {
        val current = store.load()
        val inStockItems = inventory.filter { it.inStock && it.id.isNotBlank() }
        val inStockIds = inStockItems.map { it.id }.toSet()
        val sizeMatchedInStock = SizeMatchingHelper
            .partitionInventoryBySize(inStockItems, profile)
            .matchingItems
        val matchedById = sizeMatchedInStock.associateBy { it.id }

        if (!current.initialized) {
            val baselineAck = if (inStockIds.isEmpty()) emptySet() else inStockIds
            store.save(
                StockAlertSnapshot(
                    initialized = true,
                    acknowledgedIds = baselineAck,
                    pendingAlertIds = emptySet()
                )
            )
            return ExactSizeStockAlertState()
        }

        // Removing items that went out of stock ensures restocking them later triggers a fresh alert.
        val stillInStockAck = current.acknowledgedIds.intersect(inStockIds)
        val newlyArrivedMatchingIds = matchedById.keys - stillInStockAck
        val activePendingIds = (current.pendingAlertIds intersect matchedById.keys) + newlyArrivedMatchingIds

        val updatedSnapshot = StockAlertSnapshot(
            initialized = true,
            acknowledgedIds = stillInStockAck,
            pendingAlertIds = activePendingIds
        )
        if (updatedSnapshot != current) {
            store.save(updatedSnapshot)
        }

        val orderedNewItems = sizeMatchedInStock.filter { it.id in activePendingIds }
        return ExactSizeStockAlertState(
            newMatchingItems = orderedNewItems,
            unreadCount = orderedNewItems.size,
            newItemIds = orderedNewItems.map { it.id }.toSet()
        )
    }

    @Synchronized
    fun acknowledgeAll(currentInventory: List<InventoryItem>): ExactSizeStockAlertState {
        val current = store.load()
        val currentInStockIds = currentInventory
            .filter { it.inStock && it.id.isNotBlank() }
            .map { it.id }
            .toSet()

        store.save(
            StockAlertSnapshot(
                initialized = true,
                acknowledgedIds = (current.acknowledgedIds intersect currentInStockIds) + current.pendingAlertIds,
                pendingAlertIds = emptySet()
            )
        )
        return ExactSizeStockAlertState()
    }
}
