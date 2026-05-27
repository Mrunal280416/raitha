# Raitha-Varta

Raitha-Varta is a Kotlin Android agriculture advisory app that turns long farming reports into short, swipeable farmer tips.

## Features

- Splash screen and Material bottom navigation
- Daily farming tips in `ViewPager2` flash cards
- Crop filters for Paddy, Coconut, Tomato, Areca Nut, Cotton, and Maize
- Farmer success stories with image cards
- Ask Expert flow with crop image picker, question input, and simulated GenAI response
- Room offline storage for tips, stories, and bookmarked tips
- Retrofit client/repository layer with dummy fallback data
- Kannada string resources and large, high-contrast UI

## Architecture

The app follows MVVM:

- `activities/` hosts splash and main shell screens
- `fragments/` contains Home, Stories, Ask Expert, Bookmarks, and Settings
- `adapters/` contains `ViewPager2` and `RecyclerView` adapters
- `database/` contains Room database and DAOs
- `models/` contains Room entities and AI models
- `network/` contains Retrofit service/client
- `repository/` coordinates API, Room, dummy data, and AI
- `utils/` contains dummy seed data and the GenAI simulation engine
- `viewmodel/` exposes LiveData state to the UI

## Build

Open the folder in Android Studio and sync Gradle. Then run the `app` configuration on an emulator or Android device.

Command line, when Gradle is available:

```powershell
.\gradlew.bat assembleDebug
```

## GenAI Simulation

`AiRecommendationEngine` provides a local fallback that summarizes advisory text and generates pest/action advice by crop type. Replace `RetrofitClient.baseUrl` and add a real endpoint when a backend is ready.
