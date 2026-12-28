package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.util.PickupSlotHelper
import java.util.Calendar

@Composable
internal fun PickupSlotSelectorRow(
    pickupSlotMs: Long?,
    label: String,
    placeholder: String,
    onClickSelect: () -> Unit,
    onClear: () -> Unit,
    buttonTestTag: String,
    clearTestTag: String,
    modifier: Modifier = Modifier
) {
    val sanitized = PickupSlotHelper.sanitize(pickupSlotMs)
    val formatted = sanitized?.let { PickupSlotHelper.formatSlot(it) }
    val hasSlot = !formatted.isNullOrBlank()

    Surface(
        onClick = onClickSelect,
        shape = MaterialTheme.shapes.medium,
        color = if (hasSlot) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (hasSlot) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        ),
        modifier = modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag(buttonTestTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = if (hasSlot) 4.dp else 12.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = null,
                tint = if (hasSlot) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = formatted ?: placeholder,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = if (hasSlot) FontWeight.SemiBold else FontWeight.Normal
                    ),
                    color = if (hasSlot) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (hasSlot) {
                IconButton(
                    onClick = onClear,
                    modifier = Modifier.testTag(clearTestTag)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.reservation_pickup_slot_clear_cd),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PickupSlotPickerDialog(
    initialSlotMs: Long?,
    onConfirm: (Long) -> Unit,
    onDismiss: () -> Unit
) {
    val defaultSlotMs = remember(initialSlotMs) {
        PickupSlotHelper.sanitize(initialSlotMs) ?: run {
            val cal = Calendar.getInstance().apply {
                add(Calendar.DAY_OF_MONTH, 1)
                set(Calendar.HOUR_OF_DAY, 14)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            cal.timeInMillis
        }
    }
    val todayUtcMs = remember { PickupSlotHelper.todayStartUtcMs() }
    val initialDateUtcMs = remember(defaultSlotMs) {
        PickupSlotHelper.dateUtcMsFromSlot(defaultSlotMs).coerceAtLeast(todayUtcMs)
    }
    val (initialHour, initialMinute) = remember(defaultSlotMs) {
        PickupSlotHelper.hourAndMinuteFromSlot(defaultSlotMs)
    }

    var step by rememberSaveable { mutableStateOf("date") }
    var selectedDateUtcMs by rememberSaveable { mutableLongStateOf(initialDateUtcMs) }

    val selectableDates = remember(todayUtcMs) {
        object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean =
                utcTimeMillis >= todayUtcMs
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = selectedDateUtcMs,
        selectableDates = selectableDates
    )
    val timePickerState = rememberTimePickerState(
        initialHour = initialHour,
        initialMinute = initialMinute
    )

    if (step == "date") {
        DatePickerDialog(
            onDismissRequest = onDismiss,
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedDateUtcMs = datePickerState.selectedDateMillis ?: selectedDateUtcMs
                        step = "time"
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("pickup_slot_date_next_button")
                ) {
                    Text(stringResource(R.string.reservation_picker_next_time))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(stringResource(R.string.reservation_picker_cancel))
                }
            },
            modifier = Modifier.testTag("pickup_slot_date_dialog")
        ) {
            DatePicker(state = datePickerState)
        }
    } else {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text(
                    text = stringResource(R.string.reservation_picker_time_title),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    TimePicker(state = timePickerState)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val combined = PickupSlotHelper.combineDateAndTime(
                            dateUtcMs = selectedDateUtcMs,
                            hour = timePickerState.hour,
                            minute = timePickerState.minute
                        )
                        onConfirm(combined)
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("pickup_slot_time_confirm_button")
                ) {
                    Text(stringResource(R.string.reservation_picker_confirm))
                }
            },
            dismissButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    TextButton(
                        onClick = { step = "date" },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("pickup_slot_time_back_button")
                    ) {
                        Text(stringResource(R.string.reservation_picker_back_date))
                    }
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text(stringResource(R.string.reservation_picker_cancel))
                    }
                }
            },
            modifier = Modifier.testTag("pickup_slot_time_dialog")
        )
    }
}
