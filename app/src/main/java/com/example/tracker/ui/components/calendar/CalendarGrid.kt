package com.example.tracker.ui.components.calendar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.tracker.data.HabitDay
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale
import kotlin.collections.get


@Composable
fun CalendarGrid(
    yearMonth: YearMonth,
    days: List<HabitDay>,
    selectedDay: LocalDate,
    onDaySelected: (LocalDate) -> Unit,
    modifier: Modifier = Modifier
) {
    val firstDayOfMonth = remember(yearMonth) { yearMonth.atDay(1) }

    val firstDayOfWeek = remember {
        // Можно заменить на WeekFields.of(Locale.getDefault()).firstDayOfWeek при необходимости.
        DayOfWeek.MONDAY
    }

    val offset = remember(yearMonth) {
        val raw = firstDayOfMonth.dayOfWeek.value - firstDayOfWeek.value
        if (raw >= 0) raw else raw + 7
    }

    val dayByDate = remember(days) { days.associateBy { it.date } }

    Column(modifier = modifier) {
        Row(modifier = Modifier.fillMaxWidth()) {
            (0..6).forEach { idx ->
                val dow = DayOfWeek.of(((firstDayOfWeek.value - 1 + idx) % 7) + 1)
                Text(
                    text = dow.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                    style = MaterialTheme.typography.labelMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = 8.dp)
                )
            }
        }

        var cellIndex = 0
        repeat(6) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                repeat(7) {
                    val dayOfMonth = cellIndex - offset + 1
                    val date = if (dayOfMonth in 1..yearMonth.lengthOfMonth()) {
                        yearMonth.atDay(dayOfMonth)
                    } else {
                        null
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        if (date != null) {
                            val habitDay = dayByDate[date] ?: HabitDay(date, 0, 0)
                            CalendarDay(
                                habitDay = habitDay,
                                isSelected = date == selectedDay,
                                isToday = date == LocalDate.now(),
                                onClick = { onDaySelected(date) }
                            )
                        }
                    }

                    cellIndex++
                }
            }
        }
    }
}
