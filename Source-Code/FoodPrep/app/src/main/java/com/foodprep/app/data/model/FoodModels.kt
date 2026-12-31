package com.foodprep.app.data.model

import java.util.UUID

enum class FoodCategory(val displayName: String) {
    GRAINS("Grains & Pasta"),
    CANNED_GOODS("Canned Goods"),
    WATER("Water & Hydration"),
    PROTEIN("Protein & Meat"),
    BEANS_LEGUMES("Beans & Legumes"),
    DAIRY_ALT("Dairy & Alternatives"),
    SNACKS("Energy & Rations"),
    MEDICAL_NUTRITION("Electrolytes & Aid")
}

data class FoodItem(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val category: FoodCategory,
    val quantity: Int,
    val unit: String,
    val caloriesPerUnit: Int,
    val daysUntilExpiry: Int,
    val notes: String = "",
    val isFavorite: Boolean = false
) {
    val totalCalories: Int
        get() = quantity * caloriesPerUnit

    val isExpiringSoon: Boolean
        get() = daysUntilExpiry <= 30

    val isExpired: Boolean
        get() = daysUntilExpiry <= 0
}

data class PreparationGuide(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val duration: String,
    val summary: String,
    val tag: String
)

data class EmergencyFoodEntry(
    val id: String,
    val name: String,
    val category: FoodCategory,
    val description: String,
    val storageInstructions: String,
    val shelfLifeCondition: String,
    val preparationSteps: String,
    val requiredEquipment: String
)

data class ChecklistItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
)

data class RationPlan(
    val peopleCount: Int = 2,
    val targetDays: Int = 14,
    val caloriesPerPersonPerDay: Int = 2000,
    val waterLitersPerPersonPerDay: Double = 3.5
) {
    val totalCaloriesNeeded: Int
        get() = peopleCount * targetDays * caloriesPerPersonPerDay

    val totalWaterLitersNeeded: Double
        get() = peopleCount * targetDays * waterLitersPerPersonPerDay
}

data class ReadinessSummary(
    val totalItems: Int,
    val totalCaloriesAvailable: Int,
    val daysCovered: Int,
    val expiringSoonCount: Int,
    val checklistCompletionPercent: Int,
    val readinessScore: Int
)
