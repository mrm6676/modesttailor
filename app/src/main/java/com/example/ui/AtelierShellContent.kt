package com.example.ui

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.ai.TryOnMode
import com.example.data.ai.TryOnTarget
import com.example.data.ai.VirtualTryOnService
import com.example.data.ai.toTryOnTarget
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.FeedbackVote
import com.example.data.model.InventoryItem
import com.example.data.model.SavedOutfit
import com.example.data.model.SavedTryOnLook
import com.example.data.model.StyleProfile
import com.example.ui.components.ShoppingBagFloatingPill
import com.example.ui.components.ShoppingBagSheet
import com.example.ui.screens.BoutiqueInventoryScreen
import com.example.ui.screens.ClosetSubTab
import com.example.ui.screens.ModestyProfileScreen
import com.example.ui.screens.MyClosetScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.StylistStudioScreen
import com.example.ui.screens.VirtualTryOnSheet
import com.example.ui.viewmodel.DailyEditUiState
import com.example.ui.viewmodel.DataUiState
import com.example.ui.viewmodel.GarmentScanUiState
import com.example.ui.viewmodel.StylistUiState
import com.example.ui.viewmodel.VirtualTryOnViewModel
import com.example.util.AtelierPlannerState
import com.example.util.BoutiquePromoState
import com.example.util.BoutiqueReservation
import com.example.util.ExactSizeStockAlertState
import com.example.util.OutfitDesignArtworkHelper
import com.example.util.OutfitShareHelper
import com.example.util.PlannerActions
import com.example.util.ReservationActions
import com.example.util.ShoppingBagActions
import com.example.util.ShoppingBagState
import com.example.util.toTryOnTarget
import kotlinx.coroutines.launch

internal enum class AtelierDestination(
    val routeId: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    STYLIST(
        routeId = "stylist_studio",
        labelRes = R.string.nav_atelier,
        selectedIcon = Icons.Filled.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome
    ),
    INVENTORY(
        routeId = "boutique_inventory",
        labelRes = R.string.nav_boutique,
        selectedIcon = Icons.Filled.Checkroom,
        unselectedIcon = Icons.Outlined.Checkroom
    ),
    LOOKBOOK(
        routeId = "saved_lookbook",
        labelRes = R.string.nav_lookbook,
        selectedIcon = Icons.Filled.Bookmarks,
        unselectedIcon = Icons.Outlined.Bookmarks
    ),
    PLANNER(
        routeId = "wardrobe_planner",
        labelRes = R.string.nav_planner,
        selectedIcon = Icons.Filled.ShoppingBag,
        unselectedIcon = Icons.Outlined.ShoppingBag
    ),
    PROFILE(
        routeId = "modesty_profile",
        labelRes = R.string.nav_profile,
        selectedIcon = Icons.Filled.VerifiedUser,
        unselectedIcon = Icons.Outlined.VerifiedUser
    )
}

