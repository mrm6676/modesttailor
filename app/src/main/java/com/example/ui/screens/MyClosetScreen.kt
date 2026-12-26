package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import com.example.data.model.SavedTryOnLook
import com.example.data.model.StyleProfile
import com.example.data.model.formattedSizeSummary
import com.example.ui.components.ScrollControlsDock
import com.example.ui.theme.EditorialScrimBottom
import com.example.ui.theme.EditorialScrimTop
import com.example.ui.theme.atelierSwatchColor
import com.example.ui.viewmodel.DataUiState
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiqueBreakdownEntry
import com.example.util.ClosetAnalyticsHelper
import com.example.util.LocalAppCurrency
import com.example.util.ClosetAnalyticsSummary
import com.example.util.ClosetSearchHelper
import com.example.util.ClosetSearchHelper.deriveStyleTags
import com.example.util.ClosetSearchHelper.matchesClosetFilter
import com.example.util.ColorDistributionEntry
import com.example.util.OutfitDesignArtworkHelper
import com.example.util.OutfitPriceBreakdown
import com.example.util.OutfitShareHelper.toShareableOutfit
import com.example.util.SizeMatchingHelper.matchesExactSizes

private val MY_CLOSET_FILTERS = listOf("All", "Favorites", "Ladies", "Girls", "Teens")

enum class ClosetSubTab {
    OUTFITS,
    TRY_ON_GALLERY
}

