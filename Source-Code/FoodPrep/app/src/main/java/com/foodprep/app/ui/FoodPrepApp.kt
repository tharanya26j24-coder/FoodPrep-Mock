package com.foodprep.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.PreparationGuide
import com.foodprep.app.ui.screens.CategoryDetailScreen
import com.foodprep.app.ui.screens.ChecklistScreen
import com.foodprep.app.ui.screens.DashboardScreen
import com.foodprep.app.ui.screens.FavoritesScreen
import com.foodprep.app.ui.screens.FoodDetailScreen
import com.foodprep.app.ui.screens.FoodSafetyScreen
import com.foodprep.app.ui.screens.GuideDetailScreen
import com.foodprep.app.ui.screens.GuidesScreen
import com.foodprep.app.ui.screens.MealPlanningScreen
import com.foodprep.app.ui.screens.PantryScreen
import com.foodprep.app.ui.screens.RationCalculatorScreen
import com.foodprep.app.ui.screens.SettingsScreen
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.viewmodel.FoodPrepViewModel

enum class FoodPrepTab(
    val label: String,
    val icon: ImageVector
) {
    HOME("Home", Icons.Default.Home),
    CATEGORIES("Categories", Icons.Default.Category),
    FAVORITES("Favorites", Icons.Default.Bookmark),
    GUIDES("Guides", Icons.Default.MenuBook),
    SETTINGS("Settings", Icons.Default.Settings)
}

