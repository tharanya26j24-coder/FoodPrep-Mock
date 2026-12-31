package com.foodprep.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.foodprep.app.data.model.PreparationGuide
import com.foodprep.app.ui.components.StorageMethodIllustration
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.viewmodel.FoodPrepUiState

@Composable
fun GuidesScreen(
    uiState: FoodPrepUiState,
    onOpenFoodSafety: () -> Unit = {},
    onOpenMealPlan: () -> Unit = {},
    onOpenChecklist: () -> Unit = {},
    onOpenCalculator: () -> Unit = {},
    onGuideClick: (PreparationGuide) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Storage & Prep Guides",
            style = MaterialTheme.typography.headlineMedium,
            color = ForestGreen
        )
        Text(
            text = "Dry storage, refrigeration, freezing, water & safety",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(14.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SoftSage),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Safe Temperature Quick Reference",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "• Dry Storage: 50–70°F (10–21°C), low humidity\n" +
                        "• Refrigerator: 40°F (4°C) or below\n" +
                        "• Freezer: 0°F (-18°C) or below\n" +
                        "• Danger Zone: 40–140°F (4–60°C) — discard perishable food left out over 2 hours",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestGreen
                )
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = onOpenFoodSafety,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open Food Safety & Hygiene Guide", color = PureWhite)
                }
                Button(
                    onClick = onOpenMealPlan,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = FreshGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open Emergency Meal Plan", color = PureWhite)
                }
                Button(
                    onClick = onOpenChecklist,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open Readiness Checklist (${uiState.summary.checklistCompletionPercent}%)", color = PureWhite)
                }
                Button(
                    onClick = onOpenCalculator,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = FreshGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open Food & Water Calculator", color = PureWhite)
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(uiState.preparationGuides, key = { it.id }) { guide ->
                Card(
                    onClick = { onGuideClick(guide) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        StorageMethodIllustration(tag = guide.tag)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = SoftSage
                                ) {
                                    Text(
                                        text = guide.tag,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = ForestGreen,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = guide.duration,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = FreshGreen
                                )
                            }
                            Text(
                                text = guide.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = ForestGreen
                            )
                            Text(
                                text = guide.summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
