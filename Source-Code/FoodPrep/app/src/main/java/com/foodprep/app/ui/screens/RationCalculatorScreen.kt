package com.foodprep.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream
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
            color = ForestGreen
        )

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Household Size: ${plan.peopleCount} people",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Slider(
                    value = plan.peopleCount.toFloat(),
                    onValueChange = {
                        onUpdatePlan(it.roundToInt(), plan.targetDays, plan.caloriesPerPersonPerDay)
                    },
                    valueRange = 1f..12f,
                    steps = 10,
                    colors = SliderDefaults.colors(
                        thumbColor = ForestGreen,
                        activeTrackColor = FreshGreen,
                        inactiveTrackColor = SoftSage
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Target Duration: ${plan.targetDays} days",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Slider(
                    value = plan.targetDays.toFloat(),
                    onValueChange = {
                        onUpdatePlan(plan.peopleCount, it.roundToInt(), plan.caloriesPerPersonPerDay)
                    },
                    valueRange = 3f..90f,
                    colors = SliderDefaults.colors(
                        thumbColor = ForestGreen,
                        activeTrackColor = FreshGreen,
                        inactiveTrackColor = SoftSage
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Daily Calories / Person: ${plan.caloriesPerPersonPerDay} kcal",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Slider(
                    value = plan.caloriesPerPersonPerDay.toFloat(),
                    onValueChange = {
                        onUpdatePlan(plan.peopleCount, plan.targetDays, it.roundToInt())
                    },
                    valueRange = 1200f..3200f,
                    colors = SliderDefaults.colors(
                        thumbColor = ForestGreen,
                        activeTrackColor = FreshGreen,
                        inactiveTrackColor = SoftSage
                    )
                )
            }
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = ForestGreen),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Required Reserves",
                    style = MaterialTheme.typography.titleLarge,
                    color = PureWhite,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Total Calories Needed: ${plan.totalCaloriesNeeded} kcal",
                    color = WarmCream
                )
                Text(
                    text = "Total Water Needed: ${plan.totalWaterLitersNeeded.roundToInt()} Liters",
                    color = WarmCream
                )
                Text(
                    text = "Currently Stored: $storedCalories kcal",
                    color = WarmCream
                )
                Text(
                    text = if (calorieGap == 0) {
                        "Status: Calorie goal fully met!"
                    } else {
                        "Calorie Gap: $calorieGap kcal remaining"
                    },
                    color = PureWhite,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = SoftSage),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Official Planning Guidance",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Ready.gov & USDA guidelines recommend approximately 1 gallon (3.5–3.8 L) of drinking water and ~2,000 kcal of non-perishable food per person per day.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestGreen
                )
            }
        }

        OutlinedButton(
            onClick = { onUpdatePlan(2, 14, 2000) },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset to Default Plan (2 People • 14 Days)", color = ForestGreen)
        }
    }
}
