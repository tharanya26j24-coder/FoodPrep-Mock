package com.foodprep.app.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

object ReminderHelper {

    private const val PREFS_NAME = "foodprep_prefs"
    private const val KEY_FOOD_REMINDER = "food_reminder_enabled"
    private const val KEY_WATER_REMINDER = "water_reminder_enabled"

    const val FOOD_REMINDER_ID = 1001
    const val WATER_REMINDER_ID = 1002

    fun isFoodReminderEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_FOOD_REMINDER, false)

    fun isWaterReminderEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_WATER_REMINDER, false)

    fun setFoodReminder(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_FOOD_REMINDER, enabled).apply()
        if (enabled) {
            scheduleReminder(
                context = context,
                requestCode = FOOD_REMINDER_ID,
                title = "Check Emergency Food Supplies",
                message = "Inspect seals, rotate older items forward (FIFO), and restock any low rations.",
                intervalMillis = AlarmManager.INTERVAL_DAY * 30
            )
        } else {
            cancelReminder(context, FOOD_REMINDER_ID)
        }
    }

    fun setWaterReminder(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_WATER_REMINDER, enabled).apply()
        if (enabled) {
            scheduleReminder(
                context = context,
                requestCode = WATER_REMINDER_ID,
                title = "Check Drinking Water Reserves",
                message = "Confirm you have 1 gallon (3.8L) per person per day and rotate sealed containers.",
                intervalMillis = AlarmManager.INTERVAL_DAY * 30
            )
        } else {
            cancelReminder(context, WATER_REMINDER_ID)
        }
    }

    private fun scheduleReminder(
        context: Context,
        requestCode: Int,
        title: String,
        message: String,
        intervalMillis: Long
    ) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(ReminderReceiver.EXTRA_TITLE, title)
            putExtra(ReminderReceiver.EXTRA_MESSAGE, message)
            putExtra(ReminderReceiver.EXTRA_NOTIFICATION_ID, requestCode)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val triggerAt = System.currentTimeMillis() + intervalMillis
        alarmManager.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            triggerAt,
            intervalMillis,
            pendingIntent
        )
    }

    private fun cancelReminder(context: Context, requestCode: Int) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }
}
