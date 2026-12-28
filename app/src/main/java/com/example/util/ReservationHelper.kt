package com.example.util

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID

object PickupSlotHelper {
    const val MIN_VALID_MS = 1_000_000_000_000L
    const val MAX_VALID_MS = 4_102_444_800_000L

    fun sanitize(slotMs: Long?): Long? =
        slotMs?.takeIf { it in MIN_VALID_MS..MAX_VALID_MS }

    fun formatSlot(slotMs: Long, locale: Locale = Locale.getDefault()): String = runCatching {
        SimpleDateFormat("EEE, MMM d • h:mm a", locale).format(Date(slotMs))
    }.getOrDefault("")

    /**
     * Combines a Material 3 DatePicker UTC midnight timestamp with a local hour/minute
     * so the calendar day never shifts across timezones.
     */
    fun combineDateAndTime(dateUtcMs: Long, hour: Int, minute: Int): Long {
        val utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            timeInMillis = dateUtcMs
        }
        val localCal = Calendar.getInstance().apply {
            clear()
            set(
                utcCal.get(Calendar.YEAR),
                utcCal.get(Calendar.MONTH),
                utcCal.get(Calendar.DAY_OF_MONTH),
                hour.coerceIn(0, 23),
                minute.coerceIn(0, 59),
                0
            )
            set(Calendar.MILLISECOND, 0)
        }
        return localCal.timeInMillis
    }

    /**
     * Converts a local pickup slot timestamp into UTC midnight millis for Material 3 DatePicker.
     */
    fun dateUtcMsFromSlot(slotMs: Long): Long {
        val localCal = Calendar.getInstance().apply {
            timeInMillis = slotMs
        }
        val utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            clear()
            set(
                localCal.get(Calendar.YEAR),
                localCal.get(Calendar.MONTH),
                localCal.get(Calendar.DAY_OF_MONTH),
                0,
                0,
                0
            )
            set(Calendar.MILLISECOND, 0)
        }
        return utcCal.timeInMillis
    }

    fun hourAndMinuteFromSlot(slotMs: Long): Pair<Int, Int> {
        val localCal = Calendar.getInstance().apply {
            timeInMillis = slotMs
        }
        return localCal.get(Calendar.HOUR_OF_DAY) to localCal.get(Calendar.MINUTE)
    }

    fun todayStartUtcMs(nowMs: Long = System.currentTimeMillis()): Long =
        dateUtcMsFromSlot(nowMs)
}

enum class ReservationStatus(val raw: String) {
    PENDING("Pending"),
    CONFIRMED("Confirmed"),
    READY("Ready for Pickup"),
    PICKED_UP("Picked Up"),
    CANCELLED("Cancelled");

    fun nextStatus(): ReservationStatus = when (this) {
        PENDING -> CONFIRMED
        CONFIRMED -> READY
        READY -> PICKED_UP
        PICKED_UP -> PICKED_UP
        CANCELLED -> PENDING
    }

    companion object {
        fun fromRaw(raw: String?): ReservationStatus =
            entries.firstOrNull { it.raw.equals(raw?.trim(), ignoreCase = true) } ?: PENDING
    }
}

data class BoutiqueReservation(
    val id: String,
    val createdAtMs: Long = System.currentTimeMillis(),
    val status: ReservationStatus = ReservationStatus.PENDING,
    val items: List<ShoppingBagItem> = emptyList(),
    val appliedPromoCode: String = "",
    val subtotalUsd: Double = 0.0,
    val discountUsd: Double = 0.0,
    val alterationCostUsd: Double = 0.0,
    val netTotalUsd: Double = 0.0,
    val pickupNotes: String = "",
    val pickupSlotMs: Long? = null,
    val boutiques: List<String> = emptyList()
) {
    val totalQuantity: Int
        get() = items.sumOf { it.quantity.coerceAtLeast(0) }

    val formattedDate: String
        get() = runCatching {
            SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(createdAtMs))
        }.getOrDefault("")

    val formattedPickupSlot: String?
        get() = PickupSlotHelper.sanitize(pickupSlotMs)?.let { PickupSlotHelper.formatSlot(it) }

    fun buildShareableText(currency: AppCurrency): String {
        val lines = mutableListOf<String>()
        lines += "Modest Tailor — Boutique Reservation #${id.takeLast(6).uppercase(Locale.US)}"
        lines += "Status: ${status.raw} • $formattedDate"
        formattedPickupSlot?.let { slot ->
            lines += "Pickup Slot: $slot"
        }
        if (boutiques.isNotEmpty()) {
            lines += "Boutiques: ${boutiques.joinToString(", ")}"
        }
        lines += "-----------------------------------"
        for (item in items) {
            val altSuffix = if (item.lineAlterationTotalUsd > 0.0) {
                " + ${AtelierPlanningHelper.formatUsd(item.lineAlterationTotalUsd, currency)} est. tailoring"
            } else {
                ""
            }
            lines += "${item.quantity}x ${item.name} — ${AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currency)}$altSuffix"
        }
        lines += "-----------------------------------"
        lines += "Garments Subtotal: ${AtelierPlanningHelper.formatUsd(subtotalUsd, currency)}"
        if (discountUsd > 0.0 && appliedPromoCode.isNotBlank()) {
            lines += "Promo $appliedPromoCode: -${AtelierPlanningHelper.formatUsd(discountUsd, currency)}"
        }
        if (alterationCostUsd > 0.0) {
            lines += "Est. Alterations: +${AtelierPlanningHelper.formatUsd(alterationCostUsd, currency)}"
        }
        lines += "Estimated Total: ${AtelierPlanningHelper.formatUsd(netTotalUsd, currency)}"
        if (pickupNotes.isNotBlank()) {
            lines += "Pickup Notes: $pickupNotes"
        }
        return lines.joinToString("\n")
    }
}

