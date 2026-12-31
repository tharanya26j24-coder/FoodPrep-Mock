package com.foodprep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.foodprep.app.ui.FoodPrepApp
import com.foodprep.app.ui.theme.FoodPrepTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodPrepTheme {
                FoodPrepApp()
            }
        }
    }
}
