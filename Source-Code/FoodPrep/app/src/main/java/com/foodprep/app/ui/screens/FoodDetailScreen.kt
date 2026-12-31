package com.foodprep.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.foodprep.app.data.database.EmergencyFoodDatabase
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.ui.components.CategoryBadgeIcon
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodDetailScreen(
    item: FoodItem,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onUpdateQuantity: (Int) -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dbEntry = EmergencyFoodDatabase.entries.find {
        it.name.equals(item.name, ignoreCase = true)
    } ?: EmergencyFoodDatabase.byCategory(item.category).firstOrNull()

    val (allergens, dietary) = when (item.category) {
        FoodCategory.GRAINS -> "May contain Wheat/Gluten (check package label)" to "Vegan / Vegetarian (typical)"
        FoodCategory.CANNED_GOODS -> "Check label for soy, celery, or added sodium" to "Vegetarian (verify broth/ingredients)"
        FoodCategory.WATER -> "None" to "Suitable for all diets"
        FoodCategory.PROTEIN -> "Fish or Peanuts (depending on item; verify label)" to "High Protein, Gluten-Free (typical)"
        FoodCategory.BEANS_LEGUMES -> "None typically (check cross-contamination label)" to "Vegan, Vegetarian, Gluten-Free"
        FoodCategory.DAIRY_ALT -> "Milk (dairy items) or Oats/Gluten (plant alternatives)" to "Vegetarian (dairy-free for plant milk)"
        FoodCategory.SNACKS -> "May contain Peanuts, Tree Nuts, or Soy" to "Vegetarian (verify honey/bar label)"
        FoodCategory.MEDICAL_NUTRITION -> "Check label for artificial flavors or allergens" to "Verify package label"
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Food Details", color = ForestGreen) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = ForestGreen
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (item.isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Toggle Favorite",
                            tint = if (item.isFavorite) FreshGreen else ForestGreen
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CategoryBadgeIcon(category = item.category)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = ForestGreen
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SoftSage
                        ) {
                            Text(
                                text = item.category.displayName,
                                style = MaterialTheme.typography.labelLarge,
                                color = ForestGreen,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = dbEntry?.description ?: item.notes.ifBlank {
                            "Emergency reserve food item stored in your pantry."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Preparation Instructions",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = dbEntry?.preparationSteps
                            ?: "Follow manufacturer package instructions using clean drinking water.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Required Equipment: ${dbEntry?.requiredEquipment ?: "Manual can opener or utensil as needed"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = FreshGreen,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Storage Conditions & Shelf Life",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = dbEntry?.storageInstructions
                            ?: "Store in a cool, dry place away from direct sunlight and pests.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SoftSage
                    ) {
                        Text(
                            text = dbEntry?.shelfLifeCondition
                                ?: "Check manufacturer seal and printed label before use.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestGreen,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Ingredients, Allergens & Dietary Info",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = "Ingredients: Refer to product packaging for exact formulation (${item.name}).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Allergens: $allergens",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberWarm,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Dietary Suitability: $dietary",
                        style = MaterialTheme.typography.bodySmall,
                        color = FreshGreen,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Total Energy",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${item.totalCalories} kcal",
                            style = MaterialTheme.typography.titleLarge,
                            color = ForestGreen,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${item.caloriesPerUnit} kcal / ${item.unit}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (item.isExpiringSoon) AmberSoft else SoftSage
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Shelf Life",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (item.isExpiringSoon) AmberWarm else ForestGreen
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${item.daysUntilExpiry} days",
                            style = MaterialTheme.typography.titleLarge,
                            color = if (item.isExpiringSoon) AmberWarm else ForestGreen,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (item.isExpiringSoon) "Rotate soon" else "Good condition",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (item.isExpiringSoon) AmberWarm else ForestGreen
                        )
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Stock Quantity",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { onUpdateQuantity(-1) }) {
                            Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = ForestGreen)
                        }
                        Text(
                            text = "${item.quantity} ${item.unit}",
                            style = MaterialTheme.typography.titleMedium,
                            color = ForestGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                        IconButton(onClick = { onUpdateQuantity(1) }) {
                            Icon(Icons.Default.Add, contentDescription = "Increase", tint = ForestGreen)
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = {
                    onRemove()
                    onBack()
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Remove from Pantry")
            }
        }
    }
}
