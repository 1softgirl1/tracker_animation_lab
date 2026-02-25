package com.example.tracker.data

import com.example.tracker.ui.assets.HabitIcon
import java.time.LocalDate

data class Habit(
    val id: Int,
    val name: String,
    val icon: HabitIcon,
    val completedDates: Set<LocalDate> = emptySet()
) {
    val completedToday: Boolean
        get() = isCompletedOn(LocalDate.now())

    fun isCompletedOn(date: LocalDate): Boolean = completedDates.contains(date)
}
