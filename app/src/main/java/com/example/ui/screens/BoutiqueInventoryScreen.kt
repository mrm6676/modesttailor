package com.example.ui.screens

import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import coil.compose.AsyncImage
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AiGarmentScanResult
import com.example.data.model.FashionCatalogConstants
import com.example.data.model.InventoryItem
import com.example.data.model.StyleProfile
import com.example.ui.components.BoutiqueFitChartCard
import com.example.ui.components.ScrollControlsDock
import com.example.ui.components.ShoppingBagHeaderButton
import com.example.ui.theme.atelierSwatchColor
import com.example.ui.viewmodel.DataUiState
import com.example.ui.viewmodel.GarmentScanUiState
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiqueFitChartHelper
import com.example.util.ClosetAnalyticsHelper
import com.example.util.ExactSizeStockAlertState
import com.example.util.FitChartFilter
import com.example.util.LocalAppCurrency
import com.example.util.OutfitDesignArtworkHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun BoutiqueInventoryScreen(
    inventoryState: DataUiState<List<InventoryItem>>,
    garmentScanState: GarmentScanUiState,
    defaultDistrict: String,
    styleProfile: StyleProfile = StyleProfile(),
    sizeMatchAlertState: ExactSizeStockAlertState = ExactSizeStockAlertState(),
    bagItemCount: Int = 0,
    bagQuantitiesByItemId: Map<String, Int> = emptyMap(),
    onOpenBag: () -> Unit = {},
    onAddToBag: (InventoryItem) -> Unit = {},
    onAcknowledgeSizeMatchAlerts: () -> Unit = {},
    onAddItem: (InventoryItem) -> Unit,
    onToggleStock: (itemId: String, inStock: Boolean) -> Unit,
    onToggleWishlist: (itemId: String, wishlist: Boolean) -> Unit = { _, _ -> },
    onUpdateItem: (InventoryItem) -> Unit = {},
    onDeleteItem: (itemId: String) -> Unit,
    onSeedStarterInventory: () -> Unit,
    onAnalyzeGarmentBitmap: (android.graphics.Bitmap) -> Unit,
    onClearGarmentScan: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var selectedFilter by rememberSaveable { mutableStateOf("All") }
    var filterTransitionDir by remember { mutableStateOf(1) }
    var filterTransitionTrigger by remember { mutableStateOf(0) }
    var selectedColors by rememberSaveable { mutableStateOf(listOf<String>()) }
    var activeFitChartFilter by remember { mutableStateOf<FitChartFilter?>(null) }
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<InventoryItem?>(null) }
    var scannedPrefill by remember { mutableStateOf<AiGarmentScanResult?>(null) }

    // Zero-permission Android Photo Picker (Play Policy compliant)
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val bitmap = withContext(Dispatchers.IO) {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream)
                    }
                }
                if (bitmap != null) {
                    onAnalyzeGarmentBitmap(bitmap)
                }
            }
        }
    }

    LaunchedEffect(garmentScanState) {
        if (garmentScanState is GarmentScanUiState.Success) {
            scannedPrefill = garmentScanState.result
            showAddDialog = true
        }
    }

    val wishlistCount = (inventoryState as? DataUiState.Success)?.data?.count { it.wishlist } ?: 0
    val alterationsCount = (inventoryState as? DataUiState.Success)?.data?.count {
        it.alterationStatus != "None" || it.alterationNote.isNotBlank()
    } ?: 0
    val filterOptions = listOf(
        "All" to stringResource(R.string.inventory_filter_all),
        "Ladies" to stringResource(R.string.inventory_filter_ladies),
        "Girls" to stringResource(R.string.inventory_filter_girls),
        "Teens" to stringResource(R.string.inventory_filter_teens),
        "Wishlist" to if (wishlistCount > 0) {
            "${stringResource(R.string.inventory_filter_wishlist)} ($wishlistCount)"
        } else {
            stringResource(R.string.inventory_filter_wishlist)
        },
        "Alterations" to if (alterationsCount > 0) {
            "${stringResource(R.string.inventory_filter_alterations)} ($alterationsCount)"
        } else {
            stringResource(R.string.inventory_filter_alterations)
        }
    )

    val allInventoryItems = (inventoryState as? DataUiState.Success)?.data.orEmpty()
    val audienceFilteredItems = remember(allInventoryItems, selectedFilter) {
        when (selectedFilter) {
            "All" -> allInventoryItems
            "Wishlist" -> allInventoryItems.filter { it.wishlist }
            "Alterations" -> allInventoryItems.filter {
                it.alterationStatus != "None" || it.alterationNote.isNotBlank()
            }
            else -> allInventoryItems.filter { it.audience == selectedFilter }
        }
    }
    val colorPaletteOptions = remember(allInventoryItems) {
        ClosetAnalyticsHelper.buildInventoryColorOptions(allInventoryItems)
    }
    val colorMatchCounts = remember(audienceFilteredItems, colorPaletteOptions) {
        colorPaletteOptions.associateWith { hue ->
            audienceFilteredItems.count { item ->
                ClosetAnalyticsHelper.matchesColorFilter(item.color, hue)
            }
        }
    }
    val filteredInventoryItems = remember(audienceFilteredItems, selectedColors, activeFitChartFilter, styleProfile) {
        val colorFiltered = if (selectedColors.isEmpty()) {
            audienceFilteredItems
        } else {
            audienceFilteredItems.filter { item ->
                ClosetAnalyticsHelper.matchesAnyColor(item.color, selectedColors)
            }
        }
        if (activeFitChartFilter == null) {
            colorFiltered
        } else {
            colorFiltered.filter { item ->
                BoutiqueFitChartHelper.matchesFilter(item, styleProfile, activeFitChartFilter)
            }
        }
    }

    val listState = rememberLazyListState()
    val layoutDirection = LocalLayoutDirection.current
    val rtlSign = if (layoutDirection == LayoutDirection.Rtl) -1f else 1f
    val filterSlideProgress = remember { Animatable(1f) }

    LaunchedEffect(filterTransitionTrigger) {
        if (filterTransitionTrigger > 0) {
            filterSlideProgress.snapTo(0f)
            filterSlideProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing)
            )
        }
    }

    val selectFilter: (String) -> Unit = { nextKey ->
        if (nextKey != selectedFilter) {
            val prevIdx = filterOptions.indexOfFirst { it.first == selectedFilter }.coerceAtLeast(0)
            val nextIdx = filterOptions.indexOfFirst { it.first == nextKey }.coerceAtLeast(0)
            filterTransitionDir = if (nextIdx >= prevIdx) 1 else -1
            selectedFilter = nextKey
            filterTransitionTrigger += 1
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp)
                .align(Alignment.TopCenter)
                .testTag("inventory_lazy_list"),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 180.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f).padding(end = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.inventory_title),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = stringResource(R.string.inventory_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    ShoppingBagHeaderButton(
                        itemCount = bagItemCount,
                        onClick = onOpenBag
                    )
                }
            }

            if (sizeMatchAlertState.unreadCount > 0) {
                item {
                    val alertHeadline = if (sizeMatchAlertState.unreadCount == 1) {
                        stringResource(R.string.stock_alert_banner_title_one)
                    } else {
                        stringResource(R.string.stock_alert_banner_title_many, sizeMatchAlertState.unreadCount)
                    }
                    val namesSummary = sizeMatchAlertState.newMatchingItems.take(3).joinToString(" • ") {
                        "${it.name} (${it.sizeRange})"
                    } + if (sizeMatchAlertState.newMatchingItems.size > 3) {
                        " +${sizeMatchAlertState.newMatchingItems.size - 3} more"
                    } else {
                        ""
                    }
                    AnimatedVisibility(visible = true) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.42f)),
                            shape = MaterialTheme.shapes.large,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inventory_exact_size_alert_banner")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.error,
                                    shape = CircleShape,
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.NotificationsActive,
                                            contentDescription = stringResource(R.string.cd_stock_alert_bell),
                                            tint = MaterialTheme.colorScheme.onError,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = alertHeadline,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    Text(
                                        text = namesSummary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.88f),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                OutlinedButton(
                                    onClick = onAcknowledgeSizeMatchAlerts,
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("dismiss_stock_alert_button")
                                ) {
                                    Text(stringResource(R.string.stock_alert_dismiss_cta))
                                }
                            }
                        }
                    }
                }
            }

            // Ladies & Girls Visual Department Banners
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DepartmentBannerCard(
                        imageRes = R.drawable.img_ladies_collection_1793445197717,
                        title = "Ladies Atelier",
                        subtitle = "Maxi, Linen & Abayas",
                        selected = selectedFilter == "Ladies",
                        onClick = {
                            selectFilter(if (selectedFilter == "Ladies") "All" else "Ladies")
                        },
                        modifier = Modifier.weight(1f)
                    )
                    DepartmentBannerCard(
                        imageRes = R.drawable.img_girls_collection_1793445199505,
                        title = "Girls & Teens",
                        subtitle = "Tiered & Playful Modest",
                        selected = selectedFilter == "Girls",
                        onClick = {
                            selectFilter(if (selectedFilter == "Girls") "All" else "Girls")
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Multimodal Garment Photo Scan Action + Audience Filter Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        enabled = garmentScanState !is GarmentScanUiState.Scanning,
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("scan_garment_photo_button")
                    ) {
                        if (garmentScanState is GarmentScanUiState.Scanning) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(stringResource(R.string.inventory_scanning_photo))
                        } else {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.inventory_scan_photo))
                        }
                    }

                    if (garmentScanState is GarmentScanUiState.Error) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = garmentScanState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(onClick = onClearGarmentScan) {
                                    Text("Dismiss")
                                }
                            }
                        }
                    }

                    if (allInventoryItems.isNotEmpty()) {
                        BoutiqueFitChartCard(
                            items = allInventoryItems,
                            styleProfile = styleProfile,
                            activeFilter = activeFitChartFilter,
                            onToggleFilter = { next ->
                                activeFitChartFilter = if (activeFitChartFilter == next) null else next
                                filterTransitionDir = if (activeFitChartFilter != null) 1 else -1
                                filterTransitionTrigger += 1
                            },
                            onClearFilter = {
                                if (activeFitChartFilter != null) {
                                    activeFitChartFilter = null
                                    filterTransitionDir = -1
                                    filterTransitionTrigger += 1
                                }
                            }
                        )
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.testTag("inventory_filter_row")
                    ) {
                        items(filterOptions, key = { it.first }) { (key, label) ->
                            val isChipSelected = selectedFilter == key
                            val chipScale by animateFloatAsState(
                                targetValue = if (isChipSelected) 1.03f else 1f,
                                animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f),
                                label = "filter_chip_scale"
                            )
                            FilterChip(
                                selected = isChipSelected,
                                onClick = { selectFilter(key) },
                                leadingIcon = {
                                    AnimatedVisibility(
                                        visible = isChipSelected,
                                        enter = fadeIn(tween(180)) + expandHorizontally(tween(180)) + scaleIn(initialScale = 0.7f, animationSpec = tween(180)),
                                        exit = fadeOut(tween(140)) + shrinkHorizontally(tween(140)) + scaleOut(targetScale = 0.7f, animationSpec = tween(140))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                },
                                label = { Text(label) },
                                modifier = Modifier
                                    .graphicsLayer {
                                        scaleX = chipScale
                                        scaleY = chipScale
                                    }
                                    .testTag("inventory_filter_${key.lowercase()}")
                            )
                        }
                    }

                    ColorPaletteFilterBar(
                        paletteOptions = colorPaletteOptions,
                        selectedColors = selectedColors,
                        colorCounts = colorMatchCounts,
                        onToggleColor = { hue ->
                            selectedColors = if (selectedColors.any { it.equals(hue, ignoreCase = true) }) {
                                selectedColors.filterNot { it.equals(hue, ignoreCase = true) }
                            } else {
                                selectedColors + hue
                            }
                        },
                        onClearColors = { selectedColors = emptyList() }
                    )
                }
            }

            when (inventoryState) {
                is DataUiState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is DataUiState.Error -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = MaterialTheme.shapes.large,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = inventoryState.message,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is DataUiState.Success -> {
                    val filteredItems = filteredInventoryItems
                    val hasActiveFilters = selectedFilter != "All" || selectedColors.isNotEmpty() || activeFitChartFilter != null

                    if (filteredItems.isEmpty()) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                ),
                                shape = MaterialTheme.shapes.extraLarge,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .animateItem(
                                        fadeInSpec = tween(220, easing = FastOutSlowInEasing),
                                        placementSpec = spring(dampingRatio = 0.85f, stiffness = 360f),
                                        fadeOutSpec = tween(160)
                                    )
                                    .graphicsLayer {
                                        val p = filterSlideProgress.value
                                        alpha = 0.25f + (0.75f * p)
                                        translationX = (1f - p) * 28.dp.toPx() * filterTransitionDir * rtlSign
                                    }
                                    .testTag("empty_inventory_state")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = CircleShape,
                                        modifier = Modifier.size(60.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = if (hasActiveFilters && inventoryState.data.isNotEmpty()) {
                                                    Icons.Default.Palette
                                                } else {
                                                    Icons.Default.Checkroom
                                                },
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = if (hasActiveFilters && inventoryState.data.isNotEmpty()) {
                                            stringResource(R.string.inventory_color_empty_title)
                                        } else {
                                            stringResource(R.string.inventory_empty_title)
                                        },
                                        style = MaterialTheme.typography.titleLarge,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = if (hasActiveFilters && inventoryState.data.isNotEmpty()) {
                                            stringResource(R.string.inventory_color_empty_body)
                                        } else {
                                            stringResource(R.string.inventory_empty_body)
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center
                                    )
                                    if (hasActiveFilters && inventoryState.data.isNotEmpty()) {
                                        Button(
                                            onClick = {
                                                selectFilter("All")
                                                selectedColors = emptyList()
                                                activeFitChartFilter = null
                                            },
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("inventory_clear_all_filters_button")
                                        ) {
                                            Text(stringResource(R.string.inventory_color_clear_all))
                                        }
                                    } else {
                                        Button(
                                            onClick = onSeedStarterInventory,
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("empty_seed_boutique_button")
                                        ) {
                                            Text(stringResource(R.string.atelier_seed_starter_cta))
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        items(filteredItems, key = { it.id }) { item ->
                            val itemIdx = filteredItems.indexOf(item).coerceAtMost(6)
                            Box(
                                modifier = Modifier
                                    .animateItem(
                                        fadeInSpec = tween(220, easing = FastOutSlowInEasing),
                                        placementSpec = spring(dampingRatio = 0.82f, stiffness = 360f),
                                        fadeOutSpec = tween(150)
                                    )
                                    .graphicsLayer {
                                        val staggerOffset = (itemIdx * 0.06f).coerceAtMost(0.32f)
                                        val localProgress = ((filterSlideProgress.value - staggerOffset) / (1f - staggerOffset)).coerceIn(0f, 1f)
                                        alpha = 0.2f + (0.8f * localProgress)
                                        translationX = (1f - localProgress) * 32.dp.toPx() * filterTransitionDir * rtlSign
                                    }
                            ) {
                                InventoryGarmentCard(
                                    item = item,
                                    isNewExactSizeMatch = item.id in sizeMatchAlertState.newItemIds,
                                    bagQuantity = bagQuantitiesByItemId[item.id] ?: 0,
                                    onToggleStock = { checked -> onToggleStock(item.id, checked) },
                                    onToggleWishlist = { onToggleWishlist(item.id, !item.wishlist) },
                                    onAddToBag = { onAddToBag(item) },
                                    onEdit = { editingItem = item },
                                    onDelete = { onDeleteItem(item.id) }
                                )
                            }
                        }
                    }
                }
            }
        }

        ScrollControlsDock(
            listState = listState,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = 88.dp)
        )

        FloatingActionButton(
            onClick = {
                scannedPrefill = null
                showAddDialog = true
            },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_inventory_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.inventory_add_item)
                )
                Text(
                    text = stringResource(R.string.inventory_add_item),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }

    if (showAddDialog) {
        AddGarmentDialog(
            prefill = scannedPrefill,
            defaultDistrict = defaultDistrict,
            onDismiss = {
                showAddDialog = false
                scannedPrefill = null
                onClearGarmentScan()
            },
            onSave = { newItem ->
                onAddItem(newItem)
                showAddDialog = false
                scannedPrefill = null
                onClearGarmentScan()
            }
        )
    }

    editingItem?.let { item ->
        EditGarmentDialog(
            item = item,
            onDismiss = { editingItem = null },
            onSave = { updated ->
                onUpdateItem(updated)
                editingItem = null
            }
        )
    }
}