@Composable
fun FoodPrepApp(
    darkThemeEnabled: Boolean = false,
    onToggleDarkTheme: (Boolean) -> Unit = {},
    viewModel: FoodPrepViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val backStack = remember { mutableStateListOf(FoodPrepTab.HOME) }
    var selectedCategoryDetail by remember { mutableStateOf<FoodCategory?>(null) }
    var selectedFoodId by remember { mutableStateOf<String?>(null) }
    var showFoodSafety by remember { mutableStateOf(false) }
    var showMealPlan by remember { mutableStateOf(false) }
    var showChecklist by remember { mutableStateOf(false) }
    var showCalculator by remember { mutableStateOf(false) }
    var selectedGuide by remember { mutableStateOf<PreparationGuide?>(null) }
    val selectedFood = selectedFoodId?.let { id ->
        uiState.foodItems.find { it.id == id }
    }
    val currentTab = backStack.last()

    fun navigateTo(tab: FoodPrepTab) {
        selectedFoodId = null
        selectedCategoryDetail = null
        showFoodSafety = false
        showMealPlan = false
        showChecklist = false
        showCalculator = false
        selectedGuide = null
        if (currentTab == tab) return
        if (tab == FoodPrepTab.HOME) {
            backStack.clear()
            backStack.add(FoodPrepTab.HOME)
        } else {
            backStack.remove(tab)
            backStack.add(tab)
        }
    }

    // Back button closes overlay screens before popping tabs back to Home
    BackHandler(enabled = selectedFood != null || selectedGuide != null || showFoodSafety || showMealPlan || showChecklist || showCalculator || selectedCategoryDetail != null || backStack.size > 1) {
        when {
            selectedFood != null -> selectedFoodId = null
            selectedGuide != null -> selectedGuide = null
            showFoodSafety -> showFoodSafety = false
            showMealPlan -> showMealPlan = false
            showChecklist -> showChecklist = false
            showCalculator -> showCalculator = false
            selectedCategoryDetail != null -> selectedCategoryDetail = null
            backStack.size > 1 -> backStack.removeAt(backStack.lastIndex)
        }
    }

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
                        onClick = { navigateTo(tab) },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label, maxLines = 1) },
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
        when {
            selectedFood != null -> FoodDetailScreen(
                item = selectedFood,
                onBack = { selectedFoodId = null },
                onToggleFavorite = { viewModel.toggleFavorite(selectedFood.id) },
                onUpdateQuantity = { delta -> viewModel.updateFoodQuantity(selectedFood.id, delta) },
                onRemove = { viewModel.removeFoodItem(selectedFood.id) },
                modifier = Modifier.padding(innerPadding)
            )
            selectedGuide != null -> GuideDetailScreen(
                guide = selectedGuide!!,
                onBack = { selectedGuide = null },
                modifier = Modifier.padding(innerPadding)
            )
            showFoodSafety -> FoodSafetyScreen(
                onBack = { showFoodSafety = false },
                modifier = Modifier.padding(innerPadding)
            )
            showCalculator -> RationCalculatorScreen(
                uiState = uiState,
                onUpdatePlan = viewModel::updateRationPlan,
                modifier = Modifier.padding(innerPadding)
            )
            showChecklist -> ChecklistScreen(
                uiState = uiState,
                onToggleItem = viewModel::toggleChecklistItem,
                onAddItem = viewModel::addChecklistItem,
                modifier = Modifier.padding(innerPadding)
            )
            showMealPlan -> MealPlanningScreen(
                pantryItems = uiState.foodItems,
                onBack = { showMealPlan = false },
                modifier = Modifier.padding(innerPadding)
            )
            selectedCategoryDetail != null -> {
                val category = selectedCategoryDetail!!
                CategoryDetailScreen(
                    category = category,
                    items = uiState.foodItems.filter { it.category == category },
                    onBack = { selectedCategoryDetail = null },
                    onItemClick = { item -> selectedFoodId = item.id },
                    onToggleFavorite = viewModel::toggleFavorite,
                    modifier = Modifier.padding(innerPadding)
                )
            }
            else -> AnimatedContent(
                targetState = currentTab,
                transitionSpec = {
                    fadeIn(animationSpec = tween(220)) togetherWith
                        fadeOut(animationSpec = tween(180))
                },
                label = "FoodPrepTabTransition"
            ) { tab ->
                when (tab) {
                    FoodPrepTab.HOME -> DashboardScreen(
                        uiState = uiState,
                        onSearchQueryChange = viewModel::setSearchQuery,
                        onToggleFavorite = viewModel::toggleFavorite,
                        onCategoryClick = { category -> selectedCategoryDetail = category },
                        onItemClick = { item -> selectedFoodId = item.id },
                        modifier = Modifier.padding(innerPadding)
                    )
                    FoodPrepTab.CATEGORIES -> PantryScreen(
                        uiState = uiState,
                        onSearchQueryChange = viewModel::setSearchQuery,
                        onSelectCategory = viewModel::selectCategory,
                        onUpdateQuantity = viewModel::updateFoodQuantity,
                        onRemoveItem = viewModel::removeFoodItem,
                        onAddItem = viewModel::addFoodItem,
                        onItemClick = { item -> selectedFoodId = item.id },
                        modifier = Modifier.padding(innerPadding)
                    )
                    FoodPrepTab.FAVORITES -> FavoritesScreen(
                        uiState = uiState,
                        onToggleFavorite = viewModel::toggleFavorite,
                        onItemClick = { item -> selectedFoodId = item.id },
                        modifier = Modifier.padding(innerPadding)
                    )
                    FoodPrepTab.GUIDES -> GuidesScreen(
                        uiState = uiState,
                        onOpenFoodSafety = { showFoodSafety = true },
                        onOpenMealPlan = { showMealPlan = true },
                        onOpenChecklist = { showChecklist = true },
                        onOpenCalculator = { showCalculator = true },
                        onGuideClick = { guide -> selectedGuide = guide },
                        modifier = Modifier.padding(innerPadding)
                    )
                    FoodPrepTab.SETTINGS -> SettingsScreen(
                        uiState = uiState,
                        darkThemeEnabled = darkThemeEnabled,
                        onToggleDarkTheme = onToggleDarkTheme,
                        onResetChecklist = viewModel::resetChecklist,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
