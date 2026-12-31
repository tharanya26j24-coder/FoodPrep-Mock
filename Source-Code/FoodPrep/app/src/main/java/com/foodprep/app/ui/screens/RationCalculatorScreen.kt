package com.foodprep.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodprep.app.ui.viewmodel.FoodPrepUiState
import kotlin.math.roundToInt

@Composable
fun RationCalculatorScreen(
    uiState: FoodPrepUiState,
    onUpdatePlan: (Int, Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val plan = uiState.rationPlan
    val storedCalories = uiState.summary.totalCaloriesAvailable
    val calorieGap = (plan.totalCaloriesNeeded - storedCalories).coerceAtLeast(0)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Ration Calculator",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Household Size: ${plan.peopleCount} people",
                    style = MaterialTheme.typography.titleMedium
                )
                Slider(
                    value = plan.peopleCount.toFloat(),
                    onValueChange = {
                        onUpdatePlan(it.roundToInt(), plan.targetDays, plan.caloriesPerPersonPerDay)
                    },
                    valueRange = 1f..12f,
                    steps = 10
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Target Duration: ${plan.targetDays} days",
                    style = MaterialTheme.typography.titleMedium
                )
                Slider(
                    value = plan.targetDays.toFloat(),
                    onValueChange = {
                        onUpdatePlan(plan.peopleCount, it.roundToInt(), plan.caloriesPerPersonPerDay)
                    },
                    valueRange = 3f..90f
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Daily Calories / Person: ${plan.caloriesPerPersonPerDay} kcal",
                    style = MaterialTheme.typography.titleMedium
                )
                Slider(
                    value = plan.caloriesPerPersonPerDay.toFloat(),
                    onValueChange = {
                        onUpdatePlan(plan.peopleCount, plan.targetDays, it.roundToInt())
                    },
                    valueRange = 1200f..3200f
                )
            }
        }

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Required Reserves",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text("Total Calories Needed: ${plan.totalCaloriesNeeded} kcal")
                Text("Total Water Needed: ${plan.totalWaterLitersNeeded.roundToInt()} Liters")
                Text("Currently Stored: $storedCalories kcal")
                Text(
                    text = if (calorieGap == 0) {
                        "Status: Calorie goal fully met!"
                    } else {
                        "Calorie Gap: $calorieGap kcal remaining"
                    },
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
