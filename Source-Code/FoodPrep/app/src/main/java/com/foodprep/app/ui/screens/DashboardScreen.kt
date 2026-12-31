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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodprep.app.ui.components.EmergencyKitIllustration
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.MintFresh
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream
import com.foodprep.app.ui.viewmodel.FoodPrepUiState

@Composable
fun DashboardScreen(
    uiState: FoodPrepUiState,
    modifier: Modifier = Modifier
) {
    val summary = uiState.summary
    val plan = uiState.rationPlan

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "FoodPrep",
                style = MaterialTheme.typography.headlineMedium,
                color = ForestGreen
            )
            Text(
                text = "Emergency Food & Ration Readiness",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Card(
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(ForestGreen, FreshGreen)
                        )
                    )
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Readiness Score",
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmCream.copy(alpha = 0.9f)
                            )
                            Text(
                                text = "${summary.readinessScore}%",
                                style = MaterialTheme.typography.displaySmall,
                                color = PureWhite
                            )
                        }
                        EmergencyKitIllustration()
                    }

                    LinearProgressIndicator(
                        progress = { summary.readinessScore / 100f },
                        color = MintFresh,
                        trackColor = PureWhite.copy(alpha = 0.22f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )

                    Text(
                        text = "Target: ${plan.peopleCount} people • ${plan.targetDays} days reserve",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmCream
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Days Covered",
                value = "${summary.daysCovered} d",
                icon = Icons.Default.LocalFireDepartment,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Total Rations",
                value = "${summary.totalItems}",
                icon = Icons.Default.Inventory2,
                iconBg = SoftSage,
                iconTint = FreshGreen,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Checklist",
                value = "${summary.checklistCompletionPercent}%",
                icon = Icons.Default.CheckCircle,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Expiring Soon",
                value = "${summary.expiringSoonCount}",
                icon = Icons.Default.Warning,
                iconBg = if (summary.expiringSoonCount > 0) AmberSoft else SoftSage,
                iconTint = if (summary.expiringSoonCount > 0) AmberWarm else ForestGreen,
                modifier = Modifier.weight(1f)
            )
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Calorie Reserve",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${summary.totalCaloriesAvailable} kcal stored of ${plan.totalCaloriesNeeded} kcal goal",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = ForestGreen
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
