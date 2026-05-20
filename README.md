Trackzio Mobile Application Private Limited

WeatherSnap 

WeatherSnap is a modern Android weather reporting app built using Kotlin and Jetpack Compose. The app allows users to search cities, fetch live weather data, capture photos as evidence, and create local weather reports with notes.

The project follows MVVM architecture with clean separation of UI, ViewModel, Repository, API, and Database layers.

Features
Search city using Open-Meteo Geocoding API
Fetch real-time weather data
CameraX image capture
Image compression before saving
Local Room database storage
Saved weather reports screen
Draft recovery support
Runtime permission handling
Navigation with Compose Navigation
Tech Stack
Kotlin
Jetpack Compose
MVVM
Hilt Dependency Injection
Retrofit
Room Database
CameraX
StateFlow
Special Handling

The app includes draft recovery support for real-world lifecycle situations.

If the user:

rotates the screen,
backgrounds the app,
or reopens the app before saving,

the in-progress report is restored automatically without creating duplicate reports.

The selected weather snapshot is preserved exactly as it was when report creation started.

Temporary images are compressed before saving to reduce storage usage.

APIs Used
Open-Meteo Geocoding API
Open-Meteo Forecast API
Future Improvements
Cloud sync
Offline weather caching
Report sharing
WorkManager cleanup for temporary files
Maps integration
