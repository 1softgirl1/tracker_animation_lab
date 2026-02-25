package com.example.tracker.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tracker.data.Habit
import com.example.tracker.ui.components.HabitItem
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

import com.example.tracker.data.HabitDay
import com.example.tracker.ui.components.*
import com.example.tracker.ui.components.calendar.CalendarSection


@Composable
fun HomeScreen(
    viewModel: HabitViewModel,
    onAddClick: () -> Unit
) {
    val todayDate = remember { LocalDate.now() }
    var selectedDay by rememberSaveable { mutableStateOf(todayDate) }
    val yearMonth = remember(selectedDay) { YearMonth.from(selectedDay) }
    val daysForMonth by remember(yearMonth, viewModel.habits) {
        derivedStateOf {
            (1..yearMonth.lengthOfMonth()).map { dayOfMonth ->
                val date = yearMonth.atDay(dayOfMonth)
                val total = viewModel.habits.size
                val completed = viewModel.habits.count { it.isCompletedOn(date) }
                HabitDay(
                    date = date,
                    completedHabits = completed,
                    totalHabits = total
                )
            }
        }
    }
    var currentScreen by rememberSaveable { mutableStateOf("home") }
    Column(modifier = Modifier.fillMaxSize()) {
        Crossfade(targetState = currentScreen) { screen ->
            when (screen) {
                "home" -> HomeContent(
                    yearMonth = yearMonth,
                    daysForMonth = daysForMonth,
                    selectedDay = selectedDay,
                    onDaySelected = { selectedDay = it },
                    habits = viewModel.habits,
                    onToggleHabit = { id, date -> viewModel.toggleHabit(id, date) },
                    onAddClick = onAddClick
                )
            }
        }
    }
}

@Composable
private fun HomeContent(
    yearMonth: YearMonth,
    daysForMonth: List<HabitDay>,
    selectedDay: LocalDate,
    onDaySelected: (LocalDate) -> Unit,
    habits: List<Habit>,
    onToggleHabit: (Int, LocalDate) -> Unit,
    onAddClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            CalendarSection(
                yearMonth = yearMonth,
                days = daysForMonth,
                selectedDay = selectedDay,
                onDaySelected = onDaySelected,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            )

            val selectedDateText = remember(selectedDay) {
                val formatter = DateTimeFormatter.ofPattern(
                    "dd MMM yyyy",
                    Locale.getDefault()
                )
                selectedDay.format(formatter)
            }

            Text(
                text = "Selected: $selectedDateText",
                fontSize = 22.sp,
                modifier = Modifier.padding(16.dp)
            )

            AnimatedVisibility(
                visible = habits.isEmpty(),
                enter = fadeIn(tween(500)) + scaleIn(
                    initialScale = 0.9f,
                    animationSpec = tween(500)
                ),
                exit = fadeOut(tween(350)) + scaleOut(
                    targetScale = 0.9f,
                    animationSpec = tween(350)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Нет привычек на этот день",
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            AnimatedContent(
                targetState = habits.isNotEmpty(),
                transitionSpec = {
                    (fadeIn(tween(350)) + scaleIn(initialScale = 0.95f)) togetherWith
                            (fadeOut(tween(250)) + scaleOut(targetScale = 0.95f))
                },
                label = "habitListTransition"
            ) { hasHabits ->

                if (hasHabits) {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        items(
                            habits,
                            key = { habit -> "${selectedDay}#${habit.id}" }
                        ) { habit ->

                            HabitItem(
                                habit = habit,
                                checked = habit.isCompletedOn(selectedDay),
                                onToggle = {
                                    onToggleHabit(habit.id, selectedDay)
                                }
                            )

                        }
                    }

                } else {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp)
                    )

                }

            }

        }
        AnimatedAddButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        )

    }
}


