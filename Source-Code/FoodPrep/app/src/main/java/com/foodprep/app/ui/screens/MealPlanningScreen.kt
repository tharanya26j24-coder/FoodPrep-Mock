package com.foodprep.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream

private data class EmergencyMeal(
    val mealType: String,
    val title: String,
    val ingredients: List<String>,
    val prepNotes: String,
    val heatLevel: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealPlanningScreen(
    pantryItems: List<FoodItem>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val meals = listOf(
        EmergencyMeal(
            mealType = "Breakfast",
            title = "Peanut Butter Ration Bars & Water",
            ingredients = listOf("Peanut Butter", "High-Calorie Ration Bars", "Emergency Drinking Water"),
            prepNotes = "Spread peanut butter on ration bars for a filling, no-cook morning energy boost.",
            heatLevel = "No Cook"
        ),
        EmergencyMeal(
            mealType = "Breakfast",
            title = "Powdered Milk & Oats Bowl",
            ingredients = listOf("Powdered Whole Milk", "Emergency Drinking Water"),
            prepNotes = "Mix powdered milk with clean water and soak oats or serve alongside dry cereal.",
            heatLevel = "No Cook / Low Heat"
        ),
        EmergencyMeal(
            mealType = "Lunch",
            title = "Tuna & Black Bean Salad",
            ingredients = listOf("Canned Tuna in Oil", "Canned Black Beans"),
            prepNotes = "Drain beans, flake tuna in oil on top, and stir together with a fork. High protein with no heat needed.",
            heatLevel = "No Cook"
        ),
        EmergencyMeal(
            mealType = "Lunch",
            title = "Warm Vegetable Soup & Crackers",
            ingredients = listOf("Canned Vegetable Soup", "Emergency Drinking Water"),
            prepNotes = "Eat directly from the can or warm gently until steaming. Pair with crackers or ration bars.",
            heatLevel = "Optional Heat"
        ),
        EmergencyMeal(
            mealType = "Dinner",
            title = "Rice & Black Beans Bowl",
            ingredients = listOf("Long-Grain White Rice", "Canned Black Beans"),
            prepNotes = "Simmer white rice in clean water (1:2 ratio), then fold in black beans and warm through.",
            heatLevel = "Camp Stove"
        ),
        EmergencyMeal(
            mealType = "Dinner",
            title = "Red Lentil Stew with Tuna",
            ingredients = listOf("Dried Red Lentils", "Canned Tuna in Oil"),
            prepNotes = "Boil lentils in clean water (1:3 ratio) until soft, then stir in canned tuna for extra calories.",
            heatLevel = "Camp Stove"
        )
    )

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Emergency Meal Plan", color = ForestGreen) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = ForestGreen
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmCream)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            listOf("Breakfast", "Lunch", "Dinner").forEach { section ->
                Text(
                    text = section,
                    style = MaterialTheme.typography.titleLarge,
                    color = ForestGreen,
                    fontWeight = FontWeight.Bold
                )
                meals.filter { it.mealType == section }.forEach { meal ->
                    MealCard(meal = meal, pantryItems = pantryItems)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun MealCard(
    meal: EmergencyMeal,
    pantryItems: List<FoodItem>
) {
    val inStockCount = meal.ingredients.count { req ->
        pantryItems.any { it.name.equals(req, ignoreCase = true) && it.quantity > 0 }
    }
    val allAvailable = inStockCount == meal.ingredients.size

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = meal.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (allAvailable) SoftSage else AmberSoft
                ) {
                    Text(
                        text = if (allAvailable) "Ready" else "$inStockCount/${meal.ingredients.size} stocked",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (allAvailable) ForestGreen else AmberWarm,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                text = "Supplies: ${meal.ingredients.joinToString(", ")}",
                style = MaterialTheme.typography.bodySmall,
                color = FreshGreen,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = meal.prepNotes,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Method: ${meal.heatLevel}",
                style = MaterialTheme.typography.labelLarge,
                color = ForestGreen
            )
        }
    }
}
