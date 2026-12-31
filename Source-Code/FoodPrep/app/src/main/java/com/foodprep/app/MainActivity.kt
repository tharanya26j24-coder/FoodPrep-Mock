package com.foodprep.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.foodprep.app.ui.FoodPrepApp
import com.foodprep.app.ui.screens.OnboardingScreen
import com.foodprep.app.ui.theme.FoodPrepTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = getSharedPreferences("foodprep_prefs", Context.MODE_PRIVATE)
        val initialOnboardingDone = prefs.getBoolean("onboarding_completed", false)

        setContent {
            var darkThemeEnabled by remember { mutableStateOf(false) }
            var onboardingCompleted by remember { mutableStateOf(initialOnboardingDone) }

            FoodPrepTheme(darkTheme = darkThemeEnabled) {
                if (!onboardingCompleted) {
                    OnboardingScreen(
                        onFinished = {
                            prefs.edit().putBoolean("onboarding_completed", true).apply()
                            onboardingCompleted = true
                        }
                    )
                } else {
                    FoodPrepApp(
                        darkThemeEnabled = darkThemeEnabled,
                        onToggleDarkTheme = { darkThemeEnabled = it }
                    )
                }
            }
        }
    }
}
