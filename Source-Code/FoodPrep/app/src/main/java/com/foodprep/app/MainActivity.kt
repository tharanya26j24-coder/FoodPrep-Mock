package com.foodprep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.foodprep.app.ui.FoodPrepApp
import com.foodprep.app.ui.theme.FoodPrepTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkThemeEnabled by remember { mutableStateOf(false) }
            FoodPrepTheme(darkTheme = darkThemeEnabled) {
                FoodPrepApp(
                    darkThemeEnabled = darkThemeEnabled,
                    onToggleDarkTheme = { darkThemeEnabled = it }
                )
            }
        }
    }
}
