# Getting Started - Daily Quotes Android App

## Prerequisites

Before you begin, ensure you have:

1. **Android Studio** (Hedgehog 2023.1.1 or later)
   - Download from: https://developer.android.com/studio

2. **JDK 17** (Java Development Kit)
   - Usually bundled with Android Studio
   - Or download from: https://www.oracle.com/java/technologies/downloads/

3. **Android SDK**
   - Minimum SDK: 24 (Android 7.0)
   - Target SDK: 34 (Android 14)
   - Installed via Android Studio SDK Manager

## Step-by-Step Setup

### 1. Open the Project

```bash
# Option A: From terminal
cd /Users/mkaushik/Projects/android/quotes
open -a "Android Studio" .

# Option B: From Android Studio
# File → Open → Navigate to /Users/mkaushik/Projects/android/quotes
```

### 2. Wait for Gradle Sync

- Android Studio will automatically detect the project
- Gradle will sync dependencies (first time may take 5-10 minutes)
- Watch the status bar at bottom for progress
- If sync fails, click "Sync Now" in the notification banner

### 3. Configure SDK (if needed)

If Android Studio shows SDK errors:

1. Go to: **File → Project Structure**
2. Under **SDK Location**, verify the path is correct
3. The `local.properties` file will be auto-updated

### 4. Build the Project

```bash
# Option A: From Android Studio
Build → Make Project (or press ⌘F9 / Ctrl+F9)

# Option B: From terminal
cd /Users/mkaushik/Projects/android/quotes
./gradlew build
```

### 5. Run on Emulator

