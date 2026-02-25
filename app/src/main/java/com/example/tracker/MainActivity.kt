package com.example.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tracker.ui.screens.AddHabitScreen
import com.example.tracker.ui.screens.HabitViewModel
import com.example.tracker.ui.screens.HomeScreen
class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<HabitViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            Scaffold { padding ->

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(padding)
                ) {

                    composable("home") {
                        HomeScreen(
                            viewModel = viewModel,
                            onAddClick = {
                                navController.navigate("add")
                            }
                        )
                    }

                    composable("add") {
                        AddHabitScreen(
                            onSave = { name, icon ->
                                viewModel.addHabit(name, icon)
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}