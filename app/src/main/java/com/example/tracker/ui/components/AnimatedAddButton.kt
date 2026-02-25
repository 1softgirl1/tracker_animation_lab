package com.example.tracker.ui.components

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp


@Composable
fun AnimatedAddButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val transition = updateTransition(
        targetState = isPressed,
        label = "AddButtonTransition"
    )

    // Цвет
    val backgroundColor by transition.animateColor(
        transitionSpec = { tween(durationMillis = 100, easing = FastOutSlowInEasing) },
        label = "color"
    ) { state ->
        if (state)
            MaterialTheme.colorScheme.secondary
        else
            MaterialTheme.colorScheme.primary
    }

    // Масштаб
    val scale by transition.animateFloat(
        transitionSpec = {
            spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium
            )
        },
        label = "scale"
    ) { state ->
        if (state) 1.1f else 1f
    }

    // Поворот
    val rotation by transition.animateFloat(
        transitionSpec = { tween(durationMillis = 150, easing = FastOutSlowInEasing) },
        label = "rotation"
    ) { state ->
        if (state) 90f else 0f
    }

    Box(
        modifier = modifier
            .size(64.dp)
            .scale(scale)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add habit",
            modifier = Modifier.rotate(rotation),
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}