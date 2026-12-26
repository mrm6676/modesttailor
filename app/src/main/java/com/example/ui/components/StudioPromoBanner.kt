package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.util.AtelierPlanningHelper
import com.example.util.BoutiquePromo
import com.example.util.BoutiquePromoDefaults
import com.example.util.BoutiquePromoState
import com.example.util.LocalAppCurrency
import com.example.util.PromoTone
import kotlinx.coroutines.delay

@Composable
fun StudioPromoBanner(
    promoState: BoutiquePromoState,
    autoRotate: Boolean = true,
    onCopyCode: (String) -> Unit = {},
    onApplyPromoInPlanner: ((String) -> Unit)? = null,
    onDismissBanner: () -> Unit,
    onRestoreBanner: () -> Unit,
    onOpenManager: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activePromos = promoState.activePromos
    val currentCurrency = LocalAppCurrency.current.currentCurrency
    val clipboardManager = LocalClipboardManager.current

    if (promoState.bannerDismissed || activePromos.isEmpty()) {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                onClick = if (promoState.bannerDismissed && activePromos.isNotEmpty()) {
                    onRestoreBanner
                } else {
                    onOpenManager
                },
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                shape = CircleShape,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("promo_banner_restore_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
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
                        text = if (activePromos.isNotEmpty()) {
                            stringResource(R.string.promo_restore_chip, activePromos.size)
                        } else {
                            stringResource(R.string.promo_add_offer_chip)
                        },
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
        return
    }

    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var isPaused by rememberSaveable { mutableStateOf(false) }
    var copiedCode by remember { mutableStateOf<String?>(null) }

    val safeIndex = currentIndex.coerceIn(0, activePromos.lastIndex)
    val currentPromo = activePromos[safeIndex]

    LaunchedEffect(activePromos.size, isPaused, autoRotate, safeIndex) {
        if (autoRotate && !isPaused && activePromos.size > 1) {
            delay(5500L)
            currentIndex = (safeIndex + 1) % activePromos.size
        }
    }

    LaunchedEffect(copiedCode) {
        if (copiedCode != null) {
            delay(2200L)
            copiedCode = null
        }
    }

    val (gradientStart, gradientEnd, contentColor, badgeBg, badgeFg) = when (currentPromo.tone) {
        PromoTone.ROSEWOOD -> PromoPalette(
            start = MaterialTheme.colorScheme.primary,
            end = MaterialTheme.colorScheme.primary.copy(alpha = 0.84f),
            content = MaterialTheme.colorScheme.onPrimary,
            badgeBg = MaterialTheme.colorScheme.tertiaryContainer,
            badgeFg = MaterialTheme.colorScheme.onTertiaryContainer
        )
        PromoTone.SAGE -> PromoPalette(
            start = MaterialTheme.colorScheme.secondary,
            end = MaterialTheme.colorScheme.secondary.copy(alpha = 0.86f),
            content = MaterialTheme.colorScheme.onSecondary,
            badgeBg = MaterialTheme.colorScheme.primaryContainer,
            badgeFg = MaterialTheme.colorScheme.onPrimaryContainer
        )
        PromoTone.BRASS -> PromoPalette(
            start = MaterialTheme.colorScheme.tertiaryContainer,
            end = MaterialTheme.colorScheme.secondaryContainer,
            content = MaterialTheme.colorScheme.onTertiaryContainer,
            badgeBg = MaterialTheme.colorScheme.primary,
            badgeFg = MaterialTheme.colorScheme.onPrimary
        )
    }

    Surface(
        shape = MaterialTheme.shapes.extraLarge,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
        shadowElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("studio_promo_banner")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(gradientStart, gradientEnd)))
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Top Row: Season tag + Discount badge + Utility icons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            color = badgeBg,
                            shape = CircleShape
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocalOffer,
                                    contentDescription = null,
                                    tint = badgeFg,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = currentPromo.discountLabel,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = badgeFg,
                                    maxLines = 1
                                )
                            }
                        }
                        Text(
                            text = currentPromo.seasonTag,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = contentColor.copy(alpha = 0.86f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (activePromos.size > 1) {
                            IconButton(
                                onClick = { isPaused = !isPaused },
                                modifier = Modifier.testTag("promo_banner_pause_button")
                            ) {
                                Icon(
                                    imageVector = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                    contentDescription = stringResource(
                                        if (isPaused) R.string.cd_promo_resume else R.string.cd_promo_pause
                                    ),
                                    tint = contentColor.copy(alpha = 0.9f),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        IconButton(
                            onClick = onOpenManager,
                            modifier = Modifier.testTag("promo_banner_manage_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = stringResource(R.string.cd_promo_manage),
                                tint = contentColor.copy(alpha = 0.9f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = onDismissBanner,
                            modifier = Modifier.testTag("promo_banner_dismiss_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.cd_promo_dismiss),
                                tint = contentColor.copy(alpha = 0.9f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Animated Offer Content
                AnimatedContent(
                    targetState = currentPromo,
                    transitionSpec = {
                        (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                            (slideOutHorizontally { -it / 4 } + fadeOut())
                    },
                    label = "promo_banner_slide"
                ) { promo ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = promo.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = contentColor,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("promo_banner_title")
                        )
                        val detailMeta = buildString {
                            append(promo.boutiqueName)
                            if (promo.minSpendUsd > 0.0) {
                                append(" • ")
                                append(
                                    stringResource(
                                        R.string.promo_min_spend,
                                        AtelierPlanningHelper.formatUsd(promo.minSpendUsd, currentCurrency)
                                    )
                                )
                            }
                            if (promo.expiryLabel.isNotBlank()) {
                                append(" • ")
                                append(promo.expiryLabel)
                            }
                        }
                        Text(
                            text = detailMeta,
                            style = MaterialTheme.typography.bodySmall,
                            color = contentColor.copy(alpha = 0.88f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Bottom Row: Copyable Code Chip + Carousel Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        val isCopied = copiedCode == currentPromo.code
                        Surface(
                            onClick = {
                                clipboardManager.setText(AnnotatedString(currentPromo.code))
                                copiedCode = currentPromo.code
                                onCopyCode(currentPromo.code)
                            },
                            color = contentColor.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, contentColor.copy(alpha = 0.45f)),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("promo_copy_code_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = currentPromo.code,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace
                                    ),
                                    color = contentColor,
                                    maxLines = 1
                                )
                                Icon(
                                    imageVector = if (isCopied) Icons.Default.Check else Icons.Default.ContentCopy,
                                    contentDescription = stringResource(R.string.cd_promo_copy_code),
                                    tint = contentColor,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = stringResource(if (isCopied) R.string.promo_code_copied else R.string.promo_copy_cta),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = contentColor,
                                    maxLines = 1
                                )
                            }
                        }
                        if (onApplyPromoInPlanner != null) {
                            Surface(
                                onClick = { onApplyPromoInPlanner(currentPromo.code) },
                                color = badgeBg,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("promo_apply_planner_button")
                            ) {
                                Text(
                                    text = stringResource(R.string.promo_apply_in_planner_cta),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = badgeFg,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    if (activePromos.size > 1) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            IconButton(
                                onClick = {
                                    currentIndex = if (safeIndex == 0) activePromos.lastIndex else safeIndex - 1
                                },
                                modifier = Modifier.testTag("promo_banner_prev_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                    contentDescription = stringResource(R.string.cd_promo_prev),
                                    tint = contentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                activePromos.forEachIndexed { idx, _ ->
                                    val selected = idx == safeIndex
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(
                                                if (selected) contentColor else contentColor.copy(alpha = 0.38f)
                                            )
                                            .size(width = if (selected) 16.dp else 6.dp, height = 6.dp)
                                            .clickable { currentIndex = idx }
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    currentIndex = (safeIndex + 1) % activePromos.size
                                },
                                modifier = Modifier.testTag("promo_banner_next_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = stringResource(R.string.cd_promo_next),
                                    tint = contentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private data class PromoPalette(
    val start: Color,
    val end: Color,
    val content: Color,
    val badgeBg: Color,
    val badgeFg: Color
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PromoManagerDialog(
    promoState: BoutiquePromoState,
    onAddPromo: (BoutiquePromo) -> Unit,
    onTogglePromoActive: (String) -> Unit,
    onDeletePromo: (String) -> Unit,
    onResetDefaults: () -> Unit,
    onDismiss: () -> Unit
) {
    var title by rememberSaveable { mutableStateOf("") }
    var boutique by rememberSaveable { mutableStateOf("") }
    var code by rememberSaveable { mutableStateOf("") }
    var discountLabel by rememberSaveable { mutableStateOf("") }
    var seasonTag by rememberSaveable { mutableStateOf("SEASONAL SALE") }
    var minSpendText by rememberSaveable { mutableStateOf("") }
    var showFormError by rememberSaveable { mutableStateOf(false) }

    val currentCurrency = LocalAppCurrency.current.currentCurrency

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("promo_manager_dialog"),
        icon = {
            Icon(
                imageVector = Icons.Default.LocalOffer,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = stringResource(R.string.promo_manager_title),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = stringResource(R.string.promo_manager_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Existing promos list
                promoState.promos.forEach { promo ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("promo_manage_item_${promo.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = promo.code,
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = FontFamily.Monospace
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = promo.discountLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Text(
                                    text = promo.title,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                val sub = buildString {
                                    append(promo.boutiqueName)
                                    if (promo.minSpendUsd > 0.0) {
                                        append(" • ")
                                        append(
                                            stringResource(
                                                R.string.promo_min_spend,
                                                AtelierPlanningHelper.formatUsd(promo.minSpendUsd, currentCurrency)
                                            )
                                        )
                                    }
                                }
                                Text(
                                    text = sub,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Switch(
                                checked = promo.active,
                                onCheckedChange = { onTogglePromoActive(promo.id) },
                                modifier = Modifier.testTag("promo_toggle_${promo.id}")
                            )
                            IconButton(
                                onClick = { onDeletePromo(promo.id) },
                                modifier = Modifier.testTag("promo_delete_${promo.id}")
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

                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                Text(
                    text = stringResource(R.string.promo_add_section_title),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it.take(80)
                        showFormError = false
                    },
                    label = { Text(stringResource(R.string.promo_field_title)) },
                    placeholder = { Text("Spring Silk Event") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("promo_input_title")
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = code,
                        onValueChange = {
                            code = it.uppercase().take(24)
                            showFormError = false
                        },
                        label = { Text(stringResource(R.string.promo_field_code)) },
                        placeholder = { Text("SPRING20") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_input_code")
                    )
                    OutlinedTextField(
                        value = discountLabel,
                        onValueChange = { discountLabel = it.take(24) },
                        label = { Text(stringResource(R.string.promo_field_discount)) },
                        placeholder = { Text("20% OFF") },
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_input_discount")
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = boutique,
                        onValueChange = { boutique = it.take(60) },
                        label = { Text(stringResource(R.string.form_boutique_name)) },
                        placeholder = { Text("Atelier Noor") },
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_input_boutique")
                    )
                    OutlinedTextField(
                        value = minSpendText,
                        onValueChange = { minSpendText = it },
                        label = { Text(stringResource(R.string.promo_field_min_spend)) },
                        placeholder = { Text("100") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_input_min_spend")
                    )
                }

                if (showFormError) {
                    Text(
                        text = stringResource(R.string.promo_form_error),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Button(
                    onClick = {
                        if (title.isBlank() || code.isBlank()) {
                            showFormError = true
                            return@Button
                        }
                        val tones = PromoTone.entries
                        val nextTone = tones[promoState.promos.size % tones.size]
                        onAddPromo(
                            BoutiquePromoDefaults.createCustomPromo(
                                title = title,
                                boutiqueName = boutique,
                                code = code,
                                discountLabel = discountLabel.ifBlank { "SALE" },
                                seasonTag = seasonTag,
                                minSpendUsd = minSpendText.toDoubleOrNull() ?: 0.0,
                                tone = nextTone
                            )
                        )
                        title = ""
                        boutique = ""
                        code = ""
                        discountLabel = ""
                        minSpendText = ""
                        showFormError = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("promo_add_submit_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.promo_add_cta))
                }

                OutlinedButton(
                    onClick = onResetDefaults,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("promo_reset_defaults_button")
                ) {
                    Text(stringResource(R.string.promo_reset_defaults))
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("promo_manager_close_button")
            ) {
                Text(stringResource(R.string.action_done))
            }
        }
    )
}
