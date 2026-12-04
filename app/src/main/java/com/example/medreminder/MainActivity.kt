package com.example.medreminder

import android.Manifest
import android.app.Activity
import android.app.NotificationManager
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.ImageButton

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (TimerState.isArmed(this)) {
            finish()
            return
        }

        // The picture remains behind Android's one-time permission screens.
        // During normal use, opening the home-screen widget or app icon starts
        // the timer immediately and the activity closes without another tap.
        setContentView(R.layout.activity_main)
        findViewById<ImageButton>(R.id.startButton).setOnClickListener {
            startOrOpenRequiredPermission()
        }
        if (TimerState.isSetupComplete(this)) {
            startOrOpenRequiredPermission()
        }
    }

    private fun startOrOpenRequiredPermission() {
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
            return
        }

        if (Build.VERSION.SDK_INT >= 24) {
            val notificationManager = getSystemService(NotificationManager::class.java)
            if (!notificationManager.areNotificationsEnabled()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    openSystemSetting(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                } else {
                    openSystemSetting(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                }
                return
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !AlarmScheduler.canScheduleExact(this)) {
            openSystemSetting(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
            return
        }

        if (Build.VERSION.SDK_INT >= 34) {
            val notificationManager = getSystemService(NotificationManager::class.java)
            if (!notificationManager.canUseFullScreenIntent()) {
                openSystemSetting(Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT)
                return
            }
        }

        startCountdown()
    }

    private fun openSystemSetting(action: String) {
        try {
            val settingsIntent = Intent(action).apply {
                data = Uri.parse("package:$packageName")
                if (action == Settings.ACTION_APP_NOTIFICATION_SETTINGS) {
                    putExtra("android.provider.extra.APP_PACKAGE", packageName)
                }
            }
            startActivity(settingsIntent)
        } catch (_: Exception) {
            // A helper can enable this permission manually in Android Settings.
        }
    }

    private fun startCountdown() {
        if (TimerState.isArmed(this)) {
            finish()
            return
        }

        val deadline = System.currentTimeMillis() + BuildConfig.TIMER_MINUTES.toLong() * 60_000L
        TimerState.arm(this, deadline)

        if (!AlarmScheduler.schedule(this, deadline)) {
            TimerState.clear(this)
            return
        }

        TimerState.markSetupComplete(this)
        finishAndRemoveTask()
    }
}
