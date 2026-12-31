package com.foodprep.app.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.foodprep.app.data.model.ChecklistItem
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.data.model.PreparationGuide
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FoodPrepRepository(context: Context? = null) {

    private val prefs: SharedPreferences? =
        context?.applicationContext?.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _foodItems = MutableStateFlow(loadInitialFoodItems())
    val foodItems: StateFlow<List<FoodItem>> = _foodItems.asStateFlow()

    private val _checklistItems = MutableStateFlow(loadInitialChecklistItems())
    val checklistItems: StateFlow<List<ChecklistItem>> = _checklistItems.asStateFlow()

    private val _preparationGuides = MutableStateFlow(defaultPreparationGuides())
    val preparationGuides: StateFlow<List<PreparationGuide>> = _preparationGuides.asStateFlow()

    private fun loadInitialFoodItems(): List<FoodItem> {
        val defaults = defaultFoodItems()
        val savedNames = prefs?.getStringSet(KEY_FAVORITES, null) ?: return defaults
        return defaults.map { item ->
            item.copy(isFavorite = savedNames.contains(item.name))
        }
    }

    private fun loadInitialChecklistItems(): List<ChecklistItem> {
        val defaults = defaultChecklistItems()
        val savedCompleted = prefs?.getStringSet(KEY_COMPLETED_CHECKLIST, null) ?: return defaults
        return defaults.map { item ->
            item.copy(isCompleted = savedCompleted.contains(item.title))
        }
    }

    private fun persistFavorites(items: List<FoodItem>) {
        val favoriteNames = items.filter { it.isFavorite }.map { it.name }.toSet()
        prefs?.edit()?.putStringSet(KEY_FAVORITES, favoriteNames)?.apply()
    }

    private fun persistChecklist(items: List<ChecklistItem>) {
        val completedTitles = items.filter { it.isCompleted }.map { it.title }.toSet()
        prefs?.edit()?.putStringSet(KEY_COMPLETED_CHECKLIST, completedTitles)?.apply()
    }

    fun toggleFavorite(id: String) {
        _foodItems.update { current ->
            val updated = current.map { item ->
                if (item.id == id) item.copy(isFavorite = !item.isFavorite) else item
            }
            persistFavorites(updated)
            updated
        }
    }

    companion object {
        private const val PREFS_NAME = "foodprep_prefs"
        private const val KEY_FAVORITES = "favorite_food_names"
        private const val KEY_COMPLETED_CHECKLIST = "completed_checklist_titles"
    }

    fun addFoodItem(item: FoodItem) {
        _foodItems.update { current -> listOf(item) + current }
    }

    fun updateFoodQuantity(id: String, delta: Int) {
        _foodItems.update { current ->
            current.mapNotNull { item ->
                if (item.id == id) {
                    val newQty = (item.quantity + delta).coerceAtLeast(0)
                    if (newQty == 0) null else item.copy(quantity = newQty)
                } else {
                    item
                }
            }
        }
    }

    fun removeFoodItem(id: String) {
        _foodItems.update { current -> current.filterNot { it.id == id } }
    }

    fun toggleChecklistItem(id: String) {
        _checklistItems.update { current ->
            val updated = current.map { item ->
                if (item.id == id) item.copy(isCompleted = !item.isCompleted) else item
            }
            persistChecklist(updated)
            updated
        }
    }

    fun resetChecklist() {
        prefs?.edit()?.remove(KEY_COMPLETED_CHECKLIST)?.apply()
        _checklistItems.value = defaultChecklistItems()
    }

    fun addChecklistItem(title: String, description: String) {
        if (title.isBlank()) return
        val newItem = ChecklistItem(
            title = title.trim(),
            description = description.trim()
        )
        _checklistItems.update { current -> listOf(newItem) + current }
    }

    private fun defaultFoodItems(): List<FoodItem> = listOf(
        FoodItem(
            name = "Long-Grain White Rice",
            category = FoodCategory.GRAINS,
            quantity = 4,
            unit = "kg bags",
            caloriesPerUnit = 3600,
            daysUntilExpiry = 720,
            notes = "Stored in airtight mylar bags",
            isFavorite = true
        ),
        FoodItem(
            name = "Emergency Drinking Water",
            category = FoodCategory.WATER,
            quantity = 12,
            unit = "2L bottles",
            caloriesPerUnit = 0,
            daysUntilExpiry = 365,
            notes = "Keep in cool dark place",
            isFavorite = true
        ),
        FoodItem(
            name = "Canned Black Beans",
            category = FoodCategory.BEANS_LEGUMES,
            quantity = 10,
            unit = "cans",
            caloriesPerUnit = 420,
            daysUntilExpiry = 180,
            notes = "Ready-to-eat plant protein and fiber"
        ),
        FoodItem(
            name = "Dried Red Lentils",
            category = FoodCategory.BEANS_LEGUMES,
            quantity = 3,
            unit = "kg bags",
            caloriesPerUnit = 3500,
            daysUntilExpiry = 730,
            notes = "Quick-cooking staple with long shelf life"
        ),
        FoodItem(
            name = "Canned Vegetable Soup",
            category = FoodCategory.CANNED_GOODS,
            quantity = 6,
            unit = "cans",
            caloriesPerUnit = 260,
            daysUntilExpiry = 420,
            notes = "Comforting meal that requires minimal heating"
        ),
        FoodItem(
            name = "Powdered Whole Milk",
            category = FoodCategory.DAIRY_ALT,
            quantity = 2,
            unit = "tins",
            caloriesPerUnit = 2100,
            daysUntilExpiry = 540,
            notes = "Just add clean water for drinks or cooking"
        ),
        FoodItem(
            name = "Peanut Butter",
            category = FoodCategory.PROTEIN,
            quantity = 3,
            unit = "jars",
            caloriesPerUnit = 2800,
            daysUntilExpiry = 25,
            notes = "Rotate soon"
        ),
        FoodItem(
            name = "High-Calorie Ration Bars",
            category = FoodCategory.SNACKS,
            quantity = 6,
            unit = "packs",
            caloriesPerUnit = 2400,
            daysUntilExpiry = 1460
        ),
        FoodItem(
            name = "Canned Tuna in Oil",
            category = FoodCategory.PROTEIN,
            quantity = 8,
            unit = "cans",
            caloriesPerUnit = 320,
            daysUntilExpiry = 210
        ),
        FoodItem(
            name = "Oral Rehydration Salts",
            category = FoodCategory.MEDICAL_NUTRITION,
            quantity = 15,
            unit = "sachets",
            caloriesPerUnit = 45,
            daysUntilExpiry = 540
        )
    )

    private fun defaultChecklistItems(): List<ChecklistItem> = listOf(
        ChecklistItem(
            title = "Food Supplies (3–14 Day Stock)",
            description = "Pack non-perishable grains, canned goods, protein, and no-cook ration bars",
            isCompleted = true
        ),
        ChecklistItem(
            title = "Drinking Water Reserve",
            description = "Store at least 1 gallon (3.8L) of sealed water per person per day",
            isCompleted = true
        ),
        ChecklistItem(
            title = "Water Purification Tablets / Filter",
            description = "Verify sealed packaging and pack backup water disinfection supplies",
            isCompleted = false
        ),
        ChecklistItem(
            title = "Airtight Storage & FIFO Rotation",
            description = "Store dry goods off the floor in cool, dark containers and rotate older items forward",
            isCompleted = false
        ),
        ChecklistItem(
            title = "Manual Can Opener & Utensils",
            description = "Verify at least 2 manual can openers, spoons, forks, and food-safe wipes",
            isCompleted = true
        ),
        ChecklistItem(
            title = "Portable Camp Stove & Fuel",
            description = "Test igniter outdoors and confirm 2+ backup fuel canisters",
            isCompleted = false
        ),
        ChecklistItem(
            title = "Dietary & Allergen Needs",
            description = "Include labeled allergen-free, infant, senior, or medical nutrition items as needed",
            isCompleted = false
        ),
        ChecklistItem(
            title = "72-Hour Go-Bag Rations",
            description = "Keep lightweight, no-cook rations ready for rapid evacuation",
            isCompleted = false
        )
    )

    private fun defaultPreparationGuides(): List<PreparationGuide> = listOf(
        PreparationGuide(
            title = "Dry Storage Best Practices",
            duration = "4 min read",
            summary = "Store grains, beans, and canned goods in a cool (50–70°F / 10–21°C), dark, dry area off the floor in airtight food-grade containers to block moisture and pests.",
            tag = "Dry Storage"
        ),
        PreparationGuide(
            title = "Refrigeration Safety During Outages",
            duration = "3 min read",
            summary = "Keep the refrigerator at 40°F (4°C) or below. Keep doors closed—an unopened fridge stays cold for about 4 hours during a power outage.",
            tag = "Refrigeration"
        ),
        PreparationGuide(
            title = "Freezing & Thawing Guide",
            duration = "3 min read",
            summary = "Maintain freezers at 0°F (-18°C) or below. A full freezer holds temperature for ~48 hours (24 hours if half-full) if left unopened.",
            tag = "Freezing"
        ),
        PreparationGuide(
            title = "Safe Water Storage & Purification",
            duration = "4 min read",
            summary = "Store 1 gallon (3.8L) per person per day in sealed food-grade containers away from chemicals, heat, and sunlight. Rotate stored water regularly.",
            tag = "Water"
        ),
        PreparationGuide(
            title = "Moisture & Contamination Prevention",
            duration = "3 min read",
            summary = "Use FIFO (first-in, first-out) rotation. Discard swollen, leaking, or deeply dented cans, and keep raw foods separated from ready-to-eat items.",
            tag = "Safety"
        ),
        PreparationGuide(
            title = "No-Cook Meal Preparation",
            duration = "3 min read",
            summary = "1. Wipe can lids clean before opening.\n" +
                "2. Drain canned beans or tuna if desired.\n" +
                "3. Combine directly in one bowl or on crackers.\n" +
                "4. Pair with peanut butter or ration bars for balanced energy.",
            tag = "Starter"
        ),
        PreparationGuide(
            title = "Basic Emergency Cooking Methods",
            duration = "4 min read",
            summary = "1. Always cook outdoors or in a well-ventilated space when using camp stoves.\n" +
                "2. Place stove on a flat, non-flammable surface away from tents or drapes.\n" +
                "3. Keep pot lids on to boil faster and conserve fuel.\n" +
                "4. Simmer grains and lentils gently until fully tender.",
            tag = "Dry Storage"
        ),
        PreparationGuide(
            title = "Water-Saving Prep Techniques",
            duration = "3 min read",
            summary = "1. Reuse pasta or vegetable cooking water as a base for soups or stews.\n" +
                "2. Soak dry oats or lentils ahead of time to reduce boiling time and water loss.\n" +
                "3. Eat directly from cans or foil pouches to minimize dishwashing.\n" +
                "4. Wipe utensils with a clean towel or food-safe wipe before rinsing.",
            tag = "Water"
        ),
        PreparationGuide(
            title = "72-Hour Emergency Kit Basics",
            duration = "5 min read",
            summary = "Pack 3 days of no-cook calories, sealed water, electrolyte packets, and a manual can opener.",
            tag = "Starter"
        )
    )
}
