package com.foodprep.app.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.foodprep.app.ui.screens.ChecklistScreen
import com.foodprep.app.ui.screens.DashboardScreen
import com.foodprep.app.ui.screens.PantryScreen
import com.foodprep.app.ui.screens.RationCalculatorScreen
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.viewmodel.FoodPrepViewModel

private enum class FoodPrepTab(
    val label: String,
    val icon: ImageVector
) {
    DASHBOARD("Readiness", Icons.Default.Dashboard),
    PANTRY("Pantry", Icons.Default.Inventory2),
    CALCULATOR("Rations", Icons.Default.Calculate),
    CHECKLIST("Checklist", Icons.Default.Checklist)
}

@Composable
fun FoodPrepApp(
    viewModel: FoodPrepViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var currentTab by remember { mutableStateOf(FoodPrepTab.DASHBOARD) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(
                containerColor = PureWhite,
                tonalElevation = 4.dp
            ) {
                FoodPrepTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentTab == tab,
                        onClick = { currentTab = tab },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ForestGreen,
                            selectedTextColor = ForestGreen,
                            indicatorColor = SoftSage
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        AnimatedContent(
            targetState = currentTab,
            transitionSpec = {
                fadeIn(animationSpec = tween(220)) togetherWith
                    fadeOut(animationSpec = tween(180))
            },
            label = "FoodPrepTabTransition"
        ) { tab ->
            when (tab) {
                FoodPrepTab.DASHBOARD -> DashboardScreen(
                    uiState = uiState,
                    onSearchQueryChange = viewModel::setSearchQuery,
                    onToggleFavorite = viewModel::toggleFavorite,
                    onCategoryClick = { category ->
                        viewModel.selectCategory(category)
                        currentTab = FoodPrepTab.PANTRY
                    },
                    modifier = Modifier.padding(innerPadding)
                )
                FoodPrepTab.PANTRY -> PantryScreen(
                    uiState = uiState,
                    onSearchQueryChange = viewModel::setSearchQuery,
                    onSelectCategory = viewModel::selectCategory,
                    onUpdateQuantity = viewModel::updateFoodQuantity,
                    onRemoveItem = viewModel::removeFoodItem,
                    onAddItem = viewModel::addFoodItem,
                    modifier = Modifier.padding(innerPadding)
                )
                FoodPrepTab.CALCULATOR -> RationCalculatorScreen(
                    uiState = uiState,
                    onUpdatePlan = viewModel::updateRationPlan,
                    modifier = Modifier.padding(innerPadding)
                )
                FoodPrepTab.CHECKLIST -> ChecklistScreen(
                    uiState = uiState,
                    onToggleItem = viewModel::toggleChecklistItem,
                    onAddItem = viewModel::addChecklistItem,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
