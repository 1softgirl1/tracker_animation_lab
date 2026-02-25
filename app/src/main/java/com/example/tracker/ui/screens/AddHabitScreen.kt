package com.example.tracker.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tracker.ui.assets.HabitIcon
import com.example.tracker.ui.components.IconPicker

@Composable
fun AddHabitScreen(
    onSave: (String, HabitIcon) -> Unit
) {

    var name by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableStateOf(HabitIcon.WATER) }
    val previewScale = remember { Animatable(1f) }
    LaunchedEffect(selectedIcon) {
        previewScale.snapTo(1f)
        previewScale.animateTo(
            targetValue = 1.08f,
            animationSpec = tween(durationMillis = 250)
        )
    }
    val canSave = name.isNotBlank()
    val saveButtonColor by animateColorAsState(
        targetValue = if (canSave) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        animationSpec = tween(durationMillis = 200),
        label = "saveButtonColor"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "saveButtonPulse")
    val savePulseScaleRaw by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1200
                1f at 0
                1.05f at 550
                1f at 1200
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "savePulseScale"
    )

    val savePulseScale = if (canSave) savePulseScaleRaw else 1f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Create Habit", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = selectedIcon.icon,
                contentDescription = selectedIcon.label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(64.dp)
                    .scale(previewScale.value)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (name.isBlank()) selectedIcon.label else name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Habit name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedVisibility(
            visible = name.isBlank(),
            enter = fadeIn(animationSpec = tween(250)) + slideInVertically { it / 2 },
            exit = fadeOut(animationSpec = tween(200)) + slideOutVertically { it / 2 }
        ) {
            Text("Заполни название, чтобы сохранить привычку", color = MaterialTheme.colorScheme.secondary)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text("Choose icon")

        IconPicker(
            selected = selectedIcon,
            onSelect = {
                selectedIcon = it
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedVisibility(
            visible = canSave,
            enter = fadeIn(animationSpec = tween(250)) + slideInVertically { it / 2 },
            exit = fadeOut(animationSpec = tween(200)) + slideOutVertically { it / 2 }
        ) {
            Text(
                text = "Готово к сохранению",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Button(
            onClick = {
                if (name.isNotBlank()) {
                    onSave(name, selectedIcon)
                }
            },
            enabled = canSave,
            colors = ButtonDefaults.buttonColors(containerColor = saveButtonColor, disabledContainerColor = saveButtonColor),
            modifier = Modifier
                .fillMaxWidth()
                .scale(savePulseScale)
        ) {
            Text("Save")
        }
    }
}
