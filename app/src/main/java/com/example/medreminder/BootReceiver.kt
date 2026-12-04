package com.example.medreminder

import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action
        if (action != Intent.ACTION_BOOT_COMPLETED &&
            action != AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED
        ) return

        if (!AlarmScheduler.canScheduleExact(context)) return
        val deadline = TimerState.deadline(context)
        if (deadline <= 0L) return

        // If the phone was off when the timer expired, ring shortly after boot.
        val nextTrigger = maxOf(deadline, System.currentTimeMillis() + 1_500L)
        AlarmScheduler.schedule(context, nextTrigger)
    }
}
