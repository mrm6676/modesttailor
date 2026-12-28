package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.atelierSwatchColor
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiquePromo
import com.example.util.BoutiqueReservation
import com.example.util.LocalAppCurrency
import com.example.util.PromoEvaluation
import com.example.util.PromoStatusKind
import com.example.util.ReservationActions
import com.example.util.ShoppingBagActions
import com.example.util.ShoppingBagItem
import com.example.util.ShoppingBagState

@Composable
fun ShoppingBagHeaderButton(
    itemCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = if (itemCount > 0) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (itemCount > 0) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        ),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("inventory_open_bag_button")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.LocalMall,
                contentDescription = stringResource(R.string.cd_open_shopping_bag),
                tint = if (itemCount > 0) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = if (itemCount > 0) {
                    "${stringResource(R.string.bag_button_short)} ($itemCount)"
                } else {
                    stringResource(R.string.bag_button_short)
                },
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                color = if (itemCount > 0) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                maxLines = 1
            )
        }
    }
}

@Composable
fun ShoppingBagFloatingPill(
    itemCount: Int,
    netTotalUsd: Double,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    AnimatedVisibility(
        visible = itemCount > 0,
        enter = fadeIn() + scaleIn(initialScale = 0.88f),
        exit = fadeOut() + scaleOut(targetScale = 0.88f),
        modifier = modifier
    ) {
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shadowElevation = 6.dp,
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("global_shopping_bag_button")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocalMall,
                    contentDescription = stringResource(R.string.cd_open_shopping_bag),
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "$itemCount • ${AtelierPlanningHelper.formatUsd(netTotalUsd, currentCurrency)}",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingBagSheet(
    bagState: ShoppingBagState,
    availablePromos: List<BoutiquePromo>,
    isAuthenticated: Boolean,
    isSyncedToCloud: Boolean,
    actions: ShoppingBagActions,
    onShareSummary: (String) -> Unit,
    onBrowseBoutique: () -> Unit,
    onDismiss: () -> Unit,
    reservations: List<BoutiqueReservation> = emptyList(),
    reservationActions: ReservationActions = ReservationActions(),
    reservationsSynced: Boolean = false
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier.testTag("shopping_bag_sheet")
    ) {
        ShoppingBagSheetContent(
            bagState = bagState,
            availablePromos = availablePromos,
            isAuthenticated = isAuthenticated,
            isSyncedToCloud = isSyncedToCloud,
            actions = actions,
            onShareSummary = onShareSummary,
            onBrowseBoutique = onBrowseBoutique,
            onClose = onDismiss,
            reservations = reservations,
            reservationActions = reservationActions,
            reservationsSynced = reservationsSynced
        )
    }
}

@Composable
internal fun ShoppingBagSheetContent(
    bagState: ShoppingBagState,
    availablePromos: List<BoutiquePromo>,
    isAuthenticated: Boolean,
    isSyncedToCloud: Boolean,
    actions: ShoppingBagActions,
    onShareSummary: (String) -> Unit,
    onBrowseBoutique: () -> Unit,
    onClose: () -> Unit,
    reservations: List<BoutiqueReservation> = emptyList(),
    reservationActions: ReservationActions = ReservationActions(),
    reservationsSynced: Boolean = false
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    val promoEvaluation = remember(bagState.appliedPromoCode, availablePromos, bagState.items) {
        bagState.evaluatePromo(availablePromos)
    }
    var showReceipt by rememberSaveable { mutableStateOf(false) }
    var activeTab by rememberSaveable { mutableStateOf("bag") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocalMall,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.bag_title),
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (bagState.totalQuantity > 0) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = CircleShape
                            ) {
                                Text(
                                    text = "${bagState.totalQuantity}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (isAuthenticated) {
                            Surface(
                                color = if (isSyncedToCloud) {
                                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant
                                },
                                shape = CircleShape,
                                modifier = Modifier.testTag("bag_sync_badge")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    if (isSyncedToCloud) {
                                        Icon(
                                            imageVector = Icons.Default.CloudDone,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(11.dp)
                                        )
                                    }
                                    Text(
                                        text = stringResource(
                                            if (isSyncedToCloud) R.string.planner_sync_synced else R.string.planner_sync_local
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = stringResource(R.string.bag_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (activeTab == "bag" && !bagState.isEmpty && !showReceipt) {
                TextButton(
                    onClick = actions.onClearBag,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("bag_clear_button")
                ) {
                    Text(
                        text = stringResource(R.string.inventory_color_clear),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            IconButton(
                onClick = onClose,
                modifier = Modifier.testTag("bag_close_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = stringResource(R.string.cd_close_dialog)
                )
            }
        }

        // Bag | Reservations segmented tab switcher
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("bag_tab_switcher"),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = { activeTab = "bag" },
                shape = CircleShape,
                color = if (activeTab == "bag") MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                border = if (activeTab == "bag") BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("bag_tab_bag")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
                ) {
                    Text(
                        text = if (bagState.totalQuantity > 0) {
                            "${stringResource(R.string.bag_tab_bag)} (${bagState.totalQuantity})"
                        } else {
                            stringResource(R.string.bag_tab_bag)
                        },
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = if (activeTab == "bag") MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
            Surface(
                onClick = {
                    activeTab = "reservations"
                    showReceipt = false
                },
                shape = CircleShape,
                color = if (activeTab == "reservations") MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                border = if (activeTab == "reservations") BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("bag_tab_reservations")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
                ) {
                    Text(
                        text = if (reservations.isNotEmpty()) {
                            "${stringResource(R.string.bag_tab_reservations)} (${reservations.size})"
                        } else {
                            stringResource(R.string.bag_tab_reservations)
                        },
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = if (activeTab == "reservations") MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }

        if (activeTab == "reservations") {
            ReservationsHistoryList(
                reservations = reservations,
                isAuthenticated = isAuthenticated,
                isSyncedToCloud = reservationsSynced,
                reservationActions = reservationActions,
                onShareReservation = onShareSummary
            )
            return@Column
        }

        if (bagState.isEmpty) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                ),
                shape = MaterialTheme.shapes.extraLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bag_empty_state")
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
                                imageVector = Icons.Default.LocalMall,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                    Text(
                        text = stringResource(R.string.bag_empty_title),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = stringResource(R.string.bag_empty_body),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = {
                            onClose()
                            onBrowseBoutique()
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("bag_browse_boutique_button")
                    ) {
                        Text(stringResource(R.string.bag_browse_boutique_cta))
                    }
                }
            }
            return@Column
        }

        if (showReceipt) {
            BagReservationReceiptCard(
                bagState = bagState,
                promoEvaluation = promoEvaluation,
                onShare = {
                    onShareSummary(bagState.buildShareableSummary(availablePromos, currentCurrency))
                },
                onSaveReservation = { pickupNotes, pickupSlotMs ->
                    reservationActions.onSaveFromBag(pickupNotes, pickupSlotMs)
                    showReceipt = false
                    activeTab = "reservations"
                },
                onBackToBag = { showReceipt = false },
                onClearAndClose = {
                    actions.onClearBag()
                    showReceipt = false
                    onClose()
                }
            )
            return@Column
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .heightIn(max = 360.dp)
                .testTag("bag_items_list"),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(bagState.items, key = { it.id }) { item ->
                BagLineItemCard(
                    item = item,
                    onIncrement = { actions.onIncrement(item.id) },
                    onDecrement = { actions.onDecrement(item.id) },
                    onRemove = { actions.onRemoveItem(item.id) }
                )
            }

            item(key = "bag_promo_card") {
                BagPromoCodeCard(
                    appliedPromoCode = bagState.appliedPromoCode,
                    availablePromos = availablePromos,
                    promoEvaluation = promoEvaluation,
                    onApplyPromoCode = actions.onApplyPromoCode,
                    onClearPromoCode = actions.onClearPromoCode
                )
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))

        // Summary Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("bag_summary_section"),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (bagState.boutiqueSubtotals.size > 1) {
                bagState.boutiqueSubtotals.forEach { (boutique, subtotal) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = boutique,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = AtelierPlanningHelper.formatUsd(subtotal, currentCurrency),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.bag_subtotal_label),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = AtelierPlanningHelper.formatUsd(bagState.subtotalUsd, currentCurrency),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDecoration = if (promoEvaluation.hasDiscount) TextDecoration.LineThrough else null
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (promoEvaluation.hasDiscount && promoEvaluation.promo != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bag_discount_row"),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(
                            R.string.planner_promo_savings_label,
                            promoEvaluation.normalizedCode,
                            promoEvaluation.promo.discountLabel
                        ),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Text(
                        text = "-${AtelierPlanningHelper.formatUsd(promoEvaluation.discountUsd, currentCurrency)}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            if (bagState.alterationSubtotalUsd > 0.0) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bag_alterations_row"),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.bag_est_alterations_label),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.tertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Text(
                        text = "+${AtelierPlanningHelper.formatUsd(bagState.alterationSubtotalUsd, currentCurrency)}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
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
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = AtelierPlanningHelper.formatUsd(promoEvaluation.netTotalUsd + bagState.alterationSubtotalUsd, currentCurrency),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.testTag("bag_total_amount")
                )
            }
        }

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    actions.onMoveToPlanner()
                    onClose()
                },
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("bag_move_to_planner_button")
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.bag_move_to_planner_cta),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Button(
                onClick = { showReceipt = true },
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("bag_reserve_button")
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.bag_reserve_summary_cta),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun BagLineItemCard(
    item: ShoppingBagItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    val swatchColor = atelierSwatchColor(
        colorName = item.color,
        fallback = MaterialTheme.colorScheme.primary
    )

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bag_item_card_${item.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Storefront,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = item.boutiqueName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (item.sizeLabel.isNotBlank()) {
                            Text(
                                text = "• ${item.sizeLabel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (item.color.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(swatchColor)
                                    .border(0.75.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), CircleShape)
                            )
                        }
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currentCurrency),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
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

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    shape = CircleShape
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onDecrement,
                            modifier = Modifier.testTag("bag_qty_dec_${item.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = stringResource(R.string.cd_bag_qty_dec),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = "${item.quantity}",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .testTag("bag_qty_value_${item.id}")
                        )
                        IconButton(
                            onClick = onIncrement,
                            modifier = Modifier.testTag("bag_qty_inc_${item.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = stringResource(R.string.cd_bag_qty_inc),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.testTag("bag_remove_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_bag_remove_item),
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BagPromoCodeCard(
    appliedPromoCode: String,
    availablePromos: List<BoutiquePromo>,
    promoEvaluation: PromoEvaluation,
    onApplyPromoCode: (String) -> Unit,
    onClearPromoCode: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    var codeDraft by rememberSaveable(appliedPromoCode) { mutableStateOf(appliedPromoCode) }
    val activePromos = remember(availablePromos) { availablePromos.filter { it.active } }

    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bag_promo_card")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocalOffer,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = stringResource(R.string.planner_promo_title),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = codeDraft,
                    onValueChange = { codeDraft = it.uppercase().take(24) },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.planner_promo_placeholder),
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bag_promo_input")
                )
                Button(
                    onClick = { onApplyPromoCode(codeDraft) },
                    enabled = codeDraft.isNotBlank(),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("bag_promo_apply_button")
                ) {
                    Text(stringResource(R.string.planner_promo_apply_cta))
                }
            }

            if (activePromos.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    activePromos.forEach { promo ->
                        AssistChip(
                            onClick = {
                                codeDraft = promo.code
                                onApplyPromoCode(promo.code)
                            },
                            label = {
                                Text(
                                    text = "${promo.code} • ${promo.discountLabel}",
                                    fontFamily = FontFamily.Monospace,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                )
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("bag_promo_chip_${promo.code}")
                        )
                    }
                }
            }

            if (appliedPromoCode.isNotBlank()) {
                val (bg, fg, message) = when (promoEvaluation.statusKind) {
                    PromoStatusKind.APPLIED -> Triple(
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        MaterialTheme.colorScheme.onSecondaryContainer,
                        stringResource(
                            R.string.planner_promo_applied_msg,
                            promoEvaluation.normalizedCode,
                            AtelierPlanningHelper.formatUsd(promoEvaluation.discountUsd, currentCurrency)
                        )
                    )
                    PromoStatusKind.MIN_SPEND_NOT_MET -> Triple(
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        MaterialTheme.colorScheme.onTertiaryContainer,
                        stringResource(
                            R.string.planner_promo_min_spend_hint,
                            AtelierPlanningHelper.formatUsd(promoEvaluation.minSpendShortfallUsd, currentCurrency),
                            promoEvaluation.promo?.boutiqueName.orEmpty(),
                            promoEvaluation.promo?.discountLabel.orEmpty()
                        )
                    )
                    PromoStatusKind.BOUTIQUE_NO_MATCH -> Triple(
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        MaterialTheme.colorScheme.onTertiaryContainer,
                        stringResource(
                            R.string.planner_promo_boutique_hint,
                            promoEvaluation.promo?.boutiqueName.orEmpty(),
                            promoEvaluation.promo?.discountLabel.orEmpty()
                        )
                    )
                    else -> Triple(
                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.75f),
                        MaterialTheme.colorScheme.onErrorContainer,
                        stringResource(R.string.planner_promo_invalid_hint, promoEvaluation.normalizedCode)
                    )
                }

                Surface(color = bg, shape = MaterialTheme.shapes.medium, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = message,
                            style = MaterialTheme.typography.labelSmall,
                            color = fg,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                codeDraft = ""
                                onClearPromoCode()
                            },
                            modifier = Modifier.testTag("bag_promo_remove_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.planner_promo_remove_cd),
                                tint = fg,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BagReservationReceiptCard(
    bagState: ShoppingBagState,
    promoEvaluation: PromoEvaluation,
    onShare: () -> Unit,
    onSaveReservation: (String, Long?) -> Unit,
    onBackToBag: () -> Unit,
    onClearAndClose: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    var pickupNotes by rememberSaveable { mutableStateOf("") }
    var pickupSlotMs by rememberSaveable { mutableStateOf<Long?>(null) }
    var showSlotPicker by rememberSaveable { mutableStateOf(false) }

    if (showSlotPicker) {
        PickupSlotPickerDialog(
            initialSlotMs = pickupSlotMs,
            onConfirm = { chosenMs ->
                pickupSlotMs = chosenMs
                showSlotPicker = false
            },
            onDismiss = { showSlotPicker = false }
        )
    }
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bag_receipt_card")
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = stringResource(R.string.bag_receipt_title),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = stringResource(R.string.bag_receipt_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            bagState.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${item.quantity}x ${item.name}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f).padding(end = 8.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currentCurrency),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                }
            }
            if (promoEvaluation.hasDiscount && promoEvaluation.promo != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${promoEvaluation.normalizedCode} (${promoEvaluation.promo.discountLabel})",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Text(
                        text = "-${AtelierPlanningHelper.formatUsd(promoEvaluation.discountUsd, currentCurrency)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            if (bagState.alterationSubtotalUsd > 0.0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.bag_est_alterations_label),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.tertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Text(
                        text = "+${AtelierPlanningHelper.formatUsd(bagState.alterationSubtotalUsd, currentCurrency)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.bag_estimated_total_label),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = AtelierPlanningHelper.formatUsd(promoEvaluation.netTotalUsd + bagState.alterationSubtotalUsd, currentCurrency),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            PickupSlotSelectorRow(
                pickupSlotMs = pickupSlotMs,
                label = stringResource(R.string.reservation_pickup_slot_label),
                placeholder = stringResource(R.string.reservation_pickup_slot_hint),
                onClickSelect = { showSlotPicker = true },
                onClear = { pickupSlotMs = null },
                buttonTestTag = "bag_pickup_slot_button",
                clearTestTag = "bag_pickup_slot_clear_button"
            )
            OutlinedTextField(
                value = pickupNotes,
                onValueChange = { pickupNotes = it.take(300) },
                label = { Text(stringResource(R.string.reservation_pickup_notes_label)) },
                placeholder = { Text(stringResource(R.string.reservation_pickup_notes_hint)) },
                maxLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bag_pickup_notes_input")
            )
            Button(
                onClick = { onSaveReservation(pickupNotes, pickupSlotMs) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("bag_save_reservation_button")
            ) {
                Text(stringResource(R.string.reservation_save_cta))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onShare,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("bag_share_summary_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.bag_share_cta))
                }
                OutlinedButton(
                    onClick = onClearAndClose,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("bag_done_clear_button")
                ) {
                    Text(stringResource(R.string.bag_done_clear_cta))
                }
            }
            TextButton(
                onClick = onBackToBag,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .minimumInteractiveComponentSize()
            ) {
                Text(stringResource(R.string.bag_back_to_bag_cta))
            }
        }
    }
}