@Composable
fun MyClosetScreen(
    savedOutfitsState: DataUiState<List<SavedOutfit>>,
    tryOnLooksState: DataUiState<List<SavedTryOnLook>> = DataUiState.Success(emptyList()),
    styleProfile: StyleProfile? = null,
    inventoryItems: List<InventoryItem> = emptyList(),
    capsuleOutfitIds: Set<String> = emptySet(),
    isAuthenticated: Boolean = true,
    initialTab: ClosetSubTab = ClosetSubTab.OUTFITS,
    onSignInClick: () -> Unit = {},
    onToggleFavorite: (outfitId: String, favorite: Boolean) -> Unit,
    onUpdateOutfitNotes: (outfitId: String, title: String, stylingNotes: String, favorite: Boolean) -> Unit,
    onDeleteOutfit: (outfitId: String) -> Unit,
    onShareOutfit: (AiCuratedOutfit) -> Unit = {},
    onAddToShopping: (String, OutfitPriceBreakdown) -> Unit = { _, _ -> },
    onToggleCapsule: (String, String) -> Unit = { _, _ -> },
    onLogOutfitWear: (outfitId: String) -> Unit = {},
    onAdjustOutfitWear: (outfitId: String, nextCount: Int) -> Unit = { _, _ -> },
    onTryOnOutfit: (SavedOutfit) -> Unit = {},
    onDeleteTryOnLook: (lookId: String) -> Unit = {},
    onShareTryOnLook: (Bitmap, String) -> Unit = { _, _ -> },
    onTryAgainSavedLook: (SavedTryOnLook) -> Unit = {},
    onNavigateToStylist: () -> Unit = {}
) {
    var activeTab by rememberSaveable { mutableStateOf(initialTab) }
    LaunchedEffect(initialTab) {
        if (initialTab == ClosetSubTab.TRY_ON_GALLERY) {
            activeTab = ClosetSubTab.TRY_ON_GALLERY
        }
    }
    BackHandler(enabled = activeTab == ClosetSubTab.TRY_ON_GALLERY) {
        activeTab = ClosetSubTab.OUTFITS
    }

    val tryOnCount = (tryOnLooksState as? DataUiState.Success)?.data?.size ?: 0
    val headerSection: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.lookbook_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    if (activeTab == ClosetSubTab.OUTFITS && savedOutfitsState is DataUiState.Success && savedOutfitsState.data.isNotEmpty()) {
                        val total = savedOutfitsState.data.size
                        val favs = savedOutfitsState.data.count { it.favorite }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "$total Saved • $favs Pinned",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    } else if (activeTab == ClosetSubTab.TRY_ON_GALLERY && tryOnCount > 0) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "$tryOnCount Saved",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
                Text(
                    text = stringResource(
                        if (isAuthenticated) R.string.lookbook_subtitle else R.string.lookbook_subtitle_guest
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = activeTab == ClosetSubTab.OUTFITS,
                    onClick = { activeTab = ClosetSubTab.OUTFITS },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    modifier = Modifier.testTag("closet_tab_outfits")
                ) {
                    Text(stringResource(R.string.closet_tab_outfits), maxLines = 1)
                }
                SegmentedButton(
                    selected = activeTab == ClosetSubTab.TRY_ON_GALLERY,
                    onClick = { activeTab = ClosetSubTab.TRY_ON_GALLERY },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    modifier = Modifier.testTag("closet_tab_gallery")
                ) {
                    val label = if (tryOnCount > 0) {
                        "${stringResource(R.string.closet_tab_gallery)} ($tryOnCount)"
                    } else {
                        stringResource(R.string.closet_tab_gallery)
                    }
                    Text(label, maxLines = 1)
                }
            }
        }
    }

    if (activeTab == ClosetSubTab.TRY_ON_GALLERY) {
        TryOnGalleryContent(
            tryOnLooksState = tryOnLooksState,
            isAuthenticated = isAuthenticated,
            headerContent = headerSection,
            onDeleteLook = onDeleteTryOnLook,
            onShareLook = onShareTryOnLook,
            onTryAgainLook = onTryAgainSavedLook,
            onNavigateToStylist = onNavigateToStylist
        )
        return
    }

    var selectedFilter by rememberSaveable { mutableStateOf("All") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var exactSizeOnly by rememberSaveable { mutableStateOf(false) }
    var selectedOutfitForDetail by remember { mutableStateOf<SavedOutfit?>(null) }
    var editingOutfit by remember { mutableStateOf<SavedOutfit?>(null) }

    val activeProfile = styleProfile ?: StyleProfile()
    val activeTokens = remember(searchQuery) {
        ClosetSearchHelper.parseQueryTokens(searchQuery)
    }
    val successOutfits = (savedOutfitsState as? DataUiState.Success)?.data.orEmpty()
    val availableTags = remember(successOutfits) {
        ClosetSearchHelper.collectAvailableTags(successOutfits)
    }
    val exactSizeMatchCount = remember(successOutfits, activeProfile, inventoryItems) {
        successOutfits.count { it.matchesExactSizes(activeProfile, inventoryItems) }
    }
    var analyticsExpanded by rememberSaveable { mutableStateOf(true) }
    val analyticsSummary = remember(successOutfits, inventoryItems) {
        ClosetAnalyticsHelper.analyzeCloset(successOutfits, inventoryItems)
    }

    val gridState = rememberLazyGridState()

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val gridColumns = when {
            maxWidth >= 840.dp -> 3
            maxWidth >= 320.dp -> 2
            else -> 1
        }

        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Fixed(gridColumns),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 920.dp)
                .testTag("my_closet_grid"),
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 124.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            item(span = { GridItemSpan(maxLineSpan) }) {
                headerSection()
            }

            if (!isAuthenticated) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                        ),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = stringResource(R.string.cd_sign_in_account),
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.closet_guest_sync_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = stringResource(R.string.closet_guest_sync_body),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            FilledTonalButton(
                                onClick = onSignInClick,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("closet_sign_in_button")
                            ) {
                                Text(stringResource(R.string.atelier_sign_in_chip))
                            }
                        }
                    }
                }
            }

            when (savedOutfitsState) {
                is DataUiState.Loading -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 56.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is DataUiState.Error -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = MaterialTheme.shapes.large,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = savedOutfitsState.message,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is DataUiState.Success -> {
                    val outfits = savedOutfitsState.data

                    // Search Bar & Quick Style Tags Filter (always accessible on My Closet)
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = {
                                    Text(stringResource(R.string.closet_search_placeholder))
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = null
                                    )
                                },
                                trailingIcon = {
                                    if (searchQuery.isNotEmpty()) {
                                        IconButton(
                                            onClick = { searchQuery = "" },
                                            modifier = Modifier.testTag("closet_search_clear_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Clear,
                                                contentDescription = "Clear search"
                                            )
                                        }
                                    }
                                },
                                singleLine = true,
                                shape = CircleShape,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("closet_search_input")
                            )

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                items(availableTags, key = { it.lowercase() }) { tag ->
                                    val isTagActive = tag.lowercase() in activeTokens
                                    FilterChip(
                                        selected = isTagActive,
                                        onClick = {
                                            searchQuery = ClosetSearchHelper.toggleTagInQuery(searchQuery, tag)
                                        },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.LocalOffer,
                                                contentDescription = null,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        },
                                        label = { Text(tag) },
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("closet_tag_chip_${tag.lowercase()}")
                                    )
                                }
                            }

                            if (outfits.isNotEmpty()) {
                                ExactSizeFilterToggleBar(
                                    checked = exactSizeOnly,
                                    matchCount = exactSizeMatchCount,
                                    totalCount = outfits.size,
                                    sizeSummary = activeProfile.formattedSizeSummary(),
                                    onToggle = { exactSizeOnly = !exactSizeOnly }
                                )

                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(MY_CLOSET_FILTERS) { filter ->
                                        FilterChip(
                                            selected = selectedFilter == filter,
                                            onClick = { selectedFilter = filter },
                                            label = { Text(filter) },
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("closet_filter_chip_${filter.lowercase()}")
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (outfits.isEmpty()) {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                ),
                                shape = MaterialTheme.shapes.extraLarge,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp)
                                    .testTag("empty_lookbook_state")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = CircleShape,
                                        modifier = Modifier.size(64.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.Bookmarks,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.size(30.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = stringResource(R.string.lookbook_empty_title),
                                        style = MaterialTheme.typography.titleLarge,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = stringResource(R.string.lookbook_empty_body),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(18.dp))
                                    Button(
                                        onClick = onNavigateToStylist,
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("my_closet_explore_stylist_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(stringResource(R.string.my_closet_explore_stylist))
                                    }
                                }
                            }
                        }
                    } else {
                        val filtered = outfits.filter { outfit ->
                            outfit.matchesClosetFilter(
                                selectedAudienceFilter = selectedFilter,
                                searchQuery = searchQuery,
                                exactSizeOnly = exactSizeOnly,
                                styleProfile = activeProfile,
                                inventory = inventoryItems
                            )
                        }
                        val hasActiveSearchOrFilter =
                            exactSizeOnly || selectedFilter != "All" || activeTokens.isNotEmpty()

                        if (hasActiveSearchOrFilter && filtered.isNotEmpty()) {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (exactSizeOnly) {
                                            "Showing ${filtered.size} of ${outfits.size} exact-size looks"
                                        } else {
                                            "Showing ${filtered.size} of ${outfits.size} saved looks"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    TextButton(
                                        onClick = {
                                            exactSizeOnly = false
                                            selectedFilter = "All"
                                            searchQuery = ""
                                        },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Text(stringResource(R.string.closet_clear_filters))
                                    }
                                }
                            }
                        }

                        item(key = "closet_analytics", span = { GridItemSpan(maxLineSpan) }) {
                            ClosetAnalyticsCard(
                                summary = analyticsSummary,
                                totalOutfits = outfits.size,
                                expanded = analyticsExpanded,
                                onToggleExpand = { analyticsExpanded = !analyticsExpanded },
                                useWideSplit = gridColumns >= 3
                            )
                        }

                        if (filtered.isEmpty()) {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    shape = MaterialTheme.shapes.large,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("closet_no_matches_card")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(20.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = if (exactSizeOnly && activeTokens.isEmpty() && selectedFilter == "All") {
                                                stringResource(
                                                    R.string.closet_no_matches_size,
                                                    activeProfile.formattedSizeSummary()
                                                )
                                            } else {
                                                "No bookmarked outfits match \"${searchQuery.trim().ifBlank { selectedFilter }}\"."
                                            },
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center
                                        )
                                        OutlinedButton(
                                            onClick = {
                                                exactSizeOnly = false
                                                selectedFilter = "All"
                                                searchQuery = ""
                                            },
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("closet_clear_filters_button")
                                        ) {
                                            Text(stringResource(R.string.closet_clear_filters))
                                        }
                                    }
                                }
                            }
                        } else {
                            items(filtered, key = { it.id }) { outfit ->
                                val priceBreakdown = remember(outfit, inventoryItems, activeProfile) {
                                    AtelierPlanningHelper.estimateForSavedOutfit(outfit, inventoryItems, activeProfile)
                                }
                                val currentCurrency = LocalAppCurrency.current.currentCurrency
                                val priceTag = (if (priceBreakdown.hasEstimatedPrices) "~" else "") +
                                    AtelierPlanningHelper.formatUsd(priceBreakdown.totalUsd, currentCurrency)
                                val cpwLabel = formatCostPerWear(priceBreakdown.totalUsd, outfit.wearCount, currentCurrency)
                                ClosetOutfitGridCard(
                                    outfit = outfit,
                                    estimatedPriceLabel = priceTag,
                                    costPerWearLabel = cpwLabel,
                                    onClick = { selectedOutfitForDetail = outfit },
                                    onToggleFavorite = {
                                        onToggleFavorite(outfit.id, !outfit.favorite)
                                    },
                                    onLogWear = { onLogOutfitWear(outfit.id) },
                                    onEditNotes = { editingOutfit = outfit },
                                    onDelete = { onDeleteOutfit(outfit.id) }
                                )
                            }
                        }
                    }
                }
            }
        }

        ScrollControlsDock(
            gridState = gridState,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }

    selectedOutfitForDetail?.let { detailOutfit ->
        // Keep detail dialog reactive if favorite/notes change in Firestore
        val liveOutfit = (savedOutfitsState as? DataUiState.Success)
            ?.data
            ?.firstOrNull { it.id == detailOutfit.id }
            ?: detailOutfit
        ClosetOutfitDetailDialog(
            outfit = liveOutfit,
            inventoryItems = inventoryItems,
            styleProfile = activeProfile,
            isInCapsule = liveOutfit.id in capsuleOutfitIds,
            onAddToShopping = { breakdown ->
                onAddToShopping(liveOutfit.title, breakdown)
            },
            onToggleCapsule = {
                onToggleCapsule(liveOutfit.id, liveOutfit.title)
            },
            onLogWear = {
                onLogOutfitWear(liveOutfit.id)
            },
            onAdjustWear = { nextCount ->
                onAdjustOutfitWear(liveOutfit.id, nextCount)
            },
            onTryOn = {
                selectedOutfitForDetail = null
                onTryOnOutfit(liveOutfit)
            },
            onDismiss = { selectedOutfitForDetail = null },
            onToggleFavorite = {
                onToggleFavorite(liveOutfit.id, !liveOutfit.favorite)
            },
            onShare = {
                onShareOutfit(liveOutfit.toShareableOutfit())
            },
            onEditNotes = {
                editingOutfit = liveOutfit
                selectedOutfitForDetail = null
            },
            onDelete = {
                onDeleteOutfit(liveOutfit.id)
                selectedOutfitForDetail = null
            }
        )
    }

    editingOutfit?.let { outfit ->
        EditClosetOutfitDialog(
            outfit = outfit,
            onDismiss = { editingOutfit = null },
            onSave = { newTitle, newNotes ->
                onUpdateOutfitNotes(outfit.id, newTitle, newNotes, outfit.favorite)
                editingOutfit = null
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ClosetOutfitGridCard(
    outfit: SavedOutfit,
    estimatedPriceLabel: String = "",
    costPerWearLabel: String? = null,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onLogWear: () -> Unit = {},
    onEditNotes: () -> Unit,
    onDelete: () -> Unit
) {
    val derivedTags = remember(outfit) { outfit.deriveStyleTags().take(2) }
    val designImageRes = remember(outfit) { OutfitDesignArtworkHelper.resolveOutfitImage(outfit) }
    val hoverState = rememberStudioCardHoverState(
        restElevation = 2.dp,
        hoveredElevation = 11.dp,
        hoveredScale = 1.016f,
        hoveredImageScale = 1.05f,
        hoveredLift = (-4).dp
    )

    Card(
        onClick = onClick,
        interactionSource = hoverState.interactionSource,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (hoverState.isHovered) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
            } else {
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
            }
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = hoverState.elevation,
            hoveredElevation = hoverState.elevation
        ),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .hoverable(hoverState.interactionSource)
            .graphicsLayer {
                scaleX = hoverState.scale
                scaleY = hoverState.scale
                translationY = hoverState.liftOffsetY.toPx()
            }
            .testTag("saved_outfit_card_${outfit.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Editorial Design Artwork Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(134.dp)
                    .clip(MaterialTheme.shapes.large)
            ) {
                Image(
                    painter = painterResource(id = designImageRes),
                    contentDescription = "${outfit.title} — ${stringResource(R.string.cd_outfit_design_preview)}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = hoverState.imageScale
                            scaleY = hoverState.imageScale
                        }
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(EditorialScrimTop, EditorialScrimBottom)
                            )
                        )
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                ) {
                    Surface(
                        color = Color.Black.copy(alpha = 0.42f),
                        shape = CircleShape,
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text(
                            text = outfit.audience,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .minimumInteractiveComponentSize()
                        .testTag("favorite_outfit_${outfit.id}")
                ) {
                    Icon(
                        imageVector = if (outfit.favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = stringResource(R.string.cd_favorite_toggle),
                        tint = if (outfit.favorite) Color(0xFFFFD6DF) else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Row(
                    modifier = Modifier.align(Alignment.BottomStart),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.92f),
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = outfit.occasion,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.94f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (estimatedPriceLabel.isNotBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                        shape = CircleShape,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    ) {
                        Text(
                            text = estimatedPriceLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }
                }
            }

            // Card Body
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = outfit.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    minLines = 2
                )

                if (derivedTags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        derivedTags.forEach { tag ->
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                                shape = CircleShape
                            ) {
                                Text(
                                    text = "#${tag.lowercase()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Checkroom,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${outfit.matchedPieces.size} pieces",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                val primaryBoutique = outfit.boutiqueSources.firstOrNull() ?: "Local Atelier"
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Storefront,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = primaryBoutique,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                val wearLabel = when {
                    outfit.wearCount == 0 -> null
                    costPerWearLabel != null -> "Worn ${outfit.wearCount}× • $costPerWearLabel"
                    else -> "Worn ${outfit.wearCount}×"
                }
                if (wearLabel != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = CircleShape,
                        modifier = Modifier.testTag("outfit_wear_pill_${outfit.id}")
                    ) {
                        Text(
                            text = wearLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                // Quick Actions Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = onLogWear,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("log_wear_button_${outfit.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Repeat,
                            contentDescription = stringResource(R.string.wear_log_cta),
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = stringResource(R.string.wear_log_cta),
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onEditNotes,
                            modifier = Modifier.testTag("edit_outfit_${outfit.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit styling note",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier.testTag("delete_outfit_${outfit.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.DeleteOutline,
                                contentDescription = stringResource(R.string.cd_delete_item),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExactSizeFilterToggleBar(
    checked: Boolean,
    matchCount: Int,
    totalCount: Int,
    sizeSummary: String,
    onToggle: () -> Unit
) {
    val containerColor by animateColorAsState(
        targetValue = if (checked) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        label = "exactSizeContainer"
    )
    val borderColor by animateColorAsState(
        targetValue = if (checked) {
            MaterialTheme.colorScheme.secondary
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
        label = "exactSizeBorder"
    )

    Surface(
        onClick = onToggle,
        color = containerColor,
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(if (checked) 1.5.dp else 1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .semantics {
                stateDescription = if (checked) "Exact size filter on" else "Exact size filter off"
            }
            .testTag("closet_exact_size_toggle")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                color = if (checked) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.secondaryContainer
                },
                shape = CircleShape,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Straighten,
                        contentDescription = null,
                        tint = if (checked) {
                            MaterialTheme.colorScheme.onSecondary
                        } else {
                            MaterialTheme.colorScheme.onSecondaryContainer
                        },
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.closet_exact_size_title),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = if (checked) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        shape = CircleShape
                    ) {
                        Text(
                            text = stringResource(R.string.closet_exact_size_count, matchCount, totalCount),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = if (checked) {
                                MaterialTheme.colorScheme.onSecondary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                .testTag("closet_exact_size_count")
                        )
                    }
                }
                Text(
                    text = stringResource(
                        if (checked) R.string.closet_exact_size_on_hint else R.string.closet_exact_size_off_hint,
                        sizeSummary
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (checked) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Switch(
                checked = checked,
                onCheckedChange = { onToggle() },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.onSecondary,
                    checkedTrackColor = MaterialTheme.colorScheme.secondary
                ),
                modifier = Modifier.testTag("closet_exact_size_switch")
            )
        }
    }
}

@Composable
private fun ClosetAnalyticsCard(
    summary: ClosetAnalyticsSummary,
    totalOutfits: Int,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    useWideSplit: Boolean
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("closet_analytics_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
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
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.PieChart,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = stringResource(R.string.closet_analytics_title),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        val leadText = buildString {
                            append("$totalOutfits look${if (totalOutfits == 1) "" else "s"}")
                            summary.topColor?.let { append(" • Top color: $it") }
                        }
                        Text(
                            text = leadText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(
                    onClick = onToggleExpand,
                    modifier = Modifier.testTag("closet_analytics_toggle")
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (expanded) "Collapse wardrobe charts" else "Expand wardrobe charts",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                if (useWideSplit) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        ColorDistributionChartSection(
                            entries = summary.colorDistribution,
                            modifier = Modifier.weight(1f)
                        )
                        FavoriteBoutiqueBreakdownSection(
                            entries = summary.boutiqueBreakdown,
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ColorDistributionChartSection(
                            entries = summary.colorDistribution,
                            modifier = Modifier.fillMaxWidth()
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                        FavoriteBoutiqueBreakdownSection(
                            entries = summary.boutiqueBreakdown,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ColorDistributionChartSection(
    entries: List<ColorDistributionEntry>,
    modifier: Modifier = Modifier
) {
    val fallbackColor = MaterialTheme.colorScheme.primary
    val topEntries = entries.take(6)
    val totalCount = topEntries.sumOf { it.count }.coerceAtLeast(1)

    Column(
        modifier = modifier.testTag("closet_color_distribution_chart"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = stringResource(R.string.closet_analytics_colors_title),
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.size(116.dp),
                contentAlignment = Alignment.Center
            ) {
                val trackBg = MaterialTheme.colorScheme.surfaceVariant
                Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                    val strokeWidth = 18.dp.toPx()
                    val diameter = size.minDimension - strokeWidth
                    val topLeft = Offset(
                        (size.width - diameter) / 2f,
                        (size.height - diameter) / 2f
                    )
                    val arcSize = Size(diameter, diameter)

                    drawArc(
                        color = trackBg,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = strokeWidth)
                    )

                    var startAngle = -90f
                    val gapDegrees = if (topEntries.size > 1) 4f else 0f
                    topEntries.forEach { entry ->
                        val rawSweep = (entry.count.toFloat() / totalCount.toFloat()) * 360f
                        val sweep = (rawSweep - gapDegrees).coerceAtLeast(3f)
                        val sliceColor = atelierSwatchColor(entry.colorName, fallbackColor)
                        drawArc(
                            color = sliceColor,
                            startAngle = startAngle,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                        )
                        startAngle += rawSweep
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${entries.size}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (entries.size == 1) "tone" else "tones",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                topEntries.forEach { entry ->
                    val swatch = atelierSwatchColor(entry.colorName, fallbackColor)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(swatch)
                                    .border(
                                        0.75.dp,
                                        MaterialTheme.colorScheme.outline.copy(alpha = 0.55f),
                                        CircleShape
                                    )
                            )
                            Text(
                                text = entry.colorName,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "${entry.percentage}%",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoriteBoutiqueBreakdownSection(
    entries: List<BoutiqueBreakdownEntry>,
    modifier: Modifier = Modifier
) {
    val topBoutiques = entries.take(5)
    val maxTotal = topBoutiques.maxOfOrNull { it.totalCount }?.coerceAtLeast(1) ?: 1

    Column(
        modifier = modifier.testTag("closet_boutique_breakdown_chart"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.closet_analytics_boutiques_title),
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                LegendChip(
                    color = MaterialTheme.colorScheme.primary,
                    label = stringResource(R.string.closet_analytics_legend_fav)
                )
                LegendChip(
                    color = MaterialTheme.colorScheme.secondary,
                    label = stringResource(R.string.closet_analytics_legend_saved)
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            topBoutiques.forEach { entry ->
                val favFraction by animateFloatAsState(
                    targetValue = entry.favoriteCount.toFloat() / maxTotal.toFloat(),
                    animationSpec = tween(durationMillis = 350),
                    label = "boutiqueFav_${entry.boutiqueName}"
                )
                val otherFraction by animateFloatAsState(
                    targetValue = entry.otherCount.toFloat() / maxTotal.toFloat(),
                    animationSpec = tween(durationMillis = 350),
                    label = "boutiqueOther_${entry.boutiqueName}"
                )

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = entry.boutiqueName,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${entry.favoriteCount} pinned • ${entry.totalCount} total",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        if (favFraction > 0f) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(favFraction.coerceIn(0f, 1f))
                                    .fillMaxHeight()
                                    .background(MaterialTheme.colorScheme.primary)
                            )
                        }
                        if (otherFraction > 0f) {
                            val remainingFrac = (otherFraction / (1f - favFraction).coerceAtLeast(0.01f))
                                .coerceIn(0f, 1f)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(remainingFrac)
                                    .fillMaxHeight()
                                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.72f))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendChip(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


