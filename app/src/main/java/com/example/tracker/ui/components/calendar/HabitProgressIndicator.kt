package com.example.tracker.ui.components.calendar

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp


@Composable
public fun HabitProgressIndicator(
    progress: Float,
    modifier: Modifier = Modifier,
    strokeWidth: Float = 5f,
    backgroundColor: Color = Color.LightGray,
    progressColor: Color = Color(0xFF4CAF50)
) {
    // Коэрцируем входной прогресс
    val coerced = progress.coerceIn(0f, 1f)

    // Анимируем значение прогресса для плавного перехода
    val animatedProgress by animateFloatAsState(targetValue = coerced, animationSpec = tween(durationMillis = 500))

    // Анимируем цвет прогресса (можно добавить более сложную логику если нужно)
    val animatedColor by animateColorAsState(
        targetValue = if (coerced >= 1f) progressColor else progressColor,
        animationSpec = tween(durationMillis = 300)
    )

    Canvas(modifier = modifier.padding(4.dp)) {
        val diameter = size.minDimension
        val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round)

        // Фоновый круг (0% = просто он)
        drawArc(
            color = backgroundColor,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            size = Size(diameter, diameter),
            style = stroke
        )

        if (animatedProgress > 0f) {
            drawArc(
                color = animatedColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                size = Size(diameter, diameter),
                style = stroke
            )
        }
    }
}
