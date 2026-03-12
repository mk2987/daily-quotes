# Daily Inspirational Quotes Android App

A native Android app that displays a new inspirational quote every day, built with modern Android development practices.

## Features

✨ **Daily Quotes**: Get a fresh inspirational quote every day
💾 **Offline Support**: Works without internet using fallback quotes
❤️ **Favorites**: Save your favorite quotes for later
📚 **History**: View all past daily quotes
🔔 **Notifications**: Optional daily notifications with quotes
📤 **Share**: Share quotes with friends via any app

## Technology Stack

- **UI**: Jetpack Compose with Material 3
- **Architecture**: Clean Architecture (MVVM pattern)
- **DI**: Hilt (Dagger)
- **Database**: Room
- **Networking**: Retrofit + OkHttp
- **Background Work**: WorkManager
- **Async**: Kotlin Coroutines + Flow
- **Data Storage**: DataStore Preferences

## Project Structure

```
app/
├── data/           # Data layer (API, database, repository)
├── domain/         # Domain layer (models, use cases, repository interface)
├── presentation/   # UI layer (Compose screens, ViewModels)
├── di/             # Dependency injection modules
├── worker/         # Background work (notifications)
└── util/           # Utility classes
```

## API

Uses the free [Quotable API](https://api.quotable.io/) for fetching quotes.

## Building the Project

1. **Prerequisites**:
   - Android Studio Hedgehog or later
   - JDK 17
   - Android SDK 34

2. **Clone and Open**:
   ```bash
   # Open in Android Studio
   # File -> Open -> Select the quotes directory
   ```

3. **Sync and Build**:
   - Let Gradle sync the project
   - Build -> Make Project
   - Run on emulator or device

## Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## Features Explained

### Daily Quote Logic

- App checks if today's quote was already fetched
- If yes, returns cached quote from Room database
- If no, fetches from API (or fallback if offline)
- Stores quote with current date for history

### Offline-First

- Primary: Quotable API
- Fallback: 50+ hardcoded inspirational quotes
- All features work offline (except new API quotes)

### Notifications

- Scheduled via WorkManager
- Default: 9:00 AM daily
- Shows quote in notification
- Tapping opens app

## Development

### Key Files

- `QuotesApplication.kt`: App initialization, WorkManager setup
- `MainActivity.kt`: Single activity with bottom navigation
- `QuoteRepository.kt`: Core business logic for quotes
- `DailyQuoteWorker.kt`: Background notification worker

### Testing

Run the app and verify:

1. Daily quote loads on home screen
2. Favorite/unfavorite works
3. Share functionality works
4. Navigation between screens
5. History shows past quotes
6. Notifications appear at scheduled time

### Customization

- **Notification Time**: Modify `Constants.DEFAULT_NOTIFICATION_HOUR/MINUTE`
- **Add Quotes**: Add to `FallbackQuotes.kt`
- **Theme**: Modify files in `presentation/theme/`
- **API Endpoint**: Change `Constants.BASE_URL`

## Future Enhancements

- [ ] Settings screen (notification time, theme)
- [ ] Quote categories/filters
- [ ] Search functionality
- [ ] Home screen widget
- [ ] Share as image
- [ ] Multiple quote sources
- [ ] User-submitted quotes

## License

This is a sample project for demonstration purposes.

## Credits

- Quotes API: [Quotable](https://github.com/lukePeavey/quotable)
- Icons: Material Icons
- Fallback quotes: Various public domain sources
