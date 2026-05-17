Gokula-Health Android app (Kotlin)

This repository contains a starter Android app for Gokula-Health — a digital health card for cattle. It demonstrates:

- Cattle profiles with ear tags
- Milk diary entries stored in Room
- MPAndroidChart integration for milk yield graph
- Simple AlarmManager/Receiver stub for vaccine reminders

To build and run open the project in Android Studio and let Gradle sync.

Quick run (CLI):

```bash
# from repository root
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Notes:
- This scaffold includes Room entities, DAOs, a simple data seeder, MPAndroidChart for the yield graph, and an AlarmReceiver for reminders.
- Seed data is inserted on first run by `GokulaApplication` so you can explore sample cows and milk entries.
- Reminders currently trigger a Toast via `VaccineAlarmReceiver`; replace with `NotificationManager` for production.

# Mindmatrix-Gokula-Health-Agriculture-Livestock-
Small-scale dairy farmers often lose income because they miss the "Heat Cycle" of their cattle or  vaccination dates. Livestock health tracking is mostly oral, leading to missed opportunities for  breeding and disease prevention. 
