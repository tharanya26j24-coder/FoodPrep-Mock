package com.foodprep.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.foodprep.app.notifications.ReminderHelper
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.viewmodel.FoodPrepUiState

@Composable
fun SettingsScreen(
    uiState: FoodPrepUiState,
    darkThemeEnabled: Boolean,
    onToggleDarkTheme: (Boolean) -> Unit,
    onResetChecklist: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showResetDialog by remember { mutableStateOf(false) }
    var foodReminderEnabled by remember { mutableStateOf(ReminderHelper.isFoodReminderEnabled(context)) }
    var waterReminderEnabled by remember { mutableStateOf(ReminderHelper.isWaterReminderEnabled(context)) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            if (foodReminderEnabled) ReminderHelper.setFoodReminder(context, true)
            if (waterReminderEnabled) ReminderHelper.setWaterReminder(context, true)
        }
    }

    fun requestNotificationPermissionIfNeeded(onGranted: () -> Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            onGranted()
        }
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            color = ForestGreen
        )

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dark Mode",
                        style = MaterialTheme.typography.titleMedium,
                        color = ForestGreen
                    )
                    Text(
                        text = "Switch between warm cream light theme and dark theme",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = darkThemeEnabled,
                    onCheckedChange = onToggleDarkTheme,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = PureWhite,
                        checkedTrackColor = FreshGreen,
                        uncheckedTrackColor = SoftSage
                    )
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Current Household Plan",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "People: ${uiState.rationPlan.peopleCount}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Target Days: ${uiState.rationPlan.targetDays}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Daily Goal: ${uiState.rationPlan.caloriesPerPersonPerDay} kcal / person",
                    style = MaterialTheme.typography.bodyMedium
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Offline Reminders",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Food Supply Check", style = MaterialTheme.typography.bodyLarge, color = ForestGreen)
                        Text("Monthly offline reminder to inspect & rotate food", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(
                        checked = foodReminderEnabled,
                        onCheckedChange = { enabled ->
                            foodReminderEnabled = enabled
                            if (enabled) {
                                requestNotificationPermissionIfNeeded {
                                    ReminderHelper.setFoodReminder(context, true)
                                }
                            } else {
                                ReminderHelper.setFoodReminder(context, false)
                            }
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = PureWhite,
                            checkedTrackColor = FreshGreen,
                            uncheckedTrackColor = SoftSage
                        )
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Drinking Water Check", style = MaterialTheme.typography.bodyLarge, color = ForestGreen)
                        Text("Monthly offline reminder to check water reserves", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(
                        checked = waterReminderEnabled,
                        onCheckedChange = { enabled ->
                            waterReminderEnabled = enabled
                            if (enabled) {
                                requestNotificationPermissionIfNeeded {
                                    ReminderHelper.setWaterReminder(context, true)
                                }
                            } else {
                                ReminderHelper.setWaterReminder(context, false)
                            }
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = PureWhite,
                            checkedTrackColor = FreshGreen,
                            uncheckedTrackColor = SoftSage
                        )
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Data Management",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "Reset all readiness checklist tasks back to their default state.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedButton(
                    onClick = { showResetDialog = true },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reset Checklist Data")
                }
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SoftSage),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "About FoodPrep",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "Version 1.0.0 • Emergency Food Preparation & Readiness for Android",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestGreen
                )
                Text(
                    text = "Built with Kotlin & Jetpack Compose for fast, offline-first emergency planning.",
                    style = MaterialTheme.typography.bodySmall,
                    color = FreshGreen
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Privacy Details",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "FoodPrep works 100% offline. Your favorites and checklist progress are stored locally on your device using Android SharedPreferences. No personal data is collected, tracked, or sent to any external server.",
                    style = MaterialTheme.typography.bodySmall,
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Food Safety Disclaimer",
                    style = MaterialTheme.typography.titleMedium,
                    color = ForestGreen
                )
                Text(
                    text = "Information in FoodPrep is for general emergency preparedness reference only and does not replace official guidance from USDA, CDC, FDA, or Ready.gov. Always inspect packaging, seals, and manufacturer labels before consuming any food. When in doubt, throw it out.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Checklist Data?") },
            text = {
                Text("This will reset your saved checklist progress back to the default tasks.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetChecklist()
                        showResetDialog = false
                    }
                ) {
                    Text("Reset", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
