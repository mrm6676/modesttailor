package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import kotlinx.coroutines.launch

@Composable
fun ScrollControlsDock(
    listState: LazyListState,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val canScrollUp by remember(listState) {
        derivedStateOf { listState.canScrollBackward }
    }
    val canScrollDown by remember(listState) {
        derivedStateOf { listState.canScrollForward }
    }

    ScrollControlsDock(
        canScrollUp = canScrollUp,
        canScrollDown = canScrollDown,
        onScrollUp = {
            coroutineScope.launch {
                val step = (listState.layoutInfo.viewportSize.height * 0.78f).coerceAtLeast(360f)
                listState.animateScrollBy(-step, tween(durationMillis = 340))
            }
        },
        onScrollDown = {
            coroutineScope.launch {
                val step = (listState.layoutInfo.viewportSize.height * 0.78f).coerceAtLeast(360f)
                listState.animateScrollBy(step, tween(durationMillis = 340))
            }
        },
        modifier = modifier
    )
}

@Composable
fun ScrollControlsDock(
    gridState: LazyGridState,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val canScrollUp by remember(gridState) {
        derivedStateOf { gridState.canScrollBackward }
    }
    val canScrollDown by remember(gridState) {
        derivedStateOf { gridState.canScrollForward }
    }

    ScrollControlsDock(
        canScrollUp = canScrollUp,
        canScrollDown = canScrollDown,
        onScrollUp = {
            coroutineScope.launch {
                val step = (gridState.layoutInfo.viewportSize.height * 0.78f).coerceAtLeast(360f)
                gridState.animateScrollBy(-step, tween(durationMillis = 340))
            }
        },
        onScrollDown = {
            coroutineScope.launch {
                val step = (gridState.layoutInfo.viewportSize.height * 0.78f).coerceAtLeast(360f)
                gridState.animateScrollBy(step, tween(durationMillis = 340))
            }
        },
        modifier = modifier
    )
}

@Composable
fun ScrollControlsDock(
    canScrollUp: Boolean,
    canScrollDown: Boolean,
    onScrollUp: () -> Unit,
    onScrollDown: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = canScrollUp || canScrollDown,
        enter = fadeIn(tween(180)) + scaleIn(initialScale = 0.9f, animationSpec = tween(180)),
        exit = fadeOut(tween(180)) + scaleOut(targetScale = 0.9f, animationSpec = tween(180)),
        modifier = modifier
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
            shape = CircleShape,
            tonalElevation = 4.dp,
            shadowElevation = 6.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)),
            modifier = Modifier.testTag("scroll_controls_dock")
        ) {
            Column(
                modifier = Modifier.padding(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                IconButton(
                    onClick = onScrollUp,
                    enabled = canScrollUp,
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary,
                        disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f)
                    ),
                    modifier = Modifier.testTag("scroll_up_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowUp,
                        contentDescription = stringResource(R.string.cd_scroll_up),
                        modifier = Modifier.size(24.dp)
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.width(24.dp),
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                )

                IconButton(
                    onClick = onScrollDown,
                    enabled = canScrollDown,
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary,
                        disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f)
                    ),
                    modifier = Modifier.testTag("scroll_down_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = stringResource(R.string.cd_scroll_down),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}
