# Virasat-Namma Guide 🛕

> A Heritage Tourism Android App for Karnataka

**Prepared By: Sanjana S Dodawad**

---

## Overview

Virasat-Namma Guide is a Jetpack Compose Android application that helps users explore historical and cultural heritage sites in Karnataka. It features QR-based learning, audio storytelling, Firebase Firestore integration, and a digital travel passport system.

---

## Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM |
| Navigation | Navigation Compose |
| Database | Firebase Firestore |
| QR Scanning | Google ML Kit + CameraX |
| Images | Coil |
| Audio | Media3 ExoPlayer |
| Async | Kotlin Coroutines |

---

## Project Structure

```
com.example.virasatnamma
├── data/           → Sample heritage data (offline fallback)
├── model/          → Data classes (HeritageSite, CheckIn)
├── repository/     → HeritageRepository (Firestore + local data)
├── navigation/     → NavGraph with all routes
├── screens/        → All Composable screens
├── firebase/       → FirestoreService
├── ui/theme/       → Color, Typography, Theme
├── utils/          → AudioPlayer, BarcodeAnalyzer
└── viewmodel/      → HeritageViewModel + UiState
```

---

## Setup Instructions

### Step 1: Firebase Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project (or use existing)
3. Add an Android app with package name: `com.example.virasatnamma`
4. Download `google-services.json`
5. **Replace** `app/google-services.json` with your downloaded file

### Step 2: Enable Firestore

1. In Firebase Console → Firestore Database → Create Database
2. Start in **test mode** (for development)
3. Choose a region close to India (e.g., `asia-south1`)

### Step 3: Firestore Collections (Optional — app works offline with sample data)

Create collection `heritage_sites` with documents containing:
```
Fields: id, name, location, shortDescription, fullDescription,
        history, architecture, legends, imageUrl, audioName,
        distance, culturalImportance
```

Create collection `checkins` with documents containing:
```
Fields: id, siteName, visitDate, timestamp
```

### Step 4: Audio Files

Place `.mp3` audio files in `app/src/main/res/raw/`:
- `hampi.mp3`
- `mysore.mp3`
- `belur.mp3`

> The app gracefully handles missing audio files (no crash).

### Step 5: Open in Android Studio

1. Extract the project ZIP
2. Open Android Studio → Open → Select the `VirasakNammaGuide` folder
3. Wait for Gradle sync to complete
4. Connect an Android device (API 24+) or start an emulator
5. Click **Run ▶**

---

## Features

| Feature | Status |
|---|---|
| Splash Screen | ✅ Temple-themed with animation |
| Home Screen | ✅ Heritage cards with LazyColumn |
| Detail Screen | ✅ Full info with sections |
| QR Scanner | ✅ ML Kit + CameraX |
| Audio Guide | ✅ ExoPlayer with play/pause/stop |
| Check-In | ✅ Saves to Firestore |
| Travel Passport | ✅ Lists all check-ins |
| Settings | ✅ Language toggle + developer info |
| Multi-language | ✅ English + Kannada |
| MVVM | ✅ ViewModel + Repository + UiState |
| Firebase | ✅ Firestore with offline persistence |

---

## QR Code Mapping

| QR Value | Site |
|---|---|
| SITE_1 | Hampi |
| SITE_2 | Mysore Palace |
| SITE_3 | Belur Temple |
| SITE_4 | Halebidu |
| SITE_5 | Pattadakal |

Generate QR codes with these values using any free QR generator (e.g., qr-code-generator.com).

---

## App Screens

1. **Splash** → Temple-themed intro with fade animation
2. **Home** → LazyColumn of all 5 heritage sites
3. **Detail** → Full info, audio guide, check-in
4. **QR Scanner** → Camera + ML Kit barcode detection
5. **Passport** → Firestore check-in history
6. **Settings** → Language, about, developer info

---

## Notes

- The app uses **sample data as fallback** if Firestore is unavailable or not configured
- Firestore **offline persistence** is enabled — the app works without internet after first load
- Camera permission is requested at runtime before opening the QR scanner
- Minimum SDK: **24** (Android 7.0 Nougat)

---

*© 2024 Sanjana S Dodawad — Virasat-Namma Guide*
