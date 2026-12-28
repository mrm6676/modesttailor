package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.SavedOutfit
import com.example.ui.components.CurrencyChipButton
import com.example.ui.components.CurrencyPickerDialog
import com.example.ui.components.ScrollControlsDock
import com.example.util.AtelierPlannerState
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiquePromo
import com.example.util.LocalAppCurrency
import com.example.util.PackingListEntry
import com.example.util.PlannerActions
import com.example.util.PromoEvaluation
import com.example.util.PromoStatusKind
import com.example.util.ShoppingChecklistItem

@Composable
fun PlannerScreen(
    plannerState: AtelierPlannerState,
    savedOutfits: List<SavedOutfit>,
    plannerActions: PlannerActions,
    availablePromos: List<BoutiquePromo> = emptyList(),
    isAuthenticated: Boolean = false,
    isSyncedToCloud: Boolean = false,
    onNavigateToCloset: () -> Unit = {}
) {
    var activeSection by rememberSaveable { mutableStateOf(0) } // 0 = Shopping, 1 = Travel Capsule
    var showBudgetDialog by rememberSaveable { mutableStateOf(false) }
    var showAddShoppingDialog by rememberSaveable { mutableStateOf(false) }
    var showCurrencyPicker by rememberSaveable { mutableStateOf(false) }
    var customPackingDraft by rememberSaveable { mutableStateOf("") }
    val appCurrencyController = LocalAppCurrency.current

    val listState = rememberLazyListState()
    val packingList = remember(plannerState.capsule, savedOutfits) {
        AtelierPlanningHelper.buildPackingList(plannerState.capsule, savedOutfits)
    }
    val promoEvaluation = remember(plannerState.appliedPromoCode, availablePromos, plannerState.shoppingList) {
        plannerState.evaluatePromo(availablePromos)
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .testTag("planner_lazy_list"),
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 124.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f).padding(end = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.planner_title),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = stringResource(R.string.planner_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    CurrencyChipButton(
                        currentCurrency = appCurrencyController.currentCurrency,
                        onClick = { showCurrencyPicker = true }
                    )
                }
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeSection == 0,
                        onClick = { activeSection = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        icon = {
                            Icon(
                                imageVector = Icons.Default.ShoppingBag,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("planner_tab_shopping")
                    ) {
                        Text(
                            text = stringResource(R.string.planner_tab_shopping),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    SegmentedButton(
                        selected = activeSection == 1,
                        onClick = { activeSection = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Luggage,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("planner_tab_capsule")
                    ) {
                        Text(
                            text = stringResource(R.string.planner_tab_capsule),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (activeSection == 0) {
                item {
                    BudgetOverviewCard(
                        plannerState = plannerState,
                        promoEvaluation = promoEvaluation,
                        isAuthenticated = isAuthenticated,
                        isSyncedToCloud = isSyncedToCloud,
                        onEditBudget = { showBudgetDialog = true }
                    )
                }

                item {
                    PromoCodePlannerCard(
                        appliedPromoCode = plannerState.appliedPromoCode,
                        availablePromos = availablePromos,
                        promoEvaluation = promoEvaluation,
                        onApplyPromoCode = plannerActions.onApplyPromoCode,
                        onClearPromoCode = plannerActions.onClearPromoCode
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { showAddShoppingDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("planner_add_shopping_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.planner_add_item_cta))
                        }
                        if (plannerState.purchasedCount > 0) {
                            OutlinedButton(
                                onClick = plannerActions.onClearPurchasedShopping,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("planner_clear_purchased_button")
                            ) {
                                Text(stringResource(R.string.planner_clear_purchased))
                            }
                        }
                    }
                }

                if (plannerState.shoppingList.isEmpty()) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ),
                            shape = MaterialTheme.shapes.large,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("planner_shopping_empty_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ShoppingBag,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp)
                                )
                                Text(
                                    text = stringResource(R.string.planner_shopping_empty_title),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = stringResource(R.string.planner_shopping_empty_body),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(plannerState.shoppingList, key = { it.id }) { item ->
                        ShoppingItemRowCard(
                            item = item,
                            onTogglePurchased = { plannerActions.onToggleShoppingPurchased(item.id) },
                            onDelete = { plannerActions.onDeleteShoppingItem(item.id) }
                        )
                    }
                }
            } else {
                item {
                    TripCapsuleConfigCard(
                        plannerState = plannerState,
                        onUpdateMeta = plannerActions.onUpdateCapsuleMeta
                    )
                }

                item {
                    CapsuleSavedOutfitsSelectorCard(
                        savedOutfits = savedOutfits,
                        includedIds = plannerState.capsule.includedOutfitIds,
                        onToggleOutfit = plannerActions.onToggleOutfitInCapsule,
                        onNavigateToCloset = onNavigateToCloset
                    )
                }

                item {
                    PackingHeaderAndAddCard(
                        packingList = packingList,
                        customDraft = customPackingDraft,
                        onDraftChange = { customPackingDraft = it },
                        onAddCustom = {
                            if (customPackingDraft.isNotBlank()) {
                                plannerActions.onAddCustomPackingItem(customPackingDraft)
                                customPackingDraft = ""
                            }
                        }
                    )
                }

                if (packingList.isNotEmpty()) {
                    items(packingList, key = { it.key }) { entry ->
                        PackingEntryRowCard(
                            entry = entry,
                            onTogglePacked = { plannerActions.onTogglePackingItemPacked(entry.key) },
                            onDeleteCustom = if (entry.isCustom) {
                                { plannerActions.onRemoveCustomPackingItem(entry.label) }
                            } else {
                                null
                            }
                        )
                    }
                }
            }
        }

        ScrollControlsDock(
            listState = listState,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }

    if (showBudgetDialog) {
        EditBudgetCapDialog(
            currentBudgetUsd = plannerState.budgetCapUsd,
            onSave = { updated ->
                plannerActions.onSetBudgetCap(updated)
                showBudgetDialog = false
            },
            onDismiss = { showBudgetDialog = false }
        )
    }

    if (showAddShoppingDialog) {
        AddShoppingItemDialog(
            onAdd = { name, boutique, price, sizeNote ->
                plannerActions.onAddCustomShoppingItem(name, boutique, price, sizeNote)
                showAddShoppingDialog = false
            },
            onDismiss = { showAddShoppingDialog = false }
        )
    }
    if (showCurrencyPicker) {
        CurrencyPickerDialog(
            currentCurrency = appCurrencyController.currentCurrency,
            onSelectCurrency = appCurrencyController.onSelectCurrency,
            onDismiss = { showCurrencyPicker = false }
        )
    }
}

@Composable
private fun BudgetOverviewCard(
    plannerState: AtelierPlannerState,
    promoEvaluation: PromoEvaluation,
    isAuthenticated: Boolean,
    isSyncedToCloud: Boolean,
    onEditBudget: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    val netPlanned = promoEvaluation.netTotalUsd + plannerState.alterationTotalUsd
    val netRemaining = plannerState.budgetCapUsd - netPlanned
    val netUtilization = if (plannerState.budgetCapUsd > 0.0) {
        (netPlanned / plannerState.budgetCapUsd).toFloat().coerceIn(0f, 1.5f)
    } else {
        0f
    }
    val isOverBudget = netRemaining < 0.0
    val barColor = if (isOverBudget) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("planner_budget_overview_card")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.planner_budget_cap_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                        if (isAuthenticated || isSyncedToCloud) {
                            Surface(
                                color = if (isSyncedToCloud) {
                                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant
                                },
                                shape = CircleShape,
                                modifier = Modifier.testTag("planner_sync_badge")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isSyncedToCloud) Icons.Default.CloudDone else Icons.Default.CloudOff,
                                        contentDescription = null,
                                        tint = if (isSyncedToCloud) {
                                            MaterialTheme.colorScheme.onSecondaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Text(
                                        text = stringResource(
                                            if (isSyncedToCloud) R.string.planner_sync_synced else R.string.planner_sync_local
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isSyncedToCloud) {
                                            MaterialTheme.colorScheme.onSecondaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = stringResource(
                            R.string.planner_budget_cap_label,
                            AtelierPlanningHelper.formatUsd(plannerState.budgetCapUsd, currentCurrency)
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OutlinedButton(
                    onClick = onEditBudget,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("planner_edit_budget_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.planner_budget_edit_cta))
                }
            }

            LinearProgressIndicator(
                progress = { netUtilization.coerceIn(0f, 1f) },
                color = barColor,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(CircleShape)
            )

            if ((promoEvaluation.hasDiscount && promoEvaluation.promo != null) || plannerState.alterationTotalUsd > 0.0) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("planner_discount_breakdown")
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        if (promoEvaluation.hasDiscount && promoEvaluation.promo != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(R.string.planner_promo_subtotal),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = AtelierPlanningHelper.formatUsd(promoEvaluation.rawSubtotalUsd, currentCurrency),
                                    style = MaterialTheme.typography.labelSmall.copy(textDecoration = TextDecoration.LineThrough),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(
                                        R.string.planner_promo_savings_label,
                                        promoEvaluation.normalizedCode,
                                        promoEvaluation.promo.discountLabel
                                    ),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.secondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                                )
                                Text(
                                    text = "-${AtelierPlanningHelper.formatUsd(promoEvaluation.discountUsd, currentCurrency)}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.testTag("planner_promo_savings_amount")
                                )
                            }
                        }
                        if (plannerState.alterationTotalUsd > 0.0) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("planner_alterations_row"),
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
                                    text = "+${AtelierPlanningHelper.formatUsd(plannerState.alterationTotalUsd, currentCurrency)}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.testTag("planner_alterations_amount")
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BudgetMetricTile(
                    label = stringResource(
                        if (promoEvaluation.hasDiscount) R.string.planner_budget_net_planned else R.string.planner_budget_planned
                    ),
                    value = AtelierPlanningHelper.formatUsd(netPlanned, currentCurrency),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.weight(1f)
                )
                BudgetMetricTile(
                    label = stringResource(R.string.planner_budget_purchased),
                    value = AtelierPlanningHelper.formatUsd(plannerState.purchasedTotalUsd, currentCurrency),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.weight(1f)
                )
                BudgetMetricTile(
                    label = if (isOverBudget) {
                        stringResource(R.string.planner_budget_over)
                    } else {
                        stringResource(R.string.planner_budget_remaining)
                    },
                    value = AtelierPlanningHelper.formatUsd(netRemaining, currentCurrency),
                    containerColor = if (isOverBudget) {
                        MaterialTheme.colorScheme.errorContainer
                    } else {
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f)
                    },
                    contentColor = if (isOverBudget) {
                        MaterialTheme.colorScheme.onErrorContainer
                    } else {
                        MaterialTheme.colorScheme.onTertiaryContainer
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun PromoCodePlannerCard(
    appliedPromoCode: String,
    availablePromos: List<BoutiquePromo>,
    promoEvaluation: PromoEvaluation,
    onApplyPromoCode: (String) -> Unit,
    onClearPromoCode: () -> Unit
) {
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    var codeDraft by rememberSaveable(appliedPromoCode) { mutableStateOf(appliedPromoCode) }
    val activePromos = remember(availablePromos) { availablePromos.filter { it.active } }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("planner_promo_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocalOffer,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.planner_promo_title),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = codeDraft,
                    onValueChange = { codeDraft = it.uppercase().replace(" ", "").take(24) },
                    placeholder = { Text(stringResource(R.string.planner_promo_placeholder)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("planner_promo_input")
                )
                FilledTonalButton(
                    onClick = { onApplyPromoCode(codeDraft) },
                    enabled = codeDraft.isNotBlank(),
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("planner_promo_apply_button")
                ) {
                    Text(stringResource(R.string.planner_promo_apply_cta))
                }
            }

            if (activePromos.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(activePromos, key = { it.id }) { promo ->
                        val selected = appliedPromoCode.equals(promo.code, ignoreCase = true)
                        FilterChip(
                            selected = selected,
                            onClick = {
                                if (selected) {
                                    onClearPromoCode()
                                } else {
                                    codeDraft = promo.code
                                    onApplyPromoCode(promo.code)
                                }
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
                                .testTag("planner_promo_chip_${promo.code}")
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
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        MaterialTheme.colorScheme.onTertiaryContainer,
                        stringResource(
                            R.string.planner_promo_min_spend_hint,
                            AtelierPlanningHelper.formatUsd(promoEvaluation.minSpendShortfallUsd, currentCurrency),
                            promoEvaluation.promo?.boutiqueName ?: "",
                            promoEvaluation.normalizedCode
                        )
                    )
                    PromoStatusKind.BOUTIQUE_NO_MATCH -> Triple(
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        MaterialTheme.colorScheme.onTertiaryContainer,
                        stringResource(
                            R.string.planner_promo_boutique_hint,
                            promoEvaluation.promo?.boutiqueName ?: "",
                            promoEvaluation.normalizedCode
                        )
                    )
                    PromoStatusKind.EMPTY_LIST -> Triple(
                        MaterialTheme.colorScheme.surfaceVariant,
                        MaterialTheme.colorScheme.onSurfaceVariant,
                        stringResource(R.string.planner_promo_empty_list_hint, promoEvaluation.normalizedCode)
                    )
                    PromoStatusKind.INACTIVE -> Triple(
                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f),
                        MaterialTheme.colorScheme.onErrorContainer,
                        stringResource(R.string.planner_promo_inactive_hint, promoEvaluation.normalizedCode)
                    )
                    PromoStatusKind.NO_NUMERIC_VALUE -> Triple(
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        MaterialTheme.colorScheme.onTertiaryContainer,
                        stringResource(R.string.planner_promo_no_value_hint, promoEvaluation.normalizedCode)
                    )
                    else -> Triple(
                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f),
                        MaterialTheme.colorScheme.onErrorContainer,
                        stringResource(R.string.planner_promo_invalid_hint, promoEvaluation.normalizedCode)
                    )
                }

                Surface(
                    color = bg,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("planner_promo_status_banner")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = message,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = fg,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                codeDraft = ""
                                onClearPromoCode()
                            },
                            modifier = Modifier.testTag("planner_promo_remove_button")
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
private fun BudgetMetricTile(
    label: String,
    value: String,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = containerColor,
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor.copy(alpha = 0.85f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ShoppingItemRowCard(
    item: ShoppingChecklistItem,
    onTogglePurchased: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (item.purchased) {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("shopping_item_card_${item.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.purchased,
                onCheckedChange = { onTogglePurchased() },
                modifier = Modifier.testTag("shopping_checkbox_${item.id}")
            )
            Column(
                modifier = Modifier.weight(1f).padding(end = 6.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        textDecoration = if (item.purchased) TextDecoration.LineThrough else TextDecoration.None
                    ),
                    color = if (item.purchased) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Storefront,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(13.dp)
                    )
                    val meta = buildString {
                        append(item.boutiqueName)
                        if (item.sizeNote.isNotBlank()) append(" • ${item.sizeNote}")
                        if (item.sourceOutfitTitle.isNotBlank() && item.sourceOutfitTitle != "Custom") {
                            append(" • ${item.sourceOutfitTitle}")
                        }
                    }
                    Text(
                        text = meta,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            val currentCurrency = LocalAppCurrency.current.currentCurrency
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = if (item.priceUsd <= 0.0) {
                        stringResource(R.string.planner_owned_label)
                    } else {
                        AtelierPlanningHelper.formatUsd(item.priceUsd, currentCurrency)
                    },
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = if (item.priceUsd <= 0.0) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                )
                if (item.alterationCostUsd > 0.0) {
                    Text(
                        text = stringResource(
                            R.string.bag_item_alteration_tag,
                            AtelierPlanningHelper.formatUsd(item.alterationCostUsd, currentCurrency)
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("shopping_delete_${item.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = stringResource(R.string.cd_delete_item),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun TripCapsuleConfigCard(
    plannerState: AtelierPlannerState,
    onUpdateMeta: (tripName: String, daysCount: Int, climate: String) -> Unit
) {
    val capsule = plannerState.capsule
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("planner_capsule_config_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.planner_capsule_title),
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = capsule.tripName,
                onValueChange = { onUpdateMeta(it, capsule.daysCount, capsule.climate) },
                label = { Text(stringResource(R.string.planner_trip_name_label)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("capsule_trip_name_input")
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.planner_trip_duration_label),
                    style = MaterialTheme.typography.labelLarge
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = { onUpdateMeta(capsule.tripName, (capsule.daysCount - 1).coerceAtLeast(1), capsule.climate) },
                        modifier = Modifier.testTag("capsule_days_decrement")
                    ) {
                        Icon(imageVector = Icons.Default.Remove, contentDescription = "Decrease trip days")
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = CircleShape
                    ) {
                        Text(
                            text = stringResource(
                                if (capsule.daysCount == 1) R.string.planner_days_one else R.string.planner_days_many,
                                capsule.daysCount
                            ),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                    IconButton(
                        onClick = { onUpdateMeta(capsule.tripName, (capsule.daysCount + 1).coerceAtMost(30), capsule.climate) },
                        modifier = Modifier.testTag("capsule_days_increment")
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = stringResource(R.string.cd_trip_days_inc))
                    }
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AtelierPlanningHelper.TRIP_CLIMATE_OPTIONS) { climate ->
                    FilterChip(
                        selected = capsule.climate == climate,
                        onClick = { onUpdateMeta(capsule.tripName, capsule.daysCount, climate) },
                        label = { Text(climate) },
                        modifier = Modifier.minimumInteractiveComponentSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun CapsuleSavedOutfitsSelectorCard(
    savedOutfits: List<SavedOutfit>,
    includedIds: Set<String>,
    onToggleOutfit: (String, String) -> Unit,
    onNavigateToCloset: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.planner_capsule_outfits_label),
                    style = MaterialTheme.typography.titleSmall
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = CircleShape
                ) {
                    Text(
                        text = stringResource(
                            R.string.planner_selected_count,
                            includedIds.count { id -> savedOutfits.any { it.id == id } }
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            if (savedOutfits.isEmpty()) {
                Text(
                    text = stringResource(R.string.planner_capsule_empty_outfits),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FilledTonalButton(
                    onClick = onNavigateToCloset,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(stringResource(R.string.planner_open_closet_cta))
                }
            } else {
                savedOutfits.forEach { outfit ->
                    val checked = outfit.id in includedIds
                    Surface(
                        onClick = { onToggleOutfit(outfit.id, outfit.title) },
                        color = if (checked) {
                            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                        },
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("capsule_outfit_toggle_${outfit.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Checkbox(checked = checked, onCheckedChange = { onToggleOutfit(outfit.id, outfit.title) })
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = outfit.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${outfit.occasion} • ${outfit.matchedPieces.size} pieces",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (checked) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PackingHeaderAndAddCard(
    packingList: List<PackingListEntry>,
    customDraft: String,
    onDraftChange: (String) -> Unit,
    onAddCustom: () -> Unit
) {
    val packedCount = packingList.count { it.packed }
    val progress = if (packingList.isNotEmpty()) packedCount.toFloat() / packingList.size.toFloat() else 0f

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.planner_packing_title),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(R.string.planner_packed_count, packedCount, packingList.size),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            if (packingList.isNotEmpty()) {
                LinearProgressIndicator(
                    progress = { progress },
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape)
                )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = customDraft,
                    onValueChange = onDraftChange,
                    placeholder = { Text(stringResource(R.string.planner_packing_hint)) },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("capsule_custom_item_input")
                )
                FilledTonalButton(
                    onClick = onAddCustom,
                    enabled = customDraft.isNotBlank(),
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("capsule_add_custom_item_button")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(stringResource(R.string.action_add))
                }
            }
        }
    }
}

@Composable
private fun PackingEntryRowCard(
    entry: PackingListEntry,
    onTogglePacked: () -> Unit,
    onDeleteCustom: (() -> Unit)?
) {
    Surface(
        onClick = onTogglePacked,
        color = if (entry.packed) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("packing_entry_${entry.key}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = entry.packed, onCheckedChange = { onTogglePacked() })
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.label,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDecoration = if (entry.packed) TextDecoration.LineThrough else TextDecoration.None
                    ),
                    color = if (entry.packed) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
                val reuseNote = if (entry.sourceOutfits.isNotEmpty()) {
                    "${entry.category} • ${entry.sourceOutfits.joinToString(", ")}"
                } else {
                    entry.category
                }
                Text(
                    text = reuseNote,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                shape = CircleShape
            ) {
                Text(
                    text = entry.qtyHint,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            if (onDeleteCustom != null) {
                IconButton(onClick = onDeleteCustom) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete_item),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EditBudgetCapDialog(
    currentBudgetUsd: Double,
    onSave: (Double) -> Unit,
    onDismiss: () -> Unit
) {
    var input by rememberSaveable { mutableStateOf(currentBudgetUsd.toInt().toString()) }
    val parsed = input.toDoubleOrNull()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.planner_dialog_budget_title)) },
        text = {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it.filter { ch -> ch.isDigit() || ch == '.' } },
                label = { Text(stringResource(R.string.planner_dialog_budget_label)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("budget_cap_input")
            )
        },
        confirmButton = {
            Button(
                onClick = { if (parsed != null && parsed >= 10.0) onSave(parsed) },
                enabled = parsed != null && parsed >= 10.0,
                modifier = Modifier.testTag("budget_cap_save_button")
            ) {
                Text(stringResource(R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

@Composable
private fun AddShoppingItemDialog(
    onAdd: (name: String, boutique: String, priceUsd: Double, sizeNote: String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf("") }
    var boutique by rememberSaveable { mutableStateOf("") }
    var priceInput by rememberSaveable { mutableStateOf("") }
    var sizeNote by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.planner_dialog_add_item_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.form_garment_name)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("shopping_add_name_input")
                )
                OutlinedTextField(
                    value = boutique,
                    onValueChange = { boutique = it },
                    label = { Text(stringResource(R.string.form_boutique_name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = priceInput,
                        onValueChange = { priceInput = it.filter { ch -> ch.isDigit() || ch == '.' } },
                        label = { Text(stringResource(R.string.planner_dialog_price_label)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("shopping_add_price_input")
                    )
                    OutlinedTextField(
                        value = sizeNote,
                        onValueChange = { sizeNote = it },
                        label = { Text(stringResource(R.string.planner_dialog_size_label)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val price = priceInput.toDoubleOrNull() ?: 0.0
                    onAdd(name, boutique, price, sizeNote)
                },
                enabled = name.isNotBlank(),
                modifier = Modifier.testTag("shopping_add_confirm_button")
            ) {
                Text(stringResource(R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}