@Composable
private fun DepartmentBannerCard(
    imageRes: Int,
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = if (selected) 5.dp else 1.dp),
        modifier = modifier.height(115.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x22000000), Color(0xCC1E1216))
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }
    }
}

@Composable
private fun ColorPaletteFilterBar(
    paletteOptions: List<String>,
    selectedColors: List<String>,
    colorCounts: Map<String, Int>,
    onToggleColor: (String) -> Unit,
    onClearColors: () -> Unit
) {
    val allHuesSelected = selectedColors.isEmpty()
    val fallbackColor = MaterialTheme.colorScheme.primary

    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("inventory_color_filter_bar")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Palette,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = stringResource(R.string.inventory_color_palette_label),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (selectedColors.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        ) {
                            Text(
                                text = stringResource(R.string.inventory_color_selected_count, selectedColors.size),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                if (selectedColors.isNotEmpty()) {
                    TextButton(
                        onClick = onClearColors,
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("inventory_color_clear_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = stringResource(R.string.inventory_color_clear),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.testTag("inventory_color_swatch_row")
            ) {
                item(key = "all_hues") {
                    val containerColor by animateColorAsState(
                        targetValue = if (allHuesSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        animationSpec = spring(),
                        label = "all_hues_bg"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (allHuesSelected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        animationSpec = spring(),
                        label = "all_hues_fg"
                    )
                    Surface(
                        onClick = onClearColors,
                        shape = CircleShape,
                        color = containerColor,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (allHuesSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .semantics { selected = allHuesSelected }
                            .testTag("inventory_color_chip_all")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.inventory_color_all_hues),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (allHuesSelected) FontWeight.SemiBold else FontWeight.Medium
                                ),
                                color = contentColor
                            )
                        }
                    }
                }

                items(paletteOptions, key = { it.lowercase() }) { hue ->
                    val isSelected = selectedColors.any { it.equals(hue, ignoreCase = true) }
                    val count = colorCounts[hue] ?: 0
                    val swatchColor = atelierSwatchColor(colorName = hue, fallback = fallbackColor)
                    val checkTint = if (swatchColor.luminance() > 0.55f) Color(0xFF2B2023) else Color.White
                    val slug = hue.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
                    val hueLabel = "$hue ($count)"

                    val containerColor by animateColorAsState(
                        targetValue = if (isSelected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        },
                        animationSpec = spring(),
                        label = "swatch_bg_$slug"
                    )
                    val borderColor by animateColorAsState(
                        targetValue = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)
                        },
                        animationSpec = spring(),
                        label = "swatch_border_$slug"
                    )
                    val chipAlpha = if (count == 0 && !isSelected) 0.62f else 1f
                    val chipContentDesc = stringResource(R.string.cd_inventory_color_chip, hue, count)

                    Surface(
                        onClick = { onToggleColor(hue) },
                        shape = CircleShape,
                        color = containerColor.copy(alpha = if (isSelected) 1f else chipAlpha),
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = borderColor
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .semantics {
                                selected = isSelected
                                contentDescription = chipContentDesc
                            }
                            .testTag("inventory_color_chip_$slug")
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 8.dp, end = 12.dp, top = 7.dp, bottom = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(swatchColor)
                                    .border(
                                        width = 1.dp,
                                        color = if (swatchColor.luminance() > 0.8f) {
                                            Color(0x664A3B3D)
                                        } else {
                                            Color.White.copy(alpha = 0.55f)
                                        },
                                        shape = CircleShape
                                    )
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = checkTint,
                                        modifier = Modifier.size(11.dp)
                                    )
                                }
                            }
                            Text(
                                text = if (count > 0) hueLabel else hue,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                                ),
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = chipAlpha)
                                },
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InventoryGarmentCard(
    item: InventoryItem,
    isNewExactSizeMatch: Boolean = false,
    bagQuantity: Int = 0,
    onToggleStock: (Boolean) -> Unit,
    onToggleWishlist: () -> Unit = {},
    onAddToBag: () -> Unit = {},
    onEdit: () -> Unit = {},
    onDelete: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = if (isNewExactSizeMatch) {
            BorderStroke(1.5.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.65f))
        } else {
            null
        },
        elevation = CardDefaults.cardElevation(defaultElevation = if (isNewExactSizeMatch) 4.dp else 2.dp),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("inventory_item_card_${item.id}")
    ) {
        val garmentImageRes = remember(item.name, item.audience, item.category, item.color, item.boutiqueName, item.trendTag, item.coverageSummary) {
            OutfitDesignArtworkHelper.resolveInventoryItemImage(item)
        }
        val previewPainter = if (LocalInspectionMode.current) {
            painterResource(garmentImageRes)
        } else {
            null
        }
        val currentCurrency = LocalAppCurrency.current.currentCurrency
        val priceLabel = if (item.priceUsd <= 0.0) {
            stringResource(R.string.inventory_closet_piece)
        } else {
            AtelierPlanningHelper.formatUsd(item.priceUsd, currentCurrency)
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                AsyncImage(
                    model = garmentImageRes,
                    contentDescription = stringResource(R.string.cd_inventory_garment_image, item.name),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    alpha = if (item.inStock) 1f else 0.62f,
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("inventory_item_image_${item.id}")
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.45f)
                                )
                            )
                        )
                )
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    shape = CircleShape,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = priceLabel,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                    shape = CircleShape,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    IconButton(
                        onClick = onToggleWishlist,
                        modifier = Modifier.testTag("wishlist_inventory_${item.id}")
                    ) {
                        Icon(
                            imageVector = if (item.wishlist) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = stringResource(R.string.cd_toggle_wishlist),
                            tint = if (item.wishlist) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                if (!item.inStock) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.95f),
                        shape = CircleShape,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.inventory_out_of_stock),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = CircleShape
                    ) {
                        Text(
                            text = item.audience,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = CircleShape
                    ) {
                        Text(
                            text = item.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (isNewExactSizeMatch) {
                        Surface(
                            color = MaterialTheme.colorScheme.error,
                            shape = CircleShape,
                            modifier = Modifier.testTag("new_fit_badge_${item.id}")
                        ) {
                            Text(
                                text = stringResource(R.string.stock_alert_new_fit_pill),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onError,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    if (item.wishlist) {
                        Surface(
                            color = if (item.inStock) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.tertiaryContainer
                            },
                            shape = CircleShape,
                            modifier = Modifier.testTag("wishlist_badge_${item.id}")
                        ) {
                            Text(
                                text = stringResource(
                                    if (item.inStock) {
                                        R.string.inventory_wishlist_instock_badge
                                    } else {
                                        R.string.inventory_wishlist_restock_badge
                                    }
                                ),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = if (item.inStock) {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onTertiaryContainer
                                },
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    if (item.alterationStatus.isNotBlank() && item.alterationStatus != "None") {
                        val altContainer = when (item.alterationStatus) {
                            "Needed" -> MaterialTheme.colorScheme.errorContainer
                            "At Tailor" -> MaterialTheme.colorScheme.tertiaryContainer
                            else -> MaterialTheme.colorScheme.secondaryContainer
                        }
                        val altContent = when (item.alterationStatus) {
                            "Needed" -> MaterialTheme.colorScheme.onErrorContainer
                            "At Tailor" -> MaterialTheme.colorScheme.onTertiaryContainer
                            else -> MaterialTheme.colorScheme.onSecondaryContainer
                        }
                        Surface(
                            color = altContainer,
                            shape = CircleShape,
                            modifier = Modifier.testTag("alteration_badge_${item.id}")
                        ) {
                            Text(
                                text = stringResource(R.string.inventory_tailor_prefix, item.alterationStatus),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = altContent,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

            Text(
                text = item.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Storefront,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = "${item.boutiqueName} • ${item.sizeRange}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (item.color.isNotBlank()) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val swatchColor = atelierSwatchColor(
                        colorName = item.color,
                        fallback = MaterialTheme.colorScheme.primary
                    )
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(swatchColor)
                            .border(
                                width = 0.75.dp,
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f),
                                shape = CircleShape
                            )
                    )
                    Text(
                        text = item.color,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = item.coverageSummary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (item.desiredSizeNote.isNotBlank()) {
                Text(
                    text = "Desired size: ${item.desiredSizeNote}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            if (item.alterationNote.isNotBlank() || item.alterationCostUsd > 0.0) {
                val altCurrency = LocalAppCurrency.current.currentCurrency
                val altSummary = buildString {
                    if (item.alterationNote.isNotBlank()) append("Alteration: ${item.alterationNote}")
                    if (item.alterationCostUsd > 0.0) {
                        if (isNotEmpty()) append(" • ")
                        append("+${AtelierPlanningHelper.formatUsd(item.alterationCostUsd, altCurrency)} tailoring")
                    }
                }
                Text(
                    text = altSummary,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.testTag("alteration_note_${item.id}")
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                    shape = CircleShape,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Text(
                        text = item.trendTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (item.inStock) {
                            stringResource(R.string.inventory_in_stock)
                        } else {
                            stringResource(R.string.inventory_out_of_stock)
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (item.inStock) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                    )
                    Switch(
                        checked = item.inStock,
                        onCheckedChange = onToggleStock,
                        modifier = Modifier.testTag("stock_switch_${item.id}")
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onAddToBag,
                    enabled = item.inStock,
                    shape = MaterialTheme.shapes.medium,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("add_to_bag_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalMall,
                        contentDescription = stringResource(R.string.cd_add_to_bag),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = when {
                            !item.inStock -> stringResource(R.string.inventory_out_of_stock)
                            bagQuantity > 0 -> stringResource(R.string.bag_in_bag_count, bagQuantity)
                            else -> stringResource(R.string.bag_add_cta)
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.testTag("edit_inventory_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = stringResource(R.string.cd_edit_inventory_item),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_inventory_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete_item),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        }
    }
}

@Composable
private fun AddGarmentDialog(
    prefill: AiGarmentScanResult?,
    defaultDistrict: String,
    onDismiss: () -> Unit,
    onSave: (InventoryItem) -> Unit
) {
    var name by rememberSaveable(prefill) { mutableStateOf(prefill?.suggestedName.orEmpty()) }
    var audience by rememberSaveable(prefill) {
        mutableStateOf(
            prefill?.audience?.takeIf { it in FashionCatalogConstants.ITEM_AUDIENCE_OPTIONS }
                ?: "Ladies"
        )
    }
    var category by rememberSaveable(prefill) {
        mutableStateOf(
            prefill?.category?.takeIf { it in FashionCatalogConstants.CATEGORY_OPTIONS }
                ?: "Dress & Abaya"
        )
    }
    var boutiqueName by rememberSaveable { mutableStateOf("Atelier Noor") }
    var neighborhood by rememberSaveable { mutableStateOf(defaultDistrict) }
    var priceText by rememberSaveable { mutableStateOf("68") }
    var alterationCostText by rememberSaveable { mutableStateOf("") }
    var color by rememberSaveable(prefill) { mutableStateOf(prefill?.color ?: "Rosewood") }
    var sizeRange by rememberSaveable { mutableStateOf("S - XL") }
    var coverageSummary by rememberSaveable(prefill) {
        mutableStateOf(prefill?.coverageSummary ?: "High neckline, full wrist sleeves, opaque ankle-length drape")
    }
    var trendTag by rememberSaveable(prefill) {
        mutableStateOf(prefill?.trendTag ?: "Quiet Luxury Linen")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (prefill != null) "AI-Analyzed Modest Piece" else "Add Local Boutique or Closet Piece",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (prefill != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = prefill.stylingTip,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.form_garment_name)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("garment_name_input")
                )

                Text("Wearer Category", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FashionCatalogConstants.ITEM_AUDIENCE_OPTIONS.forEach { option ->
                        FilterChip(
                            selected = audience == option,
                            onClick = { audience = option },
                            label = { Text(option) }
                        )
                    }
                }

                Text("Apparel Type", style = MaterialTheme.typography.labelLarge)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(FashionCatalogConstants.CATEGORY_OPTIONS) { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat) }
                        )
                    }
                }

                OutlinedTextField(
                    value = boutiqueName,
                    onValueChange = { boutiqueName = it },
                    label = { Text(stringResource(R.string.form_boutique_name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it },
                        label = { Text(stringResource(R.string.form_price)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = alterationCostText,
                        onValueChange = { alterationCostText = it },
                        label = { Text(stringResource(R.string.inventory_alteration_cost_label)) },
                        placeholder = { Text("0") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("garment_alteration_cost_input")
                    )
                }
                OutlinedTextField(
                    value = color,
                    onValueChange = { color = it },
                    label = { Text(stringResource(R.string.form_color)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = sizeRange,
                        onValueChange = { sizeRange = it },
                        label = { Text(stringResource(R.string.form_size_range)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = neighborhood,
                        onValueChange = { neighborhood = it },
                        label = { Text(stringResource(R.string.form_neighborhood)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                OutlinedTextField(
                    value = coverageSummary,
                    onValueChange = { coverageSummary = it },
                    label = { Text(stringResource(R.string.form_coverage_summary)) },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = trendTag,
                    onValueChange = { trendTag = it },
                    label = { Text(stringResource(R.string.form_trend_tag)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedPrice = priceText.toDoubleOrNull()?.coerceIn(0.0, 50000.0) ?: 0.0
                    val parsedAlteration = alterationCostText.toDoubleOrNull()?.coerceIn(0.0, 5000.0) ?: 0.0
                    onSave(
                        InventoryItem(
                            name = name.ifBlank { "Modest Apparel Piece" },
                            category = category,
                            audience = audience,
                            boutiqueName = boutiqueName.ifBlank { "Personal Closet" },
                            neighborhood = neighborhood,
                            priceUsd = parsedPrice,
                            alterationCostUsd = parsedAlteration,
                            color = color.ifBlank { "Neutral" },
                            sizeRange = sizeRange.ifBlank { "One Size" },
                            coverageSummary = coverageSummary,
                            trendTag = trendTag.ifBlank { "Contemporary Modest" },
                            inStock = true
                        )
                    )
                },
                modifier = Modifier.testTag("confirm_save_garment_button")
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditGarmentDialog(
    item: InventoryItem,
    onDismiss: () -> Unit,
    onSave: (InventoryItem) -> Unit
) {
    var name by rememberSaveable(item.id) { mutableStateOf(item.name) }
    var boutiqueName by rememberSaveable(item.id) { mutableStateOf(item.boutiqueName) }
    var priceText by rememberSaveable(item.id) {
        mutableStateOf(if (item.priceUsd % 1.0 == 0.0) item.priceUsd.toInt().toString() else item.priceUsd.toString())
    }
    var color by rememberSaveable(item.id) { mutableStateOf(item.color) }
    var sizeRange by rememberSaveable(item.id) { mutableStateOf(item.sizeRange) }
    var desiredSizeNote by rememberSaveable(item.id) { mutableStateOf(item.desiredSizeNote) }
    var alterationStatus by rememberSaveable(item.id) {
        mutableStateOf(
            item.alterationStatus.takeIf { it in FashionCatalogConstants.ALTERATION_STATUS_OPTIONS }
                ?: "None"
        )
    }
    var alterationNote by rememberSaveable(item.id) { mutableStateOf(item.alterationNote) }
    var alterationCostText by rememberSaveable(item.id) {
        mutableStateOf(
            when {
                item.alterationCostUsd <= 0.0 -> ""
                item.alterationCostUsd % 1.0 == 0.0 -> item.alterationCostUsd.toInt().toString()
                else -> item.alterationCostUsd.toString()
            }
        )
    }
    var inStock by rememberSaveable(item.id) { mutableStateOf(item.inStock) }
    var wishlist by rememberSaveable(item.id) { mutableStateOf(item.wishlist) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.inventory_edit_item_title),
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.form_garment_name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_garment_name_input")
                )
                OutlinedTextField(
                    value = boutiqueName,
                    onValueChange = { boutiqueName = it },
                    label = { Text(stringResource(R.string.form_boutique_name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it },
                        label = { Text(stringResource(R.string.form_price)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("edit_garment_price_input")
                    )
                    OutlinedTextField(
                        value = color,
                        onValueChange = { color = it },
                        label = { Text(stringResource(R.string.form_color)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = sizeRange,
                        onValueChange = { sizeRange = it },
                        label = { Text(stringResource(R.string.form_size_range)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = desiredSizeNote,
                        onValueChange = { desiredSizeNote = it },
                        label = { Text(stringResource(R.string.inventory_desired_size_label)) },
                        placeholder = { Text(stringResource(R.string.inventory_desired_size_hint)) },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("edit_garment_desired_size_input")
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.inventory_in_stock), style = MaterialTheme.typography.bodyMedium)
                    Switch(checked = inStock, onCheckedChange = { inStock = it })
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.inventory_wishlist_switch_label), style = MaterialTheme.typography.bodyMedium)
                    Switch(
                        checked = wishlist,
                        onCheckedChange = { wishlist = it },
                        modifier = Modifier.testTag("edit_garment_wishlist_switch")
                    )
                }
                Text(
                    text = stringResource(R.string.inventory_alteration_status_label),
                    style = MaterialTheme.typography.labelLarge
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FashionCatalogConstants.ALTERATION_STATUS_OPTIONS.forEach { status ->
                        val slug = status.lowercase().replace(" ", "_")
                        FilterChip(
                            selected = alterationStatus == status,
                            onClick = { alterationStatus = status },
                            label = { Text(status) },
                            modifier = Modifier.testTag("alteration_status_chip_$slug")
                        )
                    }
                }
                OutlinedTextField(
                    value = alterationCostText,
                    onValueChange = { alterationCostText = it },
                    label = { Text(stringResource(R.string.inventory_alteration_cost_label)) },
                    placeholder = { Text("0") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_garment_alteration_cost_input")
                )
                OutlinedTextField(
                    value = alterationNote,
                    onValueChange = { alterationNote = it.take(180) },
                    label = { Text(stringResource(R.string.inventory_alteration_note_label)) },
                    placeholder = { Text(stringResource(R.string.inventory_alteration_note_hint)) },
                    minLines = 2,
                    maxLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_garment_alteration_note_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedPrice = priceText.toDoubleOrNull()?.coerceIn(0.0, 50000.0) ?: item.priceUsd
                    val parsedAlteration = if (alterationCostText.isBlank()) {
                        0.0
                    } else {
                        alterationCostText.toDoubleOrNull()?.coerceIn(0.0, 5000.0) ?: item.alterationCostUsd
                    }
                    onSave(
                        item.copy(
                            name = name.trim().ifBlank { item.name },
                            boutiqueName = boutiqueName.trim().ifBlank { item.boutiqueName },
                            priceUsd = parsedPrice,
                            alterationCostUsd = parsedAlteration,
                            color = color.trim().ifBlank { item.color },
                            sizeRange = sizeRange.trim().ifBlank { item.sizeRange },
                            desiredSizeNote = desiredSizeNote.trim().take(40),
                            alterationStatus = alterationStatus,
                            alterationNote = alterationNote.trim().take(180),
                            inStock = inStock,
                            wishlist = wishlist
                        )
                    )
                },
                modifier = Modifier.testTag("confirm_edit_garment_button")
            ) {
                Text(stringResource(R.string.inventory_edit_save_cta))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}
