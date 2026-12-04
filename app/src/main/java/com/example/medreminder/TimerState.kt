package com.example.medreminder

import android.content.Context

/** Stores only the one outstanding countdown deadline. */
object TimerState {
    private const val PREFS = "medication_timer_state"
    private const val KEY_DEADLINE = "deadline_millis"
    private const val KEY_SETUP_COMPLETE = "setup_complete"

    fun deadline(context: Context): Long =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getLong(KEY_DEADLINE, 0L)

    fun isArmed(context: Context): Boolean = deadline(context) > 0L

    fun isSetupComplete(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_SETUP_COMPLETE, false)

    fun markSetupComplete(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_SETUP_COMPLETE, true)
            .commit()
    }

    fun arm(context: Context, deadlineMillis: Long) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putLong(KEY_DEADLINE, deadlineMillis)
            .commit()
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_DEADLINE)
            .commit()
    }
}
