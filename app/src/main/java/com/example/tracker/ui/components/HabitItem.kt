package com.example.tracker.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tracker.data.Habit
import com.example.tracker.ui.theme.HabitGreen

@Composable
fun HabitItem(
    habit: Habit,
    checked: Boolean,
    onToggle: () -> Unit
) {

    val nameColor by animateColorAsState(
        targetValue = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
        animationSpec = tween(durationMillis = 200),
        label = "habitNameColor"
    )
    val iconScale by animateFloatAsState(
        targetValue = if (checked) 1.1f else 1f,
        animationSpec = tween(durationMillis = 200),
        label = "habitIconScale"
    )
    val iconTint by animateColorAsState(
        targetValue = if (checked) HabitGreen else MaterialTheme.colorScheme.primary,
        animationSpec = tween(durationMillis = 200),
        label = "habitIconTint"
    )
    val checkboxColor by animateColorAsState(
        targetValue = if (checked) HabitGreen else MaterialTheme.colorScheme.onSurface,
        animationSpec = tween(durationMillis = 200),
        label = "habitCheckboxTint"
    )

    AnimatedVisibility(
        visible = true,
        enter = fadeIn(animationSpec = tween(220)) + expandHorizontally(),
        exit = fadeOut(animationSpec = tween(180)) + shrinkHorizontally()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = habit.icon.icon,
                contentDescription = habit.icon.label,
                modifier = Modifier.size(28.dp).scale(iconScale),
                tint = iconTint
            )

            Spacer(modifier = Modifier.width(12.dp))

            Checkbox(
                checked = checked,
                onCheckedChange = {
                    onToggle()
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = checkboxColor,
                    uncheckedColor = MaterialTheme.colorScheme.onSurface,
                    checkmarkColor = Color.White
                )
            )

            Text(
                habit.name,
                fontSize = 18.sp,
                color = nameColor
            )
        }
    }
}
