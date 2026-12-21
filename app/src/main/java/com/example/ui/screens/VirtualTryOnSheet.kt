package com.example.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ai.TryOnMode
import com.example.data.ai.TryOnTarget
import com.example.data.model.StyleProfile
import com.example.ui.viewmodel.TryOnRenderState
import com.example.ui.viewmodel.VirtualTryOnSessionState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val QUICK_TWEAK_CHIPS = listOf(
    "Add ivory chiffon hijab",
    "Layer longline trench",
    "Switch to neutral flats",
    "Relaxed looser drape"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun VirtualTryOnSheet(
    state: VirtualTryOnSessionState,
    styleProfile: StyleProfile?,
    isSharingResult: Boolean = false,
    onDismiss: () -> Unit,
    onModeChange: (TryOnMode) -> Unit,
    onUserPhotoSelected: (Bitmap?) -> Unit,
    onGarmentPhotoSelected: (Bitmap?) -> Unit,
    onTweakNoteChange: (String) -> Unit,
    onApplyQuickTweak: (String) -> Unit,
    onGenerate: () -> Unit,
    onCancelGeneration: () -> Unit,
    onShareResult: (Bitmap, String) -> Unit,
    onSaveToGallery: (Bitmap) -> Unit = {}
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier.testTag("virtual_try_on_sheet")
    ) {
        VirtualTryOnSheetContent(
            state = state,
            styleProfile = styleProfile,
            isSharingResult = isSharingResult,
            onDismiss = onDismiss,
            onModeChange = onModeChange,
            onUserPhotoSelected = onUserPhotoSelected,
            onGarmentPhotoSelected = onGarmentPhotoSelected,
            onTweakNoteChange = onTweakNoteChange,
            onApplyQuickTweak = onApplyQuickTweak,
            onGenerate = onGenerate,
            onCancelGeneration = onCancelGeneration,
            onShareResult = onShareResult,
            onSaveToGallery = onSaveToGallery
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun VirtualTryOnSheetContent(
    state: VirtualTryOnSessionState,
    styleProfile: StyleProfile?,
    isSharingResult: Boolean = false,
    onDismiss: () -> Unit,
    onModeChange: (TryOnMode) -> Unit,
    onUserPhotoSelected: (Bitmap?) -> Unit,
    onGarmentPhotoSelected: (Bitmap?) -> Unit,
    onTweakNoteChange: (String) -> Unit,
    onApplyQuickTweak: (String) -> Unit,
    onGenerate: () -> Unit,
    onCancelGeneration: () -> Unit,
    onShareResult: (Bitmap, String) -> Unit,
    onSaveToGallery: (Bitmap) -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showOriginalInResult by rememberSaveable(state.renderState is TryOnRenderState.Success) {
        mutableStateOf(false)
    }

    // Zero-permission Android Photo Picker (Play Policy compliant)
    val userPhotoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val decoded = decodeSampledBitmap(context, uri, maxEdge = 1280)
                if (decoded != null) {
                    onUserPhotoSelected(decoded)
                }
            }
        }
    }

    val garmentPhotoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val decoded = decodeSampledBitmap(context, uri, maxEdge = 1024)
                if (decoded != null) {
                    onGarmentPhotoSelected(decoded)
                }
            }
        }
    }

    val target = state.target ?: return

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Sheet Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.try_on_sheet_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${target.audience} • ${target.subtitle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("try_on_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.action_cancel)
                    )
                }
            }

            // Target Summary Card
            TryOnTargetSummaryCard(target = target, styleProfile = styleProfile)

            // Mode Toggle: My Photo vs Studio Preview
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = state.mode == TryOnMode.MY_PHOTO,
                    onClick = { onModeChange(TryOnMode.MY_PHOTO) },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("try_on_mode_my_photo")
                ) {
                    Text(stringResource(R.string.try_on_mode_my_photo), maxLines = 1)
                }
                SegmentedButton(
                    selected = state.mode == TryOnMode.STUDIO_MODEL,
                    onClick = { onModeChange(TryOnMode.STUDIO_MODEL) },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("try_on_mode_studio")
                ) {
                    Text(stringResource(R.string.try_on_mode_studio), maxLines = 1)
                }
            }

            // Result / Loading / Error Stage
            AnimatedContent(
                targetState = state.renderState,
                label = "try_on_render_stage"
            ) { renderState ->
                when (renderState) {
                    is TryOnRenderState.Loading -> {
                        TryOnLoadingShimmerCard(onCancel = onCancelGeneration)
                    }

                    is TryOnRenderState.Success -> {
                        TryOnSuccessCard(
                            renderState = renderState,
                            originalPhoto = state.userPhoto,
                            showOriginal = showOriginalInResult,
                            isSharing = isSharingResult,
                            isSavingToGallery = state.isSavingToGallery,
                            savedToGallery = state.savedCurrentRender,
                            onToggleOriginal = { showOriginalInResult = it },
                            onSaveToGallery = { onSaveToGallery(renderState.bitmap) },
                            onShare = { onShareResult(renderState.bitmap, renderState.targetTitle) },
                            onRegenerate = onGenerate
                        )
                    }

                    is TryOnRenderState.Error -> {
                        TryOnErrorCard(
                            message = renderState.message,
                            onRetry = onGenerate
                        )
                    }

                    is TryOnRenderState.Idle -> {
                        Spacer(modifier = Modifier.height(0.dp))
                    }
                }
            }

            // Photo Picker Section (My Photo mode) or Studio hint
            if (state.mode == TryOnMode.MY_PHOTO) {
                UserPhotoPickerCard(
                    userPhoto = state.userPhoto,
                    onPickPhoto = {
                        userPhotoPicker.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    onClearPhoto = { onUserPhotoSelected(null) }
                )
            } else {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("try_on_studio_mode_hint")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = stringResource(R.string.try_on_studio_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Optional Garment Reference Photo Picker
            GarmentReferencePickerRow(
                garmentPhoto = state.garmentReferencePhoto,
                onPickGarment = {
                    garmentPhotoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                onClearGarment = { onGarmentPhotoSelected(null) }
            )

            // Styling Tweak Input + Quick Chips
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.customTweakNote,
                    onValueChange = onTweakNoteChange,
                    label = { Text(stringResource(R.string.try_on_tweak_label)) },
                    placeholder = { Text(stringResource(R.string.try_on_tweak_hint)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("try_on_tweak_input")
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    QUICK_TWEAK_CHIPS.forEach { chip ->
                        SuggestionChip(
                            onClick = { onApplyQuickTweak(chip) },
                            label = {
                                Text(
                                    text = chip,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1
                                )
                            },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        )
                    }
                }
            }

            // Primary Generate CTA
            Button(
                onClick = onGenerate,
                enabled = state.canGenerate,
                shape = MaterialTheme.shapes.large,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("try_on_generate_button")
            ) {
                if (state.renderState is TryOnRenderState.Loading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.try_on_loading_title))
                } else {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(
                            if (state.renderState is TryOnRenderState.Success) {
                                R.string.try_on_regenerate_cta
                            } else {
                                R.string.try_on_generate_cta
                            }
                        )
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TryOnTargetSummaryCard(
    target: TryOnTarget,
    styleProfile: StyleProfile?
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("try_on_target_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Checkroom,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = target.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
            if (target.pieces.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    target.pieces.take(5).forEach { piece ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = CircleShape
                        ) {
                            Text(
                                text = piece,
                                style = MaterialTheme.typography.labelSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }
            val charterSummary = styleProfile?.let {
                "${it.necklineRule} • ${it.sleeveRule} • ${it.hemlineRule}"
            } ?: target.coverageSummary
            if (charterSummary.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = charterSummary,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun UserPhotoPickerCard(
    userPhoto: Bitmap?,
    onPickPhoto: () -> Unit,
    onClearPhoto: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("try_on_user_photo_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (userPhoto != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        bitmap = userPhoto.asImageBitmap(),
                        contentDescription = stringResource(R.string.cd_try_on_user_photo),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(MaterialTheme.shapes.medium)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Photo ready for fitting",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(
                                onClick = onPickPhoto,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("try_on_pick_photo_button")
                            ) {
                                Text(stringResource(R.string.try_on_replace_photo))
                            }
                            TextButton(
                                onClick = onClearPhoto,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("try_on_clear_photo_button")
                            ) {
                                Text(stringResource(R.string.try_on_clear_photo))
                            }
                        }
                    }
                }
            } else {
                OutlinedButton(
                    onClick = onPickPhoto,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("try_on_pick_photo_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.AddPhotoAlternate,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.try_on_pick_photo))
                }
            }

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(14.dp).padding(top = 2.dp)
                )
                Text(
                    text = stringResource(R.string.try_on_photo_privacy_note),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun GarmentReferencePickerRow(
    garmentPhoto: Bitmap?,
    onPickGarment: () -> Unit,
    onClearGarment: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (garmentPhoto != null) {
                Image(
                    bitmap = garmentPhoto.asImageBitmap(),
                    contentDescription = stringResource(R.string.try_on_pick_garment),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(MaterialTheme.shapes.small)
                )
                Text(
                    text = "Reference garment attached",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onClearGarment,
                    modifier = Modifier.testTag("try_on_clear_garment_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = stringResource(R.string.try_on_clear_photo),
                        modifier = Modifier.size(18.dp)
                    )
                }
            } else {
                Icon(
                    imageVector = Icons.Default.Checkroom,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.try_on_pick_garment),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                TextButton(
                    onClick = onPickGarment,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("try_on_pick_garment_button")
                ) {
                    Text("Attach")
                }
            }
        }
    }
}

@Composable
private fun TryOnLoadingShimmerCard(onCancel: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "try_on_shimmer")
    val pulse by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmer_alpha"
    )
    val base = MaterialTheme.colorScheme.surfaceVariant
    val highlight = MaterialTheme.colorScheme.primaryContainer.copy(alpha = pulse)

    Card(
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("try_on_loading_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(Brush.verticalGradient(listOf(base, highlight, base))),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                Text(
                    text = stringResource(R.string.try_on_loading_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.try_on_loading_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("try_on_cancel_button")
                ) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        }
    }
}

@Composable
private fun TryOnSuccessCard(
    renderState: TryOnRenderState.Success,
    originalPhoto: Bitmap?,
    showOriginal: Boolean,
    isSharing: Boolean,
    isSavingToGallery: Boolean,
    savedToGallery: Boolean,
    onToggleOriginal: (Boolean) -> Unit,
    onSaveToGallery: () -> Unit,
    onShare: () -> Unit,
    onRegenerate: () -> Unit
) {
    val canCompare = renderState.mode == TryOnMode.MY_PHOTO && originalPhoto != null
    val displayedBitmap = if (canCompare && showOriginal) originalPhoto!! else renderState.bitmap

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("try_on_result_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (canCompare) {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = !showOriginal,
                        onClick = { onToggleOriginal(false) },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("try_on_after_tab")
                    ) {
                        Text(stringResource(R.string.try_on_after_tab))
                    }
                    SegmentedButton(
                        selected = showOriginal,
                        onClick = { onToggleOriginal(true) },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("try_on_before_tab")
                    ) {
                        Text(stringResource(R.string.try_on_before_tab))
                    }
                }
            }

            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    bitmap = displayedBitmap.asImageBitmap(),
                    contentDescription = stringResource(R.string.cd_try_on_result_image),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 240.dp, max = 420.dp)
                        .clip(MaterialTheme.shapes.large)
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                )
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                    shape = CircleShape,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = if (canCompare && showOriginal) {
                            stringResource(R.string.try_on_before_tab)
                        } else {
                            stringResource(R.string.try_on_result_badge)
                        },
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Button(
                onClick = onSaveToGallery,
                enabled = !isSavingToGallery && !savedToGallery,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("try_on_save_gallery_button")
            ) {
                if (isSavingToGallery) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(16.dp)
                    )
                } else {
                    Icon(
                        imageVector = if (savedToGallery) Icons.Default.BookmarkAdded else Icons.Default.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(
                        if (savedToGallery) R.string.try_on_saved_gallery_cta else R.string.try_on_save_gallery_cta
                    )
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = onShare,
                    enabled = !isSharing,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("try_on_share_button")
                ) {
                    if (isSharing) {
                        CircularProgressIndicator(strokeWidth = 2.dp, modifier = Modifier.size(16.dp))
                    } else {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.try_on_share_cta))
                }
                OutlinedButton(
                    onClick = onRegenerate,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("try_on_regenerate_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.action_retry))
                }
            }
        }
    }
}

@Composable
private fun TryOnErrorCard(
    message: String,
    onRetry: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.errorContainer,
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("try_on_error_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ErrorOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = stringResource(R.string.try_on_error_title),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            OutlinedButton(
                onClick = onRetry,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("try_on_retry_button")
            ) {
                Text(stringResource(R.string.action_retry))
            }
        }
    }
}

private suspend fun decodeSampledBitmap(
    context: Context,
    uri: Uri,
    maxEdge: Int
): Bitmap? = withContext(Dispatchers.IO) {
    runCatching {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, bounds)
        }
        var sampleSize = 1
        while (bounds.outWidth / sampleSize > maxEdge * 2 || bounds.outHeight / sampleSize > maxEdge * 2) {
            sampleSize *= 2
        }
        val opts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
        context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, opts)
        }
    }.getOrNull()
}
