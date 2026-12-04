# Picture-only 30-minute medication reminder (Android)

This is a small Android app for a person who does not read or write. It includes a large, picture-only home-screen widget showing a bowl of food. After one-time setup by a helper, tap that picture once after taking the medication. One tap on the widget starts one exact 30-minute alarm; the app opens briefly and closes automatically. When the time is reached, a gentle chime repeats and a full-screen picture button appears. Tap that picture to silence the alarm and close the app. Nothing is scheduled again until the widget is tapped again.

The app works offline. The countdown is stored on the phone and is restored after a reboot. There is no account, server, analytics, ads, or countdown notification.

## Important Android limitations

Android requires a few system permissions for an alarm that must wake a locked phone and keep sounding:

- **Notifications** (Android 13 and newer), so Android can display the foreground-service notification while the alarm is sounding. Android requires the service to provide that notification; denying notification access can hide it from the notification drawer.
- **Alarms & reminders / exact alarms** (Android 12 and newer), so the 30-minute alarm can be scheduled precisely through Doze/battery-saving modes.
- **Full-screen notifications** (Android 14 and newer), so the picture-only acknowledgement screen can appear over the lock screen.

A helper should grant these during first setup. The app also checks that its notifications have not been disabled in Android Settings. The app has no visible words, but Android's own settings screens do. While the alarm is ringing, Android will show one ongoing alarm notification; this is required for reliable background audio. It is silent itself—the repeating sound comes from the app.

No app can guarantee identical behaviour on every phone. Some manufacturers add aggressive battery/autostart controls, and the user can mute alarm volume or block alarms with Do Not Disturb. Test on the actual phone, leave alarm volume audible, and allow the app's alarm/full-screen access. Do not rely on this app as the only safeguard for a critical medication dose.

## Build without installing anything on your Windows PC

The APK is built by GitHub's cloud computers. You only need a web browser and a free GitHub account.

### 1. Create the GitHub repository

1. Sign in at [github.com](https://github.com/).
2. Click **New repository**.
3. Name it `medication-reminder-android`.
4. Choose **Private** (recommended) or Public, then click **Create repository**. Do not add a README or other starter files.
5. On the empty repository page, choose **Add file → Upload files**.
6. Open this ZIP on your PC and extract it. Upload the *contents* of the `medication-reminder-android` folder—not the outer folder itself. Make sure the upload includes the hidden `.github` folder and its `workflows/build-apk.yml` file. If Windows File Explorer hides dot-folders, enable **View → Show → Hidden items** before selecting the files.
7. Click **Commit changes**. The first upload to `main` automatically starts the cloud build.

### 2. Run the cloud build

1. In the GitHub repository, open the **Actions** tab.
2. Open **Build medication reminder APK**. If GitHub asks to enable Actions, enable them.
3. A build starts automatically after the first commit. Wait until it has a green check mark.
4. Open that completed run. At the bottom, under **Artifacts**, click the APK artifact and download it. GitHub downloads a ZIP; extract it to get `app-debug.apk`.

### 3. Make a quick one-minute test APK

The workflow also has a manual test option:

1. Open **Actions → Build medication reminder APK**.
2. Click **Run workflow**.
3. Choose `1` for `timer_minutes`, then run it.
4. Download the artifact from that run. It is a one-minute test build. After testing, run the workflow again and choose `30` for the real 30-minute app.

A normal push build defaults to 30 minutes. The manual workflow offers 1, 2, or 30 minutes.

### 4. Install and set up the Android phone

1. Transfer `app-debug.apk` to the phone (USB cable, email to yourself, or a cloud drive).
2. Open the APK on the phone. Android may ask permission to **Install unknown apps** for the app used to open the file (for example, Chrome or Files). Allow it for this installation, then install.
3. A helper opens the apple app icon. The screen shows one large food picture. Tap it to begin first-time setup.
4. On Android 13+, allow the notification permission. On Android 12+, allow **Alarms & reminders**. On Android 14+, allow **Full-screen notifications**. The app may send you to the relevant Android Settings page; return to the app after granting each permission, then tap the large food picture again until the first timer starts.
5. A helper should acknowledge the first alarm when it rings.
6. Add the large picture widget to the home screen: long-press an empty part of the home screen, choose **Widgets**, find the apple/medication reminder widget, then drag it onto the screen. It is designed to occupy about 2-by-2 home-screen cells; resize it larger if the phone allows it.

After setup, **one tap on the large food picture widget starts the countdown**. The app opens briefly and closes automatically. The ordinary app icon also starts the timer with one tap after setup.

The app does not show a timer or a countdown notification. During the countdown, additional taps on the widget do nothing, so the timer is not restarted.

### 5. Test on the actual phone

1. Install the one-minute test build first and complete the one-time setup above.
2. Tap the large food picture widget once. The app should close immediately.
3. Lock the phone and wait a little over one minute.
4. The gentle chime should start repeating and the full-screen picture button should appear, including over the lock screen.
5. Tap the large green hand picture. The sound should stop and the screen should close.
6. Tap the widget again and repeat the one-minute test to confirm that it can start a new countdown.
7. When the test succeeds, **uninstall the one-minute test app** before installing the 30-minute build. Each cloud build uses a temporary debug-signing key, so Android may refuse to install one build over the other as an update. Install the 30-minute APK as a fresh app, repeat the permission/setup steps, and add the widget again.
8. Repeat with a full 30-minute wait.

If notification permission was denied, enable it manually in **Settings → Apps → [🍎] → Notifications**. If the alarm notification appears but the picture screen does not, check **Settings → Apps → Special app access → Full-screen notifications** (wording varies by Android version/manufacturer). If the alarm is late or absent after the phone has been idle, check **Settings → Apps → [🍎] → Alarms & reminders**, battery/background restrictions, and the phone manufacturer's autostart settings. Ensure alarm volume is up and Do Not Disturb allows alarms.

## Project details

- Minimum Android version: Android 6.0 (API 23).
- Target Android version: API 34; builds with Android SDK 35.
- APK type: debug-signed APK for direct installation/testing, not a Play Store release.
- The 30-minute duration is built into the APK. There is no editable timer or settings screen in the app. The large home-screen widget is the recommended daily start control; the ordinary app icon can also start the timer with one tap after setup.
- The only persistent notification exists while the alarm is actively ringing; Android requires it for the foreground audio service.