interface ReservationStore {
    fun load(): List<BoutiqueReservation>
    fun save(reservations: List<BoutiqueReservation>)
}

class InMemoryReservationStore(
    initial: List<BoutiqueReservation> = emptyList()
) : ReservationStore {
    private var current: List<BoutiqueReservation> = initial
    override fun load(): List<BoutiqueReservation> = current
    override fun save(reservations: List<BoutiqueReservation>) {
        current = reservations
    }
}

class SharedPreferencesReservationStore(
    context: Context,
    scopeKey: String = "guest"
) : ReservationStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val storageKey = "reservations_${scopeKey.ifBlank { "guest" }}"

    override fun load(): List<BoutiqueReservation> {
        val raw = prefs.getString(storageKey, null).orEmpty()
        return decodeListJson(raw)
    }

    override fun save(reservations: List<BoutiqueReservation>) {
        prefs.edit().putString(storageKey, encodeListJson(reservations)).apply()
    }

    companion object {
        private const val PREFS_NAME = "modest_tailor_reservations"
        const val MAX_RESERVATIONS = 50

        fun encodeListJson(list: List<BoutiqueReservation>): String {
            val array = JSONArray()
            for (res in list.take(MAX_RESERVATIONS)) {
                array.put(
                    JSONObject().apply {
                        put("id", res.id.take(120))
                        put("createdAtMs", res.createdAtMs)
                        put("status", res.status.raw)
                        put("appliedPromoCode", PromoDiscountHelper.normalizeCode(res.appliedPromoCode))
                        put("items", JSONArray(SharedPreferencesShoppingBagStore.encodeItemsJson(res.items)))
                        put("subtotalUsd", res.subtotalUsd.coerceIn(0.0, 100_000.0))
                        put("discountUsd", res.discountUsd.coerceIn(0.0, 100_000.0))
                        put("alterationCostUsd", res.alterationCostUsd.coerceIn(0.0, 25_000.0))
                        put("netTotalUsd", res.netTotalUsd.coerceIn(0.0, 125_000.0))
                        put("pickupNotes", res.pickupNotes.take(300))
                        PickupSlotHelper.sanitize(res.pickupSlotMs)?.let { put("pickupSlotMs", it) }
                        put("boutiques", JSONArray(res.boutiques.take(20)))
                    }
                )
            }
            return array.toString()
        }

        fun decodeListJson(raw: String): List<BoutiqueReservation> {
            if (raw.isBlank()) return emptyList()
            return try {
                val array = JSONArray(raw)
                buildList {
                    for (i in 0 until array.length().coerceAtMost(MAX_RESERVATIONS)) {
                        val obj = array.optJSONObject(i) ?: continue
                        val id = obj.optString("id", "").trim()
                        if (id.isEmpty()) continue
                        val itemsJson = obj.optJSONArray("items")?.toString().orEmpty()
                        val boutiquesArr = obj.optJSONArray("boutiques")
                        val boutiques = buildList {
                            if (boutiquesArr != null) {
                                for (j in 0 until boutiquesArr.length().coerceAtMost(20)) {
                                    val name = boutiquesArr.optString(j, "").trim()
                                    if (name.isNotEmpty()) add(name)
                                }
                            }
                        }
                        add(
                            BoutiqueReservation(
                                id = id,
                                createdAtMs = obj.optLong("createdAtMs", System.currentTimeMillis()),
                                status = ReservationStatus.fromRaw(obj.optString("status", "Pending")),
                                items = SharedPreferencesShoppingBagStore.decodeItemsJson(itemsJson),
                                appliedPromoCode = PromoDiscountHelper.normalizeCode(obj.optString("appliedPromoCode", "")),
                                subtotalUsd = obj.optDouble("subtotalUsd", 0.0).coerceIn(0.0, 100_000.0),
                                discountUsd = obj.optDouble("discountUsd", 0.0).coerceIn(0.0, 100_000.0),
                                alterationCostUsd = obj.optDouble("alterationCostUsd", 0.0).coerceIn(0.0, 25_000.0),
                                netTotalUsd = obj.optDouble("netTotalUsd", 0.0).coerceIn(0.0, 125_000.0),
                                pickupNotes = obj.optString("pickupNotes", "").take(300),
                                pickupSlotMs = if (obj.has("pickupSlotMs") && !obj.isNull("pickupSlotMs")) {
                                    PickupSlotHelper.sanitize(obj.optLong("pickupSlotMs", 0L))
                                } else null,
                                boutiques = boutiques
                            )
                        )
                    }
                }
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
}

class ReservationController(
    private val store: ReservationStore,
    private val onStatusMessage: (String) -> Unit,
    private val onUpsertCloud: ((BoutiqueReservation) -> Unit)? = null,
    private val onDeleteCloud: ((String) -> Unit)? = null
) {
    private val _reservations = MutableStateFlow(store.load())
    val reservations: StateFlow<List<BoutiqueReservation>> = _reservations.asStateFlow()

    private fun saveLocal(next: List<BoutiqueReservation>) {
        val sorted = next.sortedByDescending { it.createdAtMs }.take(SharedPreferencesReservationStore.MAX_RESERVATIONS)
        _reservations.value = sorted
        store.save(sorted)
    }

    fun replaceFromCloud(cloudList: List<BoutiqueReservation>) {
        saveLocal(cloudList)
    }

    fun createFromBag(
        bagState: ShoppingBagState,
        promos: List<BoutiquePromo>,
        pickupNotes: String = "",
        pickupSlotMs: Long? = null
    ): BoutiqueReservation? {
        if (bagState.items.isEmpty()) return null
        val eval = bagState.evaluatePromo(promos)
        val boutiques = bagState.items
            .map { it.boutiqueName.ifBlank { "Local Atelier" } }
            .distinct()
            .take(20)
        val reservation = BoutiqueReservation(
            id = "res_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(6)}",
            createdAtMs = System.currentTimeMillis(),
            status = ReservationStatus.PENDING,
            items = bagState.items,
            appliedPromoCode = if (eval.hasDiscount) eval.normalizedCode else "",
            subtotalUsd = bagState.subtotalUsd,
            discountUsd = eval.discountUsd,
            alterationCostUsd = bagState.alterationSubtotalUsd,
            netTotalUsd = eval.netTotalUsd + bagState.alterationSubtotalUsd,
            pickupNotes = pickupNotes.trim().take(300),
            pickupSlotMs = PickupSlotHelper.sanitize(pickupSlotMs),
            boutiques = boutiques
        )
        saveLocal(listOf(reservation) + _reservations.value)
        onUpsertCloud?.invoke(reservation)
        onStatusMessage("Saved boutique reservation #${reservation.id.takeLast(6).uppercase(Locale.US)}.")
        return reservation
    }

    fun updateStatus(reservationId: String, nextStatus: ReservationStatus) {
        val target = _reservations.value.firstOrNull { it.id == reservationId } ?: return
        val updated = target.copy(status = nextStatus)
        saveLocal(_reservations.value.map { if (it.id == reservationId) updated else it })
        onUpsertCloud?.invoke(updated)
        onStatusMessage("Updated reservation status to ${nextStatus.raw}.")
    }

    fun updatePickupNotes(reservationId: String, notes: String) {
        val target = _reservations.value.firstOrNull { it.id == reservationId } ?: return
        val updated = target.copy(pickupNotes = notes.trim().take(300))
        saveLocal(_reservations.value.map { if (it.id == reservationId) updated else it })
        onUpsertCloud?.invoke(updated)
    }

    fun updatePickupSlot(reservationId: String, pickupSlotMs: Long?) {
        val target = _reservations.value.firstOrNull { it.id == reservationId } ?: return
        val sanitized = PickupSlotHelper.sanitize(pickupSlotMs)
        val updated = target.copy(pickupSlotMs = sanitized)
        saveLocal(_reservations.value.map { if (it.id == reservationId) updated else it })
        onUpsertCloud?.invoke(updated)
        onStatusMessage(
            if (sanitized != null) {
                "Pickup slot updated to ${PickupSlotHelper.formatSlot(sanitized)}."
            } else {
                "Cleared reservation pickup slot."
            }
        )
    }

    fun deleteReservation(reservationId: String) {
        val remaining = _reservations.value.filterNot { it.id == reservationId }
        if (remaining.size == _reservations.value.size) return
        saveLocal(remaining)
        onDeleteCloud?.invoke(reservationId)
        onStatusMessage("Removed reservation from history.")
    }
}

data class ReservationActions(
    val onSaveFromBag: (pickupNotes: String, pickupSlotMs: Long?) -> Unit = { _, _ -> },
    val onUpdateStatus: (reservationId: String, status: ReservationStatus) -> Unit = { _, _ -> },
    val onUpdatePickupNotes: (reservationId: String, notes: String) -> Unit = { _, _ -> },
    val onUpdatePickupSlot: (reservationId: String, pickupSlotMs: Long?) -> Unit = { _, _ -> },
    val onDelete: (reservationId: String) -> Unit = {}
)