1. **Create an emulator** (if you don't have one):
   - Tools → Device Manager
   - Click "Create Device"
   - Select Pixel 7 or similar
   - System Image: Android 14.0 (API 34)
   - Finish

2. **Run the app**:
   - Select the emulator from the device dropdown
   - Click the green Run button (▶️) or press ^R / Ctrl+R
   - Wait for app to install and launch

### 6. Run on Physical Device

1. **Enable Developer Options** on your Android device:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
   - Go back to Settings → Developer Options
   - Enable "USB Debugging"

2. **Connect device via USB**:
   - Connect phone to computer
   - Allow USB debugging prompt on phone
   - Device should appear in Android Studio

3. **Run the app**:
   - Select your device from dropdown
   - Click Run button

## Verification

After the app launches, verify:

1. ✅ Home screen shows a quote
2. ✅ Tap the heart icon → Quote favorites
3. ✅ Navigate to "Favorites" tab → See saved quote
4. ✅ Navigate to "History" tab → See shown quotes
5. ✅ Tap share button → Share sheet appears
6. ✅ Tap refresh button → Quote reloads

## Testing Offline Mode

1. Turn on Airplane mode on device/emulator
2. Force stop the app
3. Reopen the app
4. A fallback quote should appear
5. All features (favorites, history) should work

## Troubleshooting

### Gradle Sync Failed

**Problem**: Dependencies won't download

**Solution**:
```bash
# Clear Gradle cache
rm -rf ~/.gradle/caches/

# In Android Studio
File → Invalidate Caches → Invalidate and Restart
```

### Build Errors

**Problem**: Compilation errors

**Solution**:
1. Check you have JDK 17 installed
2. Verify Android SDK 34 is installed:
   - Tools → SDK Manager
   - SDK Platforms → Check Android 14.0 (API 34)
   - SDK Tools → Check required tools
3. Clean and rebuild:
   ```bash
   Build → Clean Project
   Build → Rebuild Project
   ```

### App Crashes on Launch

**Problem**: App immediately crashes

**Solution**:
1. Check Logcat for error messages:
   - View → Tool Windows → Logcat
   - Filter by your package: com.dailyquotes.app
2. Common issues:
   - Missing permissions → Check AndroidManifest.xml
   - Database migration issues → Clear app data

### Hilt Errors

**Problem**: "Hilt components not generated"

**Solution**:
```bash
# Rebuild the project
Build → Clean Project
Build → Rebuild Project

# Or from terminal
./gradlew clean build
```

### Room Database Errors

**Problem**: "Cannot find implementation for QuotesDatabase"

**Solution**:
- Ensure KSP plugin is configured
- Check `build.gradle.kts` has:
  ```kotlin
  id("com.google.devtools.ksp") version "1.9.20-1.0.14"
  ```
- Rebuild project

### Network Errors

**Problem**: API calls fail with network errors

**Solution**:
1. Ensure device has internet connection
2. For emulator, check that network is working
3. App should fallback to local quotes if API fails

## Testing Notifications

Notifications are scheduled for 9:00 AM daily. To test immediately:

### Option 1: Fast-Forward Time (Emulator Only)

1. Open emulator settings (three dots icon)
2. Go to Settings → Date & Time
3. Disable automatic time
4. Set time to 8:59 AM
5. Wait 1 minute
6. Notification should appear

### Option 2: Trigger Worker Manually (Terminal)

```bash
# Connect device/emulator
adb shell

# Run the worker immediately
adb shell am broadcast -a androidx.work.impl.background.systemalarm.SystemAlarmService
```

### Option 3: Debug the Worker

In Android Studio, create a debug configuration for WorkManager and trigger the worker manually in code.

## Development Tips

### Enable Logcat Filtering

```bash
# In Logcat, filter by:
package:com.dailyquotes.app

# Or by tag:
tag:DailyQuotes
```

### Hot Reload with Compose

- Compose supports Live Edit
- Make UI changes and they'll reflect immediately
- Look for the hammer icon (🔨) in Android Studio

### Database Inspection

1. View → Tool Windows → App Inspection
2. Select "Database Inspector"
3. View Room database contents in real-time

### Network Inspection

1. View → Tool Windows → App Inspection
2. Select "Network Inspector"
3. Monitor API calls to Quotable API

## Building Release APK

To create a release build:

```bash
# From terminal
./gradlew assembleRelease

# APK location:
# app/build/outputs/apk/release/app-release-unsigned.apk
```

**Note**: For production, you'll need to sign the APK with a keystore.

## Code Changes

If you want to modify the code:

### Change Notification Time

Edit `Constants.kt`:
```kotlin
const val DEFAULT_NOTIFICATION_HOUR = 9  // Change to your preferred hour
const val DEFAULT_NOTIFICATION_MINUTE = 0
```

### Add More Fallback Quotes

Edit `FallbackQuotes.kt`:
```kotlin
private val quotes = listOf(
    Quote("id", "Your quote here", "Author", listOf("tag")),
    // Add more...
)
```

### Change Theme Colors

Edit `Color.kt` and `Theme.kt` in the `presentation/theme/` package.

### Use Different Quote API

Edit `Constants.kt` and `QuoteApiService.kt` to point to a different API endpoint.

## Resources

- **Android Developer Docs**: https://developer.android.com
- **Jetpack Compose**: https://developer.android.com/jetpack/compose
- **Hilt**: https://dagger.dev/hilt/
- **Room**: https://developer.android.com/training/data-storage/room
- **Quotable API**: https://github.com/lukePeavey/quotable

## Support

If you encounter issues:

1. Check `IMPLEMENTATION_SUMMARY.md` for architecture details
2. Review `README.md` for feature documentation
3. Check Android Studio's Build Output and Logcat for error messages
4. Ensure all prerequisites are installed correctly

## What's Next?

After successfully running the app:

1. **Explore the code** - Start with `MainActivity.kt` and follow the flow
2. **Add features** - Refer to "Future Enhancements" in README.md
3. **Customize** - Change colors, add more quotes, modify UI
4. **Test thoroughly** - Try all features, test edge cases
5. **Share** - Share the app with friends or publish to Play Store

---

**Happy Coding! 🎉**
