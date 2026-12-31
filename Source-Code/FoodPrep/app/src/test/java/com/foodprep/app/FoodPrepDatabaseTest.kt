package com.foodprep.app

import com.foodprep.app.data.database.EmergencyFoodDatabase
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.data.model.FoodItem
import com.foodprep.app.data.repository.FoodPrepRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FoodPrepDatabaseTest {

    @Test
    fun emergencyDatabase_containsAtLeast30EntriesAcrossAll8Categories() {
        assertTrue(EmergencyFoodDatabase.entries.size >= 30)
        assertEquals(8, FoodCategory.entries.size)
        FoodCategory.entries.forEach { category ->
            val items = EmergencyFoodDatabase.byCategory(category)
            assertTrue("Category ${category.displayName} should have items", items.isNotEmpty())
        }
    }

    @Test
    fun emergencyDatabase_entriesHaveRequiredSafetyFields() {
        EmergencyFoodDatabase.entries.forEach { entry ->
            assertTrue(entry.name.isNotBlank())
            assertTrue(entry.description.isNotBlank())
            assertTrue(entry.storageInstructions.isNotBlank())
            assertTrue(entry.shelfLifeCondition.isNotBlank())
            assertTrue(entry.preparationSteps.isNotBlank())
            assertTrue(entry.requiredEquipment.isNotBlank())
        }
    }

    @Test
    fun repository_addUpdateAndRemoveFoodItem() {
        val repo = FoodPrepRepository(context = null)
        val initialCount = repo.foodItems.value.size

        val testItem = FoodItem(
            name = "Test Emergency Oats",
            category = FoodCategory.GRAINS,
            quantity = 2,
            unit = "bags",
            caloriesPerUnit = 1500,
            daysUntilExpiry = 365
        )
        repo.addFoodItem(testItem)
        assertEquals(initialCount + 1, repo.foodItems.value.size)

        // Update quantity
        repo.updateFoodQuantity(testItem.id, 3)
        val updated = repo.foodItems.value.find { it.id == testItem.id }
        assertNotNull(updated)
        assertEquals(5, updated?.quantity)

        // Delete item
        repo.removeFoodItem(testItem.id)
        assertEquals(initialCount, repo.foodItems.value.size)
    }

    @Test
    fun repository_toggleFavoriteUpdatesState() {
        val repo = FoodPrepRepository(context = null)
        val target = repo.foodItems.value.first()
        val wasFavorite = target.isFavorite

        repo.toggleFavorite(target.id)
        val toggled = repo.foodItems.value.first { it.id == target.id }
        assertEquals(!wasFavorite, toggled.isFavorite)
    }

    @Test
    fun repository_checklistToggleAddAndReset() {
        val repo = FoodPrepRepository(context = null)
        val firstTask = repo.checklistItems.value.first()
        val initialCompleted = firstTask.isCompleted

        repo.toggleChecklistItem(firstTask.id)
        assertEquals(!initialCompleted, repo.checklistItems.value.first { it.id == firstTask.id }.isCompleted)

        val beforeAdd = repo.checklistItems.value.size
        repo.addChecklistItem("Extra Flashlight Batteries", "Pack AA/AAA backups")
        assertEquals(beforeAdd + 1, repo.checklistItems.value.size)

        repo.resetChecklist()
        val resetTask = repo.checklistItems.value.find { it.title == firstTask.title }
        assertNotNull(resetTask)
        assertEquals(initialCompleted, resetTask?.isCompleted)
        assertFalse(repo.checklistItems.value.any { it.title == "Extra Flashlight Batteries" })
    }
}
