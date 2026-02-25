package com.example.tracker.ui.screens

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.tracker.data.Habit
import com.example.tracker.ui.assets.HabitIcon
import java.time.LocalDate

class HabitViewModel : ViewModel() {

    private var nextId = 0

    var habits = mutableStateListOf<Habit>()
        private set

    fun addHabit(name: String, icon: HabitIcon) {
        habits.add(
            Habit(
                id = nextId++,
                name = name,
                icon = icon
            )
        )
    }

    fun toggleHabit(id: Int) {
        toggleHabit(id, LocalDate.now())
    }

    fun toggleHabit(id: Int, date: LocalDate) {
        val index = habits.indexOfFirst { it.id == id }
        if (index != -1) {
            val habit = habits[index]
            val isCompleted = habit.isCompletedOn(date)
            val newDates = if (isCompleted) {
                habit.completedDates - date
            } else {
                habit.completedDates + date
            }
            habits[index] = habit.copy(completedDates = newDates)
        }
    }
}
