package com.example.tracker.data
import java.time.LocalDate

data class HabitDay(
    val date: LocalDate,
    val completedHabits: Int,
    val totalHabits: Int
)


public val HabitDay.progress: Float
    get() = if (totalHabits <= 0) {
        0f
    } else {
        (completedHabits.toFloat() / totalHabits.toFloat()).coerceIn(0f, 1f)
    }
