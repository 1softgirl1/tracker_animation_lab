package com.example.tracker.ui.assets

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

import androidx.compose.ui.graphics.vector.ImageVector

enum class HabitIcon(
    val icon: ImageVector,
    val label: String
) {
    WATER(Icons.Default.WaterDrop, "Water"),
    FITNESS(Icons.Default.FitnessCenter, "Fitness"),
    BOOK(Icons.Default.Book, "Reading"),
    MEDITATION(Icons.Default.SelfImprovement, "Meditation"),
    SLEEP(Icons.Default.Bed, "Sleep"),
    FOOD(Icons.Default.Restaurant, "Diet"),
    STUDY(Icons.Default.School, "Study"),
    WALK(Icons.Default.DirectionsWalk, "Walk"),
    JOURNAL(Icons.Default.Edit, "Journal"),
    MUSIC(Icons.Default.MusicNote, "Music")
}
