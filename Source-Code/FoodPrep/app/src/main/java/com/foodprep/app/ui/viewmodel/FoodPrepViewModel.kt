package com.foodprep.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.foodprep.app.data.database.EmergencyFoodDatabase
import com.foodprep.app.data.model.ChecklistItem
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.data.model.PreparationGuide
import com.foodprep.app.data.model.RationPlan
import com.foodprep.app.data.model.ReadinessSummary
import com.foodprep.app.data.repository.FoodPrepRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlin.math.roundToInt

data class FoodPrepUiState(
    val foodItems: List<FoodItem> = emptyList(),
    val checklistItems: List<ChecklistItem> = emptyList(),
    val preparationGuides: List<PreparationGuide> = emptyList(),
    val rationPlan: RationPlan = RationPlan(),
    val selectedCategory: FoodCategory? = null,
    val searchQuery: String = "",
    val summary: ReadinessSummary = ReadinessSummary(
        totalItems = 0,
        totalCaloriesAvailable = 0,
        daysCovered = 0,
        expiringSoonCount = 0,
        checklistCompletionPercent = 0,
        readinessScore = 0
    )
) {
    val favoriteItems: List<FoodItem>
        get() = foodItems.filter { it.isFavorite }

    val filteredFoodItems: List<FoodItem>
        get() = foodItems.filter { item ->
            val matchesCategory = selectedCategory == null || item.category == selectedCategory
            if (searchQuery.isBlank()) return@filter matchesCategory
            val q = searchQuery.trim()
            val dbEntry = EmergencyFoodDatabase.entries.find {
                it.name.equals(item.name, ignoreCase = true)
            }
            val matchesQuery = item.name.contains(q, ignoreCase = true) ||
                item.category.displayName.contains(q, ignoreCase = true) ||
                item.notes.contains(q, ignoreCase = true) ||
                (dbEntry?.description?.contains(q, ignoreCase = true) == true) ||
                (dbEntry?.storageInstructions?.contains(q, ignoreCase = true) == true) ||
                (dbEntry?.preparationSteps?.contains(q, ignoreCase = true) == true)
            matchesCategory && matchesQuery
        }
}

class FoodPrepViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = FoodPrepRepository(application.applicationContext)

    private val _rationPlan = MutableStateFlow(RationPlan())
    private val _selectedCategory = MutableStateFlow<FoodCategory?>(null)
    private val _searchQuery = MutableStateFlow("")

    val uiState: StateFlow<FoodPrepUiState> = combine(
        repository.foodItems,
        repository.checklistItems,
        repository.preparationGuides,
        _rationPlan,
        _selectedCategory
    ) { items, checklist, guides, plan, category ->
        val totalCalories = items.sumOf { it.totalCalories }
        val dailyNeed = (plan.peopleCount * plan.caloriesPerPersonPerDay).coerceAtLeast(1)
        val daysCovered = totalCalories / dailyNeed
        val expiringSoon = items.count { it.isExpiringSoon }
        val completedChecklist = checklist.count { it.isCompleted }
        val checklistPct = if (checklist.isEmpty()) 0 else {
            ((completedChecklist.toFloat() / checklist.size) * 100).roundToInt()
        }

        val calorieCoverageRatio = (totalCalories.toFloat() / plan.totalCaloriesNeeded.coerceAtLeast(1))
            .coerceIn(0f, 1f)
        val readinessScore = ((calorieCoverageRatio * 70f) + (checklistPct * 0.3f)).roundToInt()
            .coerceIn(0, 100)

        FoodPrepUiState(
            foodItems = items,
            checklistItems = checklist,
            preparationGuides = guides,
            rationPlan = plan,
            selectedCategory = category,
            searchQuery = _searchQuery.value,
            summary = ReadinessSummary(
                totalItems = items.sumOf { it.quantity },
                totalCaloriesAvailable = totalCalories,
                daysCovered = daysCovered,
                expiringSoonCount = expiringSoon,
                checklistCompletionPercent = checklistPct,
                readinessScore = readinessScore
            )
        )
    }.combine(_searchQuery) { state, query ->
        state.copy(searchQuery = query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FoodPrepUiState()
    )

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: FoodCategory?) {
        _selectedCategory.value = category
    }

    fun addFoodItem(
        name: String,
        category: FoodCategory,
        quantity: Int,
        unit: String,
        caloriesPerUnit: Int,
        daysUntilExpiry: Int,
        notes: String
    ) {
        if (name.isBlank() || quantity <= 0) return
        repository.addFoodItem(
            FoodItem(
                name = name.trim(),
                category = category,
                quantity = quantity,
                unit = unit.ifBlank { "units" }.trim(),
                caloriesPerUnit = caloriesPerUnit.coerceAtLeast(0),
                daysUntilExpiry = daysUntilExpiry.coerceAtLeast(0),
                notes = notes.trim()
            )
        )
    }

    fun updateFoodQuantity(id: String, delta: Int) {
        repository.updateFoodQuantity(id, delta)
    }

    fun removeFoodItem(id: String) {
        repository.removeFoodItem(id)
    }

    fun toggleFavorite(id: String) {
        repository.toggleFavorite(id)
    }

    fun toggleChecklistItem(id: String) {
        repository.toggleChecklistItem(id)
    }

    fun resetChecklist() {
        repository.resetChecklist()
    }

    fun addChecklistItem(title: String, description: String) {
        repository.addChecklistItem(title, description)
    }

    fun updateRationPlan(peopleCount: Int, targetDays: Int, caloriesPerDay: Int) {
        _rationPlan.update {
            it.copy(
                peopleCount = peopleCount.coerceIn(1, 50),
                targetDays = targetDays.coerceIn(1, 365),
                caloriesPerPersonPerDay = caloriesPerDay.coerceIn(1000, 4500)
            )
        }
    }
}
