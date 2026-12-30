package com.example.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiqueReservation
import com.example.util.CalendarExportHelper
import com.example.util.LocalAppCurrency
import com.example.util.PickupSlotHelper
import com.example.util.ReservationActions
import com.example.util.ReservationStatus
import java.util.Locale

@Composable
internal fun ReservationsHistoryList(
    reservations: List<BoutiqueReservation>,
    isAuthenticated: Boolean,
    isSyncedToCloud: Boolean,
    reservationActions: ReservationActions,
    onShareReservation: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    var editingSlotReservationId by rememberSaveable { mutableStateOf<String?>(null) }
    var calendarExportReservationId by rememberSaveable { mutableStateOf<String?>(null) }
    var openCalendarAfterSlotPick by rememberSaveable { mutableStateOf(false) }

    val errorCalendarUnavailable = stringResource(R.string.calendar_export_unavailable_toast)
    val chooserTitle = stringResource(R.string.calendar_export_chooser_title)
    val exportedToast = stringResource(R.string.calendar_export_ics_ready_toast)
    val scheduledCount = reservations.count { PickupSlotHelper.sanitize(it.pickupSlotMs) != null }

    val editingReservation = editingSlotReservationId?.let { targetId ->
        reservations.firstOrNull { it.id == targetId }
    }
    if (editingReservation != null) {
        PickupSlotPickerDialog(
            initialSlotMs = editingReservation.pickupSlotMs,
            onConfirm = { chosenMs ->
                val targetId = editingReservation.id
                val shouldOpenExport = openCalendarAfterSlotPick
                reservationActions.onUpdatePickupSlot(targetId, chosenMs)
                editingSlotReservationId = null
                openCalendarAfterSlotPick = false
                if (shouldOpenExport) {
                    calendarExportReservationId = targetId
                }
            },
            onDismiss = {
                editingSlotReservationId = null
                openCalendarAfterSlotPick = false
            }
        )
    }

    val calendarReservation = calendarExportReservationId?.let { targetId ->
        reservations.firstOrNull { it.id == targetId }
    }
    if (calendarReservation != null) {
        CalendarExportDialog(
            reservation = calendarReservation,
            onExportGoogleCalendar = {
                val ok = CalendarExportHelper.openGoogleCalendar(context, calendarReservation, currentCurrency)
                if (!ok) {
                    Toast.makeText(context, errorCalendarUnavailable, Toast.LENGTH_SHORT).show()
                }
                calendarExportReservationId = null
            },
            onExportAppleIcs = {
                val ok = CalendarExportHelper.shareIcsFile(
                    context = context,
                    reservations = listOf(calendarReservation),
                    currency = currentCurrency,
                    chooserTitle = chooserTitle
                )
                Toast.makeText(
                    context,
                    if (ok) exportedToast else errorCalendarUnavailable,
                    Toast.LENGTH_SHORT
                ).show()
                calendarExportReservationId = null
            },
            onOpenDeviceCalendar = {
                val ok = CalendarExportHelper.openDeviceCalendarInsert(context, calendarReservation, currentCurrency)
                if (!ok) {
                    Toast.makeText(context, errorCalendarUnavailable, Toast.LENGTH_SHORT).show()
                }
                calendarExportReservationId = null
            },
            onDismiss = { calendarExportReservationId = null }
        )
    }

    if (reservations.isEmpty()) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
            ),
            shape = MaterialTheme.shapes.extraLarge,
            modifier = modifier
                .fillMaxWidth()
                .testTag("reservations_empty_state")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.reservations_empty_title),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = stringResource(R.string.reservations_empty_body),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (isAuthenticated || scheduledCount > 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isAuthenticated) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.testTag("reservations_sync_badge")
                    ) {
                        if (isSyncedToCloud) {
                            Icon(
                                imageVector = Icons.Default.CloudDone,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(
                            text = stringResource(
                                if (isSyncedToCloud) R.string.planner_sync_synced else R.string.planner_sync_local
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                if (scheduledCount > 0) {
                    Surface(
                        onClick = {
                            val scheduled = reservations.filter { PickupSlotHelper.sanitize(it.pickupSlotMs) != null }
                            val ok = CalendarExportHelper.shareIcsFile(
                                context = context,
                                reservations = scheduled,
                                currency = currentCurrency,
                                chooserTitle = chooserTitle
                            )
                            Toast.makeText(
                                context,
                                if (ok) exportedToast else errorCalendarUnavailable,
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reservations_export_all_calendar_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.EventAvailable,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = stringResource(R.string.calendar_export_all_cta, scheduledCount),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 460.dp)
                .testTag("reservations_history_list"),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(reservations, key = { it.id }) { reservation ->
                ReservationHistoryCard(
                    reservation = reservation,
                    onUpdateStatus = { next ->
                        reservationActions.onUpdateStatus(reservation.id, next)
                    },
                    onPickSlot = {
                        openCalendarAfterSlotPick = false
                        editingSlotReservationId = reservation.id
                    },
                    onClearSlot = {
                        reservationActions.onUpdatePickupSlot(reservation.id, null)
                    },
                    onAddToCalendar = {
                        if (PickupSlotHelper.sanitize(reservation.pickupSlotMs) != null) {
                            calendarExportReservationId = reservation.id
                        } else {
                            openCalendarAfterSlotPick = true
                            editingSlotReservationId = reservation.id
                        }
                    },
                    onShare = {
                        onShareReservation(reservation.buildShareableText(currentCurrency))
                    },
                    onDelete = {
                        reservationActions.onDelete(reservation.id)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReservationHistoryCard(
    reservation: BoutiqueReservation,
    onUpdateStatus: (ReservationStatus) -> Unit,
    onPickSlot: () -> Unit,
    onClearSlot: () -> Unit,
    onAddToCalendar: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    val (statusBg, statusFg) = when (reservation.status) {
        ReservationStatus.PENDING -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        ReservationStatus.CONFIRMED -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        ReservationStatus.READY -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        ReservationStatus.PICKED_UP -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f) to MaterialTheme.colorScheme.onSecondaryContainer
        ReservationStatus.CANCELLED -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("reservation_card_${reservation.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "#${reservation.id.takeLast(6).uppercase(Locale.US)} • ${reservation.formattedDate}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (reservation.boutiques.isNotEmpty()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Storefront,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = reservation.boutiques.joinToString(", "),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Surface(color = statusBg, shape = CircleShape) {
                    Text(
                        text = reservationStatusLabel(reservation.status),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = statusFg,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Status tracker chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ReservationStatus.entries.forEach { status ->
                    FilterChip(
                        selected = reservation.status == status,
                        onClick = { onUpdateStatus(status) },
                        label = {
                            Text(
                                text = reservationStatusLabel(status),
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reservation_status_${reservation.id}_${status.name.lowercase()}")
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

            reservation.items.forEach { item ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${item.quantity}x ${item.name}",
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f).padding(end = 8.dp)
                        )
                        Text(
                            text = AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currentCurrency),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                    if (item.lineAlterationTotalUsd > 0.0) {
                        Text(
                            text = stringResource(
                                R.string.bag_item_alteration_tag,
                                AtelierPlanningHelper.formatUsd(item.lineAlterationTotalUsd, currentCurrency)
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

            if (reservation.discountUsd > 0.0 && reservation.appliedPromoCode.isNotBlank()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = reservation.appliedPromoCode,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "-${AtelierPlanningHelper.formatUsd(reservation.discountUsd, currentCurrency)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            if (reservation.alterationCostUsd > 0.0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.bag_est_alterations_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(
                        text = "+${AtelierPlanningHelper.formatUsd(reservation.alterationCostUsd, currentCurrency)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.bag_estimated_total_label),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = AtelierPlanningHelper.formatUsd(reservation.netTotalUsd, currentCurrency),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            PickupSlotSelectorRow(
                pickupSlotMs = reservation.pickupSlotMs,
                label = stringResource(R.string.reservation_pickup_slot_label),
                placeholder = stringResource(R.string.reservation_pickup_slot_schedule_cta),
                onClickSelect = onPickSlot,
                onClear = onClearSlot,
                buttonTestTag = "reservation_pickup_slot_${reservation.id}",
                clearTestTag = "reservation_pickup_slot_clear_${reservation.id}"
            )

            if (reservation.pickupNotes.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.reservation_notes_prefix, reservation.pickupNotes),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onAddToCalendar,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reservation_calendar_export_${reservation.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.calendar_export_button_cta),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    OutlinedButton(
                        onClick = onShare,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reservation_share_${reservation.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.bag_share_cta),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("reservation_delete_${reservation.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete_reservation),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun reservationStatusLabel(status: ReservationStatus): String = when (status) {
    ReservationStatus.PENDING -> stringResource(R.string.reservation_status_pending)
    ReservationStatus.CONFIRMED -> stringResource(R.string.reservation_status_confirmed)
    ReservationStatus.READY -> stringResource(R.string.reservation_status_ready)
    ReservationStatus.PICKED_UP -> stringResource(R.string.reservation_status_picked_up)
    ReservationStatus.CANCELLED -> stringResource(R.string.reservation_status_cancelled)
}
