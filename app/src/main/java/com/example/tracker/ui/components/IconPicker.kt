package com.example.tracker.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tracker.ui.assets.HabitIcon

@Composable
fun IconPicker(
    selected: HabitIcon,
    onSelect: (HabitIcon) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier.height(200.dp)
    ) {

        items(HabitIcon.values()) { icon ->

            val isSelected = icon == selected
            val highlightColor by animateColorAsState(
                targetValue = if (isSelected)
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                else
                    Color.Transparent,
                animationSpec = tween(durationMillis = 220),
                label = "iconPickerHighlight"
            )
            val scale by animateFloatAsState(
                targetValue = if (isSelected) 1.15f else 1f,
                animationSpec = tween(durationMillis = 220),
                label = "iconPickerScale"
            )

            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .clip(CircleShape)
                    .background(highlightColor)
                    .clickable {
                        onSelect(icon)
                    }
                    .padding(12.dp)
                    .scale(scale),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon.icon,
                    contentDescription = icon.label,
                    tint = if (isSelected)
                        MaterialTheme.colorScheme.primary
                    else
                        Color.Gray,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
