package com.example.medreminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val deadline = TimerState.deadline(context)
        if (deadline <= 0L) return

        val now = System.currentTimeMillis()
        if (now + 500L < deadline) {
            // Protect against an unusually early delivery by scheduling again.
            AlarmScheduler.schedule(context, deadline)
            return
        }

        AlarmService.start(context)
    }
}
