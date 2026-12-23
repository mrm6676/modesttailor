package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.FashionCatalogConstants
import com.example.data.model.TailoringMeasurements
import com.example.data.model.formattedSummary

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TailoringMeasurementsCard(
    measurements: TailoringMeasurements,
    onMeasurementsChange: (TailoringMeasurements) -> Unit,
    isSavingProfile: Boolean,
    onSaveMeasurements: () -> Unit
) {
    val activeUnit = if (measurements.unit.equals("cm", ignoreCase = true)) "cm" else "in"
    val summary = measurements.formattedSummary()

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("tailoring_measurements_section")
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.ContentCut,
                            contentDescription = stringResource(R.string.measurements_title),
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.measurements_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.measurements_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (summary.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("measurements_summary_banner")
                ) {
                    Text(
                        text = summary,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FashionCatalogConstants.MEASUREMENT_UNIT_OPTIONS.forEach { unitOption ->
                    FilterChip(
                        selected = activeUnit == unitOption,
                        onClick = { onMeasurementsChange(measurements.copy(unit = unitOption)) },
                        label = {
                            Text(
                                stringResource(
                                    if (unitOption == "cm") R.string.measurements_unit_cm
                                    else R.string.measurements_unit_in
                                )
                            )
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("measurements_unit_$unitOption")
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MeasurementField(
                    value = measurements.bust,
                    onValueChange = { onMeasurementsChange(measurements.copy(bust = it.take(12))) },
                    label = "${stringResource(R.string.measurements_bust)} ($activeUnit)",
                    tag = "measurement_bust_input",
                    modifier = Modifier.weight(1f)
                )
                MeasurementField(
                    value = measurements.waist,
                    onValueChange = { onMeasurementsChange(measurements.copy(waist = it.take(12))) },
                    label = "${stringResource(R.string.measurements_waist)} ($activeUnit)",
                    tag = "measurement_waist_input",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MeasurementField(
                    value = measurements.hips,
                    onValueChange = { onMeasurementsChange(measurements.copy(hips = it.take(12))) },
                    label = "${stringResource(R.string.measurements_hips)} ($activeUnit)",
                    tag = "measurement_hips_input",
                    modifier = Modifier.weight(1f)
                )
                MeasurementField(
                    value = measurements.shoulderWidth,
                    onValueChange = { onMeasurementsChange(measurements.copy(shoulderWidth = it.take(12))) },
                    label = "${stringResource(R.string.measurements_shoulder)} ($activeUnit)",
                    tag = "measurement_shoulder_input",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MeasurementField(
                    value = measurements.sleeveLength,
                    onValueChange = { onMeasurementsChange(measurements.copy(sleeveLength = it.take(12))) },
                    label = "${stringResource(R.string.measurements_sleeve)} ($activeUnit)",
                    tag = "measurement_sleeve_input",
                    modifier = Modifier.weight(1f)
                )
                MeasurementField(
                    value = measurements.hollowToHem,
                    onValueChange = { onMeasurementsChange(measurements.copy(hollowToHem = it.take(12))) },
                    label = "${stringResource(R.string.measurements_hollow_to_hem)} ($activeUnit)",
                    tag = "measurement_hem_input",
                    modifier = Modifier.weight(1f)
                )
            }

            MeasurementField(
                value = measurements.inseam,
                onValueChange = { onMeasurementsChange(measurements.copy(inseam = it.take(12))) },
                label = "${stringResource(R.string.measurements_inseam)} ($activeUnit)",
                tag = "measurement_inseam_input",
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = measurements.tailoringNotes,
                onValueChange = { onMeasurementsChange(measurements.copy(tailoringNotes = it.take(240))) },
                label = { Text(stringResource(R.string.measurements_notes_label)) },
                placeholder = { Text(stringResource(R.string.measurements_notes_hint)) },
                minLines = 2,
                maxLines = 4,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("measurement_notes_input")
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

            FilledTonalButton(
                onClick = onSaveMeasurements,
                enabled = !isSavingProfile,
                shape = MaterialTheme.shapes.large,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("save_measurements_button")
            ) {
                if (isSavingProfile) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.profile_saving_cta))
                } else {
                    Icon(
                        imageVector = Icons.Default.CloudDone,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.measurements_save_cta))
                }
            }
        }
    }
}

@Composable
private fun MeasurementField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    tag: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, maxLines = 1) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        modifier = modifier.testTag(tag)
    )
}