@Composable
internal fun AtelierShellContent(
    isAuthenticated: Boolean,
    userEmail: String?,
    profileState: DataUiState<StyleProfile>,
    inventoryState: DataUiState<List<InventoryItem>>,
    savedOutfitsState: DataUiState<List<SavedOutfit>>,
    tryOnLooksState: DataUiState<List<SavedTryOnLook>> = DataUiState.Success(emptyList()),
    dailyEditState: DailyEditUiState,
    stylistState: StylistUiState,
    garmentScanState: GarmentScanUiState,
    savedLookTitles: Set<String>,
    savingOutfitTitles: Set<String>,
    dailyFeedbackVotes: Map<String, FeedbackVote>,
    submittingFeedbackTitles: Set<String>,
    savedOutfitsCount: Int,
    tryOnLooksCount: Int = 0,
    sizeMatchAlertState: ExactSizeStockAlertState = ExactSizeStockAlertState(),
    plannerState: AtelierPlannerState = AtelierPlannerState(),
    plannerActions: PlannerActions = PlannerActions(),
    shoppingBagState: ShoppingBagState = ShoppingBagState(),
    shoppingBagActions: ShoppingBagActions = ShoppingBagActions(),
    bagSynced: Boolean = false,
    reservations: List<BoutiqueReservation> = emptyList(),
    reservationActions: ReservationActions = ReservationActions(),
    reservationsSynced: Boolean = false,
    promoState: BoutiquePromoState = BoutiquePromoState(),
    onUpdatePromoState: (BoutiquePromoState) -> Unit = {},
    onResetPromosToDefaults: () -> Unit = {},
    plannerSynced: Boolean = false,
    statusMessage: String?,
    isSavingProfile: Boolean,
    incomingDeepLinkUri: Uri?,
    onConsumeDeepLink: () -> Unit,
    onDismissStatusMessage: () -> Unit,
    onAcknowledgeSizeMatchAlerts: () -> Unit = {},
    onRefreshDailyEdit: () -> Unit,
    onGenerateOutfits: (occasion: String, season: String, customNote: String) -> Unit,
    onSaveOutfit: (AiCuratedOutfit) -> Unit,
    onDailyOutfitFeedback: (AiCuratedOutfit, FeedbackVote, String) -> Unit,
    onSeedStarterInventory: () -> Unit,
    onAddInventoryItem: (InventoryItem) -> Unit,
    onToggleInventoryStock: (itemId: String, inStock: Boolean) -> Unit,
    onToggleInventoryWishlist: (itemId: String, wishlist: Boolean) -> Unit = { _, _ -> },
    onUpdateInventoryItem: (InventoryItem) -> Unit = {},
    onDeleteInventoryItem: (itemId: String) -> Unit,
    onSaveTryOnLook: (TryOnTarget, TryOnMode, Bitmap, String, (Boolean) -> Unit) -> Unit = { _, _, _, _, cb -> cb(false) },
    onDeleteTryOnLook: (lookId: String) -> Unit = {},
    onAnalyzeGarmentBitmap: (Bitmap) -> Unit,
    onClearGarmentScan: () -> Unit,
    onToggleOutfitFavorite: (outfitId: String, favorite: Boolean) -> Unit,
    onUpdateSavedOutfitNotes: (outfitId: String, title: String, stylingNotes: String, favorite: Boolean) -> Unit,
    onDeleteSavedOutfit: (outfitId: String) -> Unit,
    onLogOutfitWear: (outfitId: String) -> Unit = {},
    onAdjustOutfitWear: (outfitId: String, nextCount: Int) -> Unit = { _, _ -> },
    onSaveProfile: (StyleProfile, onSaved: () -> Unit) -> Unit,
    onSignInClick: () -> Unit,
    onSignOutClick: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var currentTab by rememberSaveable { mutableStateOf(AtelierDestination.STYLIST) }
    var closetInitialTab by rememberSaveable { mutableStateOf(ClosetSubTab.OUTFITS) }
    var showShoppingBagSheet by rememberSaveable { mutableStateOf(false) }
    var sharingOutfitTitle by remember { mutableStateOf<String?>(null) }
    var isSharingTryOn by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val tryOnViewModel: VirtualTryOnViewModel = viewModel(factory = VirtualTryOnViewModel.provideFactory())
    val tryOnState by tryOnViewModel.uiState.collectAsStateWithLifecycle()
    val activeProfile = (profileState as? DataUiState.Success)?.data

    val sharedDeepLinkOutfit = remember(incomingDeepLinkUri) {
        OutfitShareHelper.parseOutfitDeepLink(incomingDeepLinkUri)
    }

    val shareOutfit: (AiCuratedOutfit) -> Unit = { outfit ->
        if (sharingOutfitTitle == null) {
            scope.launch {
                sharingOutfitTitle = outfit.title
                try {
                    val chooserIntent = OutfitShareHelper.createShareIntent(context, outfit)
                    if (context !is Activity) {
                        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    context.startActivity(chooserIntent)
                } catch (e: Exception) {
                    snackbarHostState.showSnackbar(
                        "Unable to open share sheet: ${e.message ?: "unknown error"}"
                    )
                } finally {
                    sharingOutfitTitle = null
                }
            }
        }
    }

    val shareTryOnResult: (Bitmap, String) -> Unit = { bitmap, targetTitle ->
        if (!isSharingTryOn) {
            scope.launch {
                isSharingTryOn = true
                try {
                    val chooserIntent = VirtualTryOnService.createTryOnShareIntent(
                        context = context,
                        bitmap = bitmap,
                        targetTitle = targetTitle
                    )
                    if (context !is Activity) {
                        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    context.startActivity(chooserIntent)
                } catch (e: Exception) {
                    snackbarHostState.showSnackbar(
                        "Unable to share try-on image: ${e.message ?: "unknown error"}"
                    )
                } finally {
                    isSharingTryOn = false
                }
            }
        }
    }

    // Mandatory BackHandler for secondary tabs when custom state switching is used
    BackHandler(enabled = currentTab != AtelierDestination.STYLIST) {
        currentTab = AtelierDestination.STYLIST
    }

    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (!msg.isNullOrBlank()) {
            val isClosetSave = msg.contains("to your Closet")
            val isGallerySave = msg.contains("to your Try-On Gallery")
            val isPlannerAdd = msg.contains("to Shopping List") || msg.contains("to Travel Capsule") || msg.contains("in Planner")
            val isBagAdd = msg.contains("in Shopping Bag") || msg.contains("to Shopping Bag")
            val actionLabel = when {
                isGallerySave -> "View Gallery"
                isClosetSave -> "My Closet"
                isBagAdd -> "View Bag"
                isPlannerAdd -> "Planner"
                else -> null
            }
            val result = snackbarHostState.showSnackbar(
                message = msg,
                actionLabel = actionLabel,
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) {
                when {
                    isGallerySave -> {
                        closetInitialTab = ClosetSubTab.TRY_ON_GALLERY
                        currentTab = AtelierDestination.LOOKBOOK
                    }
                    isClosetSave -> {
                        closetInitialTab = ClosetSubTab.OUTFITS
                        currentTab = AtelierDestination.LOOKBOOK
                    }
                    isBagAdd -> showShoppingBagSheet = true
                    isPlannerAdd -> currentTab = AtelierDestination.PLANNER
                }
            }
            onDismissStatusMessage()
        }
    }

    val currentDistrict = (profileState as? DataUiState.Success)?.data?.cityOrArea ?: "Oakbrook"

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AtelierDestination.entries.forEach { dest ->
                            val selected = currentTab == dest
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = dest },
                                icon = {
                                    ClosetBadgeIcon(
                                        dest = dest,
                                        selected = selected,
                                        savedOutfitsCount = savedOutfitsCount + tryOnLooksCount,
                                        newExactSizeStockCount = sizeMatchAlertState.unreadCount,
                                        pendingShoppingCount = plannerState.shoppingList.count { !it.purchased }
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag("nav_${dest.routeId}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AtelierDestination.entries.forEach { dest ->
                            val selected = currentTab == dest
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = dest },
                                icon = {
                                    ClosetBadgeIcon(
                                        dest = dest,
                                        selected = selected,
                                        savedOutfitsCount = savedOutfitsCount + tryOnLooksCount,
                                        newExactSizeStockCount = sizeMatchAlertState.unreadCount,
                                        pendingShoppingCount = plannerState.shoppingList.count { !it.purchased }
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag("rail_${dest.routeId}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when (currentTab) {
                        AtelierDestination.STYLIST -> StylistStudioScreen(
                            profileState = profileState,
                            inventoryState = inventoryState,
                            dailyEditState = dailyEditState,
                            stylistState = stylistState,
                            savedLookTitles = savedLookTitles,
                            savingOutfitTitles = savingOutfitTitles,
                            sharingOutfitTitle = sharingOutfitTitle,
                            dailyFeedbackVotes = dailyFeedbackVotes,
                            submittingFeedbackTitles = submittingFeedbackTitles,
                            savedOutfitsCount = savedOutfitsCount,
                            sizeMatchAlertState = sizeMatchAlertState,
                            isAuthenticated = isAuthenticated,
                            onSignInClick = onSignInClick,
                            onRefreshDailyEdit = onRefreshDailyEdit,
                            onGenerateOutfits = onGenerateOutfits,
                            onSaveOutfit = onSaveOutfit,
                            onShareOutfit = shareOutfit,
                            onDailyOutfitFeedback = onDailyOutfitFeedback,
                            onAcknowledgeSizeMatchAlerts = onAcknowledgeSizeMatchAlerts,
                            onSeedStarterInventory = onSeedStarterInventory,
                            onAddToShopping = plannerActions.onAddShoppingFromOutfit,
                            onTryOnOutfit = { outfit -> tryOnViewModel.openTryOn(outfit.toTryOnTarget()) },
                            onNavigateToProfile = { currentTab = AtelierDestination.PROFILE },
                            onNavigateToInventory = { currentTab = AtelierDestination.INVENTORY },
                            onNavigateToCloset = { currentTab = AtelierDestination.LOOKBOOK },
                            externalPromoState = promoState,
                            onUpdatePromoState = onUpdatePromoState,
                            onResetPromosToDefaults = onResetPromosToDefaults,
                            onApplyPromoInPlanner = { code ->
                                plannerActions.onApplyPromoCode(code)
                                currentTab = AtelierDestination.PLANNER
                            }
                        )

                        AtelierDestination.INVENTORY -> BoutiqueInventoryScreen(
                            inventoryState = inventoryState,
                            garmentScanState = garmentScanState,
                            defaultDistrict = currentDistrict,
                            styleProfile = activeProfile ?: StyleProfile(),
                            sizeMatchAlertState = sizeMatchAlertState,
                            bagItemCount = shoppingBagState.totalQuantity,
                            bagQuantitiesByItemId = shoppingBagState.items
                                .filter { it.inventoryItemId.isNotBlank() }
                                .associate { it.inventoryItemId to it.quantity },
                            onOpenBag = { showShoppingBagSheet = true },
                            onAddToBag = shoppingBagActions.onAddFromInventory,
                            onAcknowledgeSizeMatchAlerts = onAcknowledgeSizeMatchAlerts,
                            onAddItem = onAddInventoryItem,
                            onToggleStock = onToggleInventoryStock,
                            onToggleWishlist = onToggleInventoryWishlist,
                            onUpdateItem = onUpdateInventoryItem,
                            onDeleteItem = onDeleteInventoryItem,
                            onSeedStarterInventory = onSeedStarterInventory,
                            onAnalyzeGarmentBitmap = onAnalyzeGarmentBitmap,
                            onClearGarmentScan = onClearGarmentScan,
                            onTryOnItem = { item -> tryOnViewModel.openTryOn(item.toTryOnTarget()) }
                        )

                        AtelierDestination.LOOKBOOK -> MyClosetScreen(
                            savedOutfitsState = savedOutfitsState,
                            tryOnLooksState = tryOnLooksState,
                            styleProfile = activeProfile,
                            inventoryItems = (inventoryState as? DataUiState.Success)?.data.orEmpty(),
                            capsuleOutfitIds = plannerState.capsule.includedOutfitIds,
                            isAuthenticated = isAuthenticated,
                            initialTab = closetInitialTab,
                            onSignInClick = onSignInClick,
                            onToggleFavorite = onToggleOutfitFavorite,
                            onUpdateOutfitNotes = onUpdateSavedOutfitNotes,
                            onDeleteOutfit = onDeleteSavedOutfit,
                            onLogOutfitWear = onLogOutfitWear,
                            onAdjustOutfitWear = onAdjustOutfitWear,
                            onShareOutfit = shareOutfit,
                            onAddToShopping = plannerActions.onAddShoppingFromOutfit,
                            onToggleCapsule = plannerActions.onToggleOutfitInCapsule,
                            onTryOnOutfit = { outfit -> tryOnViewModel.openTryOn(outfit.toTryOnTarget()) },
                            onDeleteTryOnLook = onDeleteTryOnLook,
                            onShareTryOnLook = shareTryOnResult,
                            onTryAgainSavedLook = { look -> tryOnViewModel.openTryOn(look.toTryOnTarget()) },
                            onNavigateToStylist = { currentTab = AtelierDestination.STYLIST }
                        )

                        AtelierDestination.PLANNER -> PlannerScreen(
                            plannerState = plannerState,
                            savedOutfits = (savedOutfitsState as? DataUiState.Success)?.data.orEmpty(),
                            plannerActions = plannerActions,
                            availablePromos = promoState.promos,
                            isAuthenticated = isAuthenticated,
                            isSyncedToCloud = plannerSynced,
                            onNavigateToCloset = { currentTab = AtelierDestination.LOOKBOOK }
                        )

                        AtelierDestination.PROFILE -> ModestyProfileScreen(
                            profileState = profileState,
                            userEmail = userEmail,
                            inStockInventory = (inventoryState as? DataUiState.Success)
                                ?.data
                                ?.filter { it.inStock }
                                .orEmpty(),
                            isSavingProfile = isSavingProfile,
                            isAuthenticated = isAuthenticated,
                            onSignInClick = onSignInClick,
                            onSaveProfile = onSaveProfile,
                            onNavigateToStylist = { currentTab = AtelierDestination.STYLIST },
                            onSignOut = onSignOutClick
                        )
                    }

                    // Global quick-access Shopping Bag pill whenever items are in the bag
                    ShoppingBagFloatingPill(
                        itemCount = shoppingBagState.totalQuantity,
                        netTotalUsd = shoppingBagState.netTotalUsd(promoState.promos),
                        onClick = { showShoppingBagSheet = true },
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(start = 16.dp, bottom = 16.dp)
                    )
                }
            }
        }

        if (showShoppingBagSheet) {
            ShoppingBagSheet(
                bagState = shoppingBagState,
                availablePromos = promoState.promos,
                reservations = reservations,
                reservationActions = reservationActions,
                isAuthenticated = isAuthenticated,
                isSyncedToCloud = bagSynced,
                reservationsSynced = reservationsSynced,
                actions = shoppingBagActions.copy(
                    onMoveToPlanner = {
                        shoppingBagActions.onMoveToPlanner()
                        currentTab = AtelierDestination.PLANNER
                    }
                ),
                onShareSummary = { summaryText ->
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Modest Tailor Boutique Bag")
                        putExtra(Intent.EXTRA_TEXT, summaryText)
                    }
                    val chooser = Intent.createChooser(sendIntent, "Share Bag Summary")
                    if (context !is Activity) {
                        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    context.startActivity(chooser)
                },
                onBrowseBoutique = { currentTab = AtelierDestination.INVENTORY },
                onDismiss = { showShoppingBagSheet = false }
            )
        }

        if (sharedDeepLinkOutfit != null) {
            SharedModestLookDialog(
                outfit = sharedDeepLinkOutfit,
                alreadySaved = sharedDeepLinkOutfit.title.trim().take(120) in savedLookTitles,
                onSaveToCloset = {
                    if (sharedDeepLinkOutfit.title.trim().take(120) !in savedLookTitles) {
                        onSaveOutfit(sharedDeepLinkOutfit)
                    }
                    currentTab = AtelierDestination.LOOKBOOK
                    onConsumeDeepLink()
                },
                onDismiss = onConsumeDeepLink
            )
        }

        if (tryOnState.isSheetOpen && tryOnState.target != null) {
            VirtualTryOnSheet(
                state = tryOnState,
                styleProfile = activeProfile,
                isSharingResult = isSharingTryOn,
                onDismiss = tryOnViewModel::closeTryOn,
                onModeChange = tryOnViewModel::setMode,
                onUserPhotoSelected = tryOnViewModel::setUserPhoto,
                onGarmentPhotoSelected = tryOnViewModel::setGarmentReferencePhoto,
                onTweakNoteChange = tryOnViewModel::setCustomTweakNote,
                onApplyQuickTweak = tryOnViewModel::applyQuickTweak,
                onGenerate = { tryOnViewModel.generate(activeProfile) },
                onCancelGeneration = tryOnViewModel::cancelGeneration,
                onShareResult = shareTryOnResult,
                onSaveToGallery = { bitmap ->
                    val currentTarget = tryOnState.target ?: return@VirtualTryOnSheet
                    tryOnViewModel.setSavingToGallery(true)
                    onSaveTryOnLook(
                        currentTarget,
                        tryOnState.mode,
                        bitmap,
                        tryOnState.customTweakNote
                    ) { success ->
                        if (success) {
                            tryOnViewModel.markCurrentRenderSaved()
                        } else {
                            tryOnViewModel.setSavingToGallery(false)
                        }
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SharedModestLookDialog(
    outfit: AiCuratedOutfit,
    alreadySaved: Boolean,
    onSaveToCloset: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape
                ) {
                    Text(
                        text = "${outfit.audience} • ${outfit.occasion}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = outfit.title,
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Image(
                    painter = painterResource(id = OutfitDesignArtworkHelper.resolveOutfitImage(outfit)),
                    contentDescription = "${outfit.title} — ${stringResource(R.string.cd_outfit_design_preview)}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clip(MaterialTheme.shapes.medium)
                )

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = outfit.coverageVerification,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                if (outfit.matchedPieces.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        outfit.matchedPieces.forEach { piece ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = CircleShape
                            ) {
                                Text(
                                    text = piece,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                if (outfit.boutiqueSources.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Storefront,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = outfit.boutiqueSources.joinToString(" • "),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (outfit.stylingNotes.isNotBlank()) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    Text(
                        text = outfit.stylingNotes,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onSaveToCloset,
                modifier = Modifier.testTag("shared_look_save_button")
            ) {
                Icon(
                    imageVector = Icons.Default.BookmarkBorder,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (alreadySaved) "Open in My Closet" else "Save to Closet")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
private fun ClosetBadgeIcon(
    dest: AtelierDestination,
    selected: Boolean,
    savedOutfitsCount: Int,
    newExactSizeStockCount: Int = 0,
    pendingShoppingCount: Int = 0
) {
    val iconVector = if (selected) dest.selectedIcon else dest.unselectedIcon
    when {
        dest == AtelierDestination.INVENTORY && newExactSizeStockCount > 0 -> {
            BadgedBox(
                badge = {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                        modifier = Modifier.testTag("inventory_notification_badge")
                    ) {
                        Text(if (newExactSizeStockCount > 99) "99+" else newExactSizeStockCount.toString())
                    }
                }
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = "${stringResource(dest.labelRes)} — $newExactSizeStockCount ${stringResource(R.string.cd_stock_alert_bell)}"
                )
            }
        }

        dest == AtelierDestination.LOOKBOOK && savedOutfitsCount > 0 -> {
            BadgedBox(
                badge = {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ) {
                        Text(if (savedOutfitsCount > 99) "99+" else savedOutfitsCount.toString())
                    }
                }
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = stringResource(dest.labelRes)
                )
            }
        }

        dest == AtelierDestination.PLANNER && pendingShoppingCount > 0 -> {
            BadgedBox(
                badge = {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.testTag("planner_shopping_badge")
                    ) {
                        Text(if (pendingShoppingCount > 99) "99+" else pendingShoppingCount.toString())
                    }
                }
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = "${stringResource(dest.labelRes)} — $pendingShoppingCount items to buy"
                )
            }
        }

        else -> {
            Icon(
                imageVector = iconVector,
                contentDescription = stringResource(dest.labelRes)
            )
        }
    }
}
