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
import com.foodprep.app.data.model.PreparationGuide
import com.foodprep.app.ui.components.StorageMethodIllustration
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuideDetailScreen(
    guide: PreparationGuide,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (requiredSupplies, safetyPrecaution) = when (guide.tag) {
        "Dry Storage" -> "Airtight food-grade containers, camp stove/pot (for cooking guides), dry pantry shelf" to
            "Keep away from moisture, heat, and pests. Always ventilate well when using a camp stove."
        "Refrigeration" -> "Appliance thermometer, insulated cooler, ice packs" to
            "Keep fridge at 40°F (4°C) or below. Discard perishables held above 40°F for 2+ hours."
        "Freezing" -> "Freezer thermometer, airtight freezer bags, insulation" to
            "Maintain 0°F (-18°C) or below. Refreeze only if ice crystals remain or food is 40°F or colder."
        "Water" -> "Sealed food-grade water jugs, purification tablets or filter, clean cup" to
            "Never drink cloudy or untreated water. Store away from fuels, cleaners, and direct sunlight."
        "Safety" -> "Hand soap, sanitizer (60%+ alcohol), disinfecting wipes, manual can opener" to
            "Wash hands before handling food and discard swollen, rusted, or leaking cans immediately."
        else -> "No-cook rations, manual can opener, spoon, sealed drinking water" to
            "Wipe can lids clean before opening and never taste food to determine if it is safe."
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Guide Details", color = ForestGreen) },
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
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StorageMethodIllustration(tag = guide.tag)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SoftSage
                        ) {
                            Text(
                                text = "${guide.tag} • ${guide.duration}",
                                style = MaterialTheme.typography.labelLarge,
                                color = ForestGreen,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = guide.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = ForestGreen,
                            fontWeight = FontWeight.Bold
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
                        text = "Instructions",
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
                        text = "Required Supplies",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = requiredSupplies,
                        style = MaterialTheme.typography.bodyMedium,
                        color = FreshGreen
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AmberSoft),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Safety Precautions",
                        style = MaterialTheme.typography.titleMedium,
                        color = AmberWarm,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = safetyPrecaution,
                        style = MaterialTheme.typography.bodyMedium,
                        color = AmberWarm
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
