package com.example.tracker.ui.components.calendar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tracker.data.HabitDay
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale


@Composable
public fun CalendarSection(
    yearMonth: YearMonth,
    days: List<HabitDay>,
    selectedDay: LocalDate,
    onDaySelected: (LocalDate) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        val monthTitle = remember(yearMonth) {
            val monthName = yearMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
            "$monthName ${yearMonth.year}"
        }

        Text(
            text = monthTitle,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        CalendarGrid(
            yearMonth = yearMonth,
            days = days,
            selectedDay = selectedDay,
            onDaySelected = onDaySelected
        )
    }
}