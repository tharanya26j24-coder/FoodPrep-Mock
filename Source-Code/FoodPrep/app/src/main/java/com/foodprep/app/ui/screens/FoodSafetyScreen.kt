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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CleanHands
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream
import com.foodprep.app.ui.theme.WarmCreamCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodSafetyScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Food Safety", color = ForestGreen) },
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
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = ForestGreen),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Emergency Food Safety",
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "When in doubt, throw it out. Never taste food to determine if it is safe to eat.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmCream
                    )
                }
            }

            SafetyTopicCard(
                title = "Personal Hygiene",
                icon = Icons.Default.CleanHands,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                points = listOf(
                    "Wash hands with soap and clean water for at least 20 seconds before handling food.",
                    "If water is limited, use alcohol-based hand sanitizer (at least 60% alcohol) or disinfecting wipes.",
                    "Avoid touching your face, hair, or wounds while preparing emergency meals."
                )
            )

            SafetyTopicCard(
                title = "Safe Food Handling",
                icon = Icons.Default.Restaurant,
                iconBg = WarmCreamCard,
                iconTint = ForestGreen,
                points = listOf(
                    "Inspect cans and pouches before opening — discard any that are swollen, leaking, rusted, or deeply dented on seams.",
                    "Clean can lids with a dry cloth or safe wipe before opening to keep dirt out of food.",
                    "Cook or reheat perishable foods thoroughly and discard leftovers held in the 40–140°F (4–60°C) danger zone for over 2 hours."
                )
            )

            SafetyTopicCard(
                title = "Cross-Contamination Prevention",
                icon = Icons.Default.HealthAndSafety,
                iconBg = SoftSage,
                iconTint = FreshGreen,
                points = listOf(
                    "Keep raw foods completely separate from ready-to-eat items, snacks, and drinking water.",
                    "Use separate utensils, plates, and cutting surfaces for raw and cooked foods.",
                    "Sanitize prep surfaces and manual can openers after each use with clean water and safe cleaner."
                )
            )

            SafetyTopicCard(
                title = "Allergen Awareness",
                icon = Icons.Default.Warning,
                iconBg = AmberSoft,
                iconTint = AmberWarm,
                points = listOf(
                    "Always check ingredient labels for major allergens: peanuts, tree nuts, milk, eggs, wheat, soy, fish, shellfish, and sesame.",
                    "Store allergen-free emergency rations in clearly labeled, sealed containers above allergen-containing foods.",
                    "Never share utensils or bowls between allergen-containing and allergen-free meals."
                )
            )

            SafetyTopicCard(
                title = "Power Outage Food Safety",
                icon = Icons.Default.HealthAndSafety,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                points = listOf(
                    "Keep refrigerator and freezer doors closed: an unopened fridge stays cold (~40°F / 4°C) for about 4 hours; a full freezer holds ~48 hours (24 hours if half-full).",
                    "Use appliance thermometers to check temperatures once power returns. Keep the fridge at 40°F (4°C) or below and freezer at 0°F (-18°C) or below.",
                    "Discard perishable foods (meat, poultry, fish, eggs, milk, and leftovers) held above 40°F (4°C) for 2 hours or more.",
                    "You may safely refreeze or cook frozen food if it still contains ice crystals or is at 40°F (4°C) or below.",
                    "Never taste food to determine if it is safe after a power outage — when in doubt, throw it out."
                )
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun SafetyTopicCard(
    title: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    points: List<String>
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                points.forEach { point ->
                    Text(
                        text = "• $point",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
