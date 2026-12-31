package com.foodprep.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.data.model.PreparationGuide
import com.foodprep.app.ui.components.CategoryBadgeIcon
import com.foodprep.app.ui.components.EmergencyKitIllustration
import com.foodprep.app.ui.components.FoodPrepLogo
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.MintFresh
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCream
import com.foodprep.app.ui.theme.WarmCreamCard
import com.foodprep.app.ui.viewmodel.FoodPrepUiState

@Composable
fun DashboardScreen(
    uiState: FoodPrepUiState,
    onSearchQueryChange: (String) -> Unit = {},
    onToggleFavorite: (String) -> Unit = {},
    onCategoryClick: (FoodCategory) -> Unit = {},
    onItemClick: (FoodItem) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val summary = uiState.summary
    val plan = uiState.rationPlan
    val query = uiState.searchQuery.trim()
    val featuredFoods = if (query.isBlank()) {
        uiState.foodItems.take(5)
    } else {
        uiState.filteredFoodItems
    }
    val favoriteFoods = uiState.favoriteItems
    val filteredGuides = if (query.isBlank()) {
        uiState.preparationGuides
    } else {
        uiState.preparationGuides.filter {
            it.title.contains(query, ignoreCase = true) ||
                it.summary.contains(query, ignoreCase = true) ||
                it.tag.contains(query, ignoreCase = true)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Brand Logo + Welcome Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FoodPrepLogo()
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Welcome to FoodPrep",
                        style = MaterialTheme.typography.titleLarge,
                        color = ForestGreen
                    )
                    Text(
                        text = "Stay stocked. Stay ready.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Functional Search Bar
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = onSearchQueryChange,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = ForestGreen
                )
            },
            trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear Search",
                            tint = ForestGreen
                        )
                    }
                }
            },
            placeholder = { Text("Search emergency foods or guides...") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PureWhite,
                unfocusedContainerColor = PureWhite,
                focusedBorderColor = FreshGreen,
                unfocusedBorderColor = WarmCreamCard
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Emergency Readiness Overview Card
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
                                text = "Readiness Overview",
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
                        text = "${plan.peopleCount} people • ${plan.targetDays}-day goal • ${summary.totalCaloriesAvailable} kcal stored",
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmCream
                    )
                }
            }
        }

        // Preparation Status Card (Completed vs Pending Tasks)
        val completedTasks = uiState.checklistItems.count { it.isCompleted }
        val pendingTasks = uiState.checklistItems.size - completedTasks
        val statusLabel = when {
            summary.readinessScore >= 80 -> "Well Prepared"
            summary.readinessScore >= 50 -> "In Progress"
            else -> "Needs Prep"
        }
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Preparation Status",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen,
                        fontWeight = FontWeight.SemiBold
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (summary.readinessScore >= 80) SoftSage else AmberSoft
                    ) {
                        Text(
                            text = statusLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (summary.readinessScore >= 80) ForestGreen else AmberWarm,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Completed: $completedTasks tasks",
                        style = MaterialTheme.typography.bodySmall,
                        color = FreshGreen,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Pending: $pendingTasks tasks",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberWarm,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "${summary.checklistCompletionPercent}%",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Dynamic Recommendations Based on Incomplete Checklist Items
        val pendingList = uiState.checklistItems.filterNot { it.isCompleted }.take(3)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SoftSage),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (pendingList.isEmpty()) "All Checklist Tasks Complete!" else "Recommended Next Steps",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen,
                    fontWeight = FontWeight.SemiBold
                )
                if (pendingList.isEmpty()) {
                    Text(
                        text = "Great job! Continue rotating stored food and water regularly to stay ready.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestGreen
                    )
                } else {
                    pendingList.forEach { task ->
                        Text(
                            text = "• ${task.title} — ${task.description}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestGreen
                        )
                    }
                }
                Text(
                    text = "Supply Rule: Plan ~${plan.peopleCount * plan.targetDays * 4}L water & ${plan.totalCaloriesNeeded} kcal for ${plan.peopleCount} people over ${plan.targetDays} days.",
                    style = MaterialTheme.typography.labelLarge,
                    color = FreshGreen
                )
            }
        }

        // Quick Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "Days",
                value = "${summary.daysCovered}d",
                icon = Icons.Default.LocalFireDepartment,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Rations",
                value = "${summary.totalItems}",
                icon = Icons.Default.Inventory2,
                iconBg = SoftSage,
                iconTint = FreshGreen,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Tasks",
                value = "${summary.checklistCompletionPercent}%",
                icon = Icons.Default.CheckCircle,
                iconBg = SoftSage,
                iconTint = ForestGreen,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Alerts",
                value = "${summary.expiringSoonCount}",
                icon = Icons.Default.Warning,
                iconBg = if (summary.expiringSoonCount > 0) AmberSoft else SoftSage,
                iconTint = if (summary.expiringSoonCount > 0) AmberWarm else ForestGreen,
                modifier = Modifier.weight(1f)
            )
        }

        // Food Categories Section
        SectionHeader(title = "Food Categories")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FoodCategory.entries.forEach { category ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PureWhite,
                    tonalElevation = 1.dp,
                    shadowElevation = 1.dp,
                    modifier = Modifier.clickable { onCategoryClick(category) }
                ) {
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                            .width(88.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CategoryBadgeIcon(category = category)
                        Text(
                            text = category.displayName.substringBefore(" "),
                            style = MaterialTheme.typography.labelLarge,
                            color = ForestGreen,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Featured Emergency Foods
        SectionHeader(
            title = if (query.isBlank()) "Featured Emergency Foods" else "Matching Foods (${featuredFoods.size})"
        )
        if (featuredFoods.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = WarmCreamCard),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "No matching emergency foods found for \"$query\". Try another name, category, or keyword.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                featuredFoods.forEach { item ->
                    FeaturedFoodCard(
                        item = item,
                        onClick = { onItemClick(item) },
                        onToggleFavorite = { onToggleFavorite(item.id) }
                    )
                }
            }
        }

        // Favorites Preview
        SectionHeader(title = "Favorites Preview")
        if (favoriteFoods.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = WarmCreamCard),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Tap the bookmark icon on any food item to save it here.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                favoriteFoods.take(3).forEach { item ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryBadgeIcon(category = item.category)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ForestGreen
                                )
                                Text(
                                    text = "${item.quantity} ${item.unit} • ${item.totalCalories} kcal",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(onClick = { onToggleFavorite(item.id) }) {
                                Icon(
                                    imageVector = Icons.Default.Bookmark,
                                    contentDescription = "Remove Favorite",
                                    tint = FreshGreen
                                )
                            }
                        }
                    }
                }
            }
        }

        // Preparation Guides
        SectionHeader(title = "Preparation Guides")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            filteredGuides.forEach { guide ->
                GuideCard(guide = guide)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = ForestGreen,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun FeaturedFoodCard(
    item: FoodItem,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.width(190.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryBadgeIcon(category = item.category)
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (item.isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Toggle Favorite",
                        tint = if (item.isFavorite) FreshGreen else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleMedium,
                color = ForestGreen,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${item.quantity} ${item.unit} • ${item.totalCalories} kcal",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (item.isExpiringSoon) AmberSoft else SoftSage
            ) {
                Text(
                    text = if (item.isExpiringSoon) "Rotate in ${item.daysUntilExpiry}d" else "${item.daysUntilExpiry}d shelf life",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (item.isExpiringSoon) AmberWarm else ForestGreen,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun GuideCard(guide: PreparationGuide) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SoftSage),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = guide.tag,
                    tint = ForestGreen
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = guide.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = guide.duration,
                        style = MaterialTheme.typography.bodySmall,
                        color = FreshGreen
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = guide.summary,
                    style = MaterialTheme.typography.bodySmall,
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
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = ForestGreen
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
