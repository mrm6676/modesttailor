package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.InventoryItem
import com.example.data.model.StyleProfile
import com.example.util.BoutiqueFitChartHelper
import com.example.util.FitChartFilter
import com.example.util.FitShareBucket

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BoutiqueFitChartCard(
    items: List<InventoryItem>,
    styleProfile: StyleProfile,
    activeFilter: FitChartFilter?,
    onToggleFilter: (FitChartFilter) -> Unit,
    onClearFilter: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (items.isEmpty()) return

    var expanded by rememberSaveable { mutableStateOf(false) }
    val summary = remember(items, styleProfile) {
        BoutiqueFitChartHelper.analyze(items, styleProfile)
    }
    val maxBucketTotal = remember(summary.sizeBuckets) {
        summary.sizeBuckets.maxOfOrNull { it.totalCount }?.coerceAtLeast(1) ?: 1
    }

    val fitColor = MaterialTheme.colorScheme.secondary
    val gapColor = MaterialTheme.colorScheme.tertiary
    val oosColor = MaterialTheme.colorScheme.outlineVariant

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        shape = MaterialTheme.shapes.large,
        modifier = modifier
            .fillMaxWidth()
            .testTag("inventory_fit_chart_card")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .testTag("fit_chart_toggle_button"),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f),
                        shape = CircleShape,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.BarChart,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = stringResource(R.string.fit_chart_title),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(
                                R.string.fit_chart_subtitle,
                                summary.fullFitCount,
                                summary.sizeGapCount
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = stringResource(
                        if (expanded) R.string.cd_collapse_fit_chart else R.string.cd_expand_fit_chart
                    ),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (activeFilter != null) {
                val activeLabel = when (activeFilter) {
                    is FitChartFilter.SizeBucket -> activeFilter.label
                    is FitChartFilter.ShareCategory -> activeFilter.label
                    is FitChartFilter.RuleGap -> activeFilter.label
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp)
                        .padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InputChip(
                        selected = true,
                        onClick = onClearFilter,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.FilterList,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                        },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.fit_chart_clear_filter_cd),
                                modifier = Modifier.size(15.dp)
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(R.string.fit_chart_active_filter, activeLabel),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("fit_chart_active_filter_chip")
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp)
                        .padding(bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

                    Text(
                        text = stringResource(R.string.fit_chart_tap_hint),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Share category filter pills
                    val fullFitLabel = stringResource(R.string.fit_chart_share_full_fit)
                    val gapLabel = stringResource(R.string.fit_chart_share_size_gap)
                    val otherLabel = stringResource(R.string.fit_chart_share_other_size)
                    val unavailLabel = stringResource(R.string.fit_chart_share_unavailable)
                    val shareItems = listOf(
                        Triple(FitShareBucket.FULL_FIT, fullFitLabel, summary.fullFitCount),
                        Triple(FitShareBucket.SIZE_GAP, gapLabel, summary.sizeGapCount),
                        Triple(FitShareBucket.OTHER_SIZE, otherLabel, summary.otherSizeCount),
                        Triple(FitShareBucket.UNAVAILABLE, unavailLabel, summary.unavailableCount)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        shareItems.forEach { (bucket, label, count) ->
                            val isSelected = activeFilter is FitChartFilter.ShareCategory && activeFilter.bucket == bucket
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    onToggleFilter(FitChartFilter.ShareCategory(bucket, label))
                                },
                                label = {
                                    Text(
                                        text = "$label ($count)",
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("fit_chart_share_${bucket.name.lowercase()}")
                            )
                        }
                    }

                    // Stacked horizontal bars per size bucket
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        summary.sizeBuckets.forEach { bucket ->
                            val isSelected = activeFilter is FitChartFilter.SizeBucket && activeFilter.key == bucket.key
                            val fitFraction = bucket.fitCount.toFloat() / maxBucketTotal.toFloat()
                            val gapFraction = bucket.gapCount.toFloat() / maxBucketTotal.toFloat()
                            val oosFraction = bucket.outOfStockCount.toFloat() / maxBucketTotal.toFloat()
                            val sizeFilterLabel = stringResource(R.string.fit_chart_size_filter_label, bucket.key)

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (isSelected) {
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                                        }
                                    )
                                    .clickable {
                                        onToggleFilter(
                                            FitChartFilter.SizeBucket(
                                                key = bucket.key,
                                                label = sizeFilterLabel
                                            )
                                        )
                                    }
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                                    .testTag("fit_chart_bar_${bucket.key.lowercase().replace(" ", "_")}"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = bucket.label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (bucket.isTarget || isSelected) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    color = if (bucket.isTarget) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    },
                                    maxLines = 1,
                                    modifier = Modifier.width(62.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(14.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
                                ) {
                                    Row(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
                                        if (fitFraction > 0f) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(fitFraction.coerceIn(0f, 1f))
                                                    .fillMaxHeight()
                                                    .background(fitColor)
                                            )
                                        }
                                        if (gapFraction > 0f) {
                                            val rem = (1f - fitFraction).coerceAtLeast(0.001f)
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth((gapFraction / rem).coerceIn(0f, 1f))
                                                    .fillMaxHeight()
                                                    .background(gapColor)
                                            )
                                        }
                                        if (oosFraction > 0f) {
                                            val rem = (1f - fitFraction - gapFraction).coerceAtLeast(0.001f)
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth((oosFraction / rem).coerceIn(0f, 1f))
                                                    .fillMaxHeight()
                                                    .background(oosColor)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = "${bucket.totalCount}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.width(22.dp)
                                )
                            }
                        }
                    }

                    // Legend
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ChartLegendDot(color = fitColor, label = stringResource(R.string.fit_chart_legend_fit))
                        ChartLegendDot(color = gapColor, label = stringResource(R.string.fit_chart_legend_gap))
                        ChartLegendDot(color = oosColor, label = stringResource(R.string.fit_chart_legend_oos))
                    }

                    // Charter rule gap links
                    Text(
                        text = stringResource(R.string.fit_chart_rules_title),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        summary.ruleChecks.forEach { rule ->
                            val gapCount = (rule.totalCount - rule.passCount).coerceAtLeast(0)
                            val ruleName = when (rule.ruleKey) {
                                "neckline" -> stringResource(R.string.fit_chart_rule_neckline)
                                "sleeves" -> stringResource(R.string.fit_chart_rule_sleeves)
                                "hemline" -> stringResource(R.string.fit_chart_rule_hemline)
                                else -> stringResource(R.string.fit_chart_rule_hijab)
                            }
                            val isSelected = activeFilter is FitChartFilter.RuleGap && activeFilter.ruleKey == rule.ruleKey
                            val ruleGapFilterLabel = stringResource(R.string.fit_chart_rule_gap_filter, ruleName)
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    onToggleFilter(
                                        FitChartFilter.RuleGap(
                                            ruleKey = rule.ruleKey,
                                            label = ruleGapFilterLabel
                                        )
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (gapCount > 0) {
                                            "$ruleName ${rule.passCount}/${rule.totalCount} ($gapCount)"
                                        } else {
                                            "$ruleName ${rule.passCount}/${rule.totalCount}"
                                        },
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("fit_chart_rule_${rule.ruleKey}")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChartLegendDot(
    color: androidx.compose.ui.graphics.Color,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
