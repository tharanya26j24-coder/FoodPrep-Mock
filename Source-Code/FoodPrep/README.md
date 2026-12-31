# FoodPrep — Emergency Food Preparation & Readiness (Android)

**FoodPrep** is a 100% offline-first native Android application built with **Kotlin** and **Jetpack Compose** using a clean **MVVM + Repository** architecture.

## Key Features

- **Onboarding & Welcome Screen**
  - Swipeable 3-page welcome flow introducing FoodPrep's purpose, key features, and preparedness benefits with custom illustrations, Skip/Next/Get Started buttons, and first-launch persistence.
- **Home Readiness Dashboard**
  - Custom FoodPrep logo, welcome header, live instant search with clear button, readiness hero card, preparation status (completed vs. pending tasks), dynamic recommendations, 8 food categories, featured emergency foods, favorites preview, and supply planning tips.
- **8 Emergency Food Categories & Detail Pages**
  - Categories: *Grains & Pasta*, *Canned Goods*, *Water & Hydration*, *Protein & Meat*, *Beans & Legumes*, *Dairy & Alternatives*, *Energy & Rations*, and *Electrolytes & Aid*.
  - Dedicated `CategoryDetailScreen` and `FoodDetailScreen` displaying descriptions, preparation instructions, required equipment, storage conditions, realistic shelf-life guidance (no invented expiry dates), allergens, and dietary suitability.
- **Offline Emergency Food Database**
  - 32 reliable USDA / Ready.gov-aligned emergency food entries across all 8 categories stored locally in `EmergencyFoodDatabase.kt`.
- **Storage, Prep & Safety Guides**
  - Custom Canvas illustrations for **Dry Storage**, **Refrigeration**, **Freezing**, **Safe Water Storage**, **Safety**, and **Starter Kits**.
  - Dedicated **Guide Detail** pages with instructions, required supplies, and safety precautions.
  - Dedicated **Food Safety** screen covering hygiene, safe food handling, cross-contamination, allergen awareness, and power outage food safety.
- **Emergency Meal Planning**
  - Breakfast, Lunch, and Dinner meal cards with live pantry stock status badges (**Ready** / **X/Y stocked**), required equipment, numbered prep steps, and situation-based planning guidance.
- **Emergency Food & Water Quantity Calculator**
  - Interactive sliders for household size, target duration (days), and daily calories/person with Ready.gov & USDA guidance and a reset-to-defaults button.
- **Interactive Readiness Checklist & Persistent Storage**
  - Track food supplies, drinking water, storage, cooking equipment, and dietary needs.
  - Saves **favorites**, **checklist progress**, **onboarding completion**, and **reminder preferences** locally using Android `SharedPreferences`.
- **Offline Local Notifications & Reminders**
  - Monthly offline reminders for **Food Supply Check** and **Drinking Water Check** via `AlarmManager` and `BroadcastReceiver`, with runtime `POST_NOTIFICATIONS` permission handling on Android 13+.
- **Settings & About**
  - Dark Mode toggle, household plan summary, **Reset Checklist Data** with confirmation dialog, privacy details (100% offline), app version (`1.0.0`), and food safety disclaimer.

## Design System
- **Palette**: Forest Green (`#1B4332`), Fresh Green (`#2D6A4F`), Mint Accent (`#52B788`), Pure White (`#FFFFFF`), and Warm Cream (`#FAF7F0` / `#F3EDE2`).
- **UI**: Material 3, rounded cards, smooth `AnimatedContent` tab transitions, custom Canvas illustrations, edge-to-edge rendering, and accessible typography/contrast.

## Project Structure
```text
Source-Code/FoodPrep/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── app/
    ├── build.gradle.kts
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/foodprep/app/
        │   │   ├── MainActivity.kt
        │   │   ├── data/
        │   │   │   ├── database/EmergencyFoodDatabase.kt
        │   │   │   ├── model/FoodModels.kt
        │   │   │   └── repository/FoodPrepRepository.kt
        │   │   ├── notifications/
        │   │   │   ├── ReminderHelper.kt
        │   │   │   └── ReminderReceiver.kt
        │   │   └── ui/
        │   │       ├── FoodPrepApp.kt
        │   │       ├── components/FoodIllustrations.kt
        │   │       ├── screens/
        │   │       │   ├── CategoryDetailScreen.kt
        │   │       │   ├── ChecklistScreen.kt
        │   │       │   ├── DashboardScreen.kt
        │   │       │   ├── FavoritesScreen.kt
        │   │       │   ├── FoodDetailScreen.kt
        │   │       │   ├── FoodSafetyScreen.kt
        │   │       │   ├── GuideDetailScreen.kt
        │   │       │   ├── GuidesScreen.kt
        │   │       │   ├── MealPlanningScreen.kt
        │   │       │   ├── OnboardingScreen.kt
        │   │       │   ├── PantryScreen.kt
        │   │       │   ├── RationCalculatorScreen.kt
        │   │       │   └── SettingsScreen.kt
        │   │       ├── theme/
        │   │       │   ├── Theme.kt
        │   │       │   └── Type.kt
        │   │       └── viewmodel/FoodPrepViewModel.kt
        │   └── res/values/
        │       ├── strings.xml
        │       └── themes.xml
        └── test/java/com/foodprep/app/
            └── FoodPrepDatabaseTest.kt
```

## How to Build & Run
1. Open `Source-Code/FoodPrep` in **Android Studio** (JDK 17+ and Android SDK 35).
2. Let **Gradle Sync** finish.
3. Run unit tests via `FoodPrepDatabaseTest.kt` (or `./gradlew test`).
4. Click **Run** to launch on an emulator or Android device, or use **Build → Generate Signed Bundle / APK → APK** to create a signed release APK.
