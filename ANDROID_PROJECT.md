# Grama-Angana Android App

This workspace now contains a native Kotlin Android app scaffold for the Grama-Angana PRD.

## What Is Implemented

- Kotlin Android application module under `app/`
- Jetpack Compose + Material 3 UI
- Role-based demo flow: language, phone, OTP, role selection, citizen home, submit complaint, success, complaint list/detail, Gram-Bot, projects, official dashboard, admin panel
- MVVM-ready package layout with model, repository, service, and utility layers
- In-memory repository so the app can run before Firebase credentials are added
- Firebase and Gemini integration seams in `service/`
- Firestore security starter rules in `firestore.rules`
- Multilingual string resource folders for Kannada, Hindi, Tamil, Telugu, Marathi, and English

## Open In Android Studio

1. Open this folder: `C:\Users\Chetan A M\Desktop\chetanproject`
2. Let Android Studio sync Gradle.
3. Select the `app` configuration.
4. Run on an emulator or Android device.

## Production Wiring

To connect real services:

1. Add `app/google-services.json`.
2. Add the Google Services Gradle plugin to the root and app Gradle files.
3. Replace `GramaAnganaRepository` with Firebase Auth, Firestore, Storage, and FCM implementations.
4. Replace the heuristic `GeminiService` body with the Gemini REST or SDK call using `GEMINI_API_KEY`.
5. Wire camera/gallery, speech recognizer, fused location, and maps into `SubmitComplaintScreen`.
