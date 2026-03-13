# 🎯 Travenor Project - Master Developer Guide

**Deadline:** December 21, 2025  
**Assignment Goal:** Build TWO Android apps (Customer App + Owner App) with real-time Firebase booking synchronization. Focus on exact UI matching (Figma), clean MVVM architecture, and core functionality only. No over-engineering.

---

## 🏗️ 1. Project Architecture & Setup

### Tech Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (100% Declarative UI)
- **Architecture:** MVVM with Repository Pattern
- **Database:** Firebase Firestore (Real-time sync listeners)
- **Authentication:** Firebase Auth (Email + OTP)
- **Notifications:** FCM + WorkManager
- **Networking:** Retrofit + Coroutines
- **State Management:** StateFlow / ViewModel

### Workspace Layout 
```
Travenor-Project/                          # ← Main Super Folder
├── Travenor/                              # ← Customer App (com.travenor.customer)
│   ├── app/src/main/kotlin/...
│   └── build.gradle
├── Travenor-Admin/                        # ← Owner App (com.travenor.admin)
│   ├── app/src/main/kotlin/...
│   └── build.gradle
├── settings.gradle                        # ← Includes both `:Travenor` & `:Travenor-Admin`
├── README.md                              
└── Developer-Guide.md                     # ← This file
```

### Build & Run Commands
```bash
# Build Customer App
./gradlew :Travenor:build

# Build Admin App
./gradlew :Travenor-Admin:build

# Run Both in Parallel (If devices/emulators connected)
./gradlew :Travenor:installDebug :Travenor-Admin:installDebug
```

---

## 📱 2. Core Features (Customer App)

**Required Screens (Must Match Figma Exactly):**
1. **Splash:** Blue background
2. **Onboarding:** "Life is short and world is wide" (Sailboat image)
3. **Sign In:** Email input only
4. **OTP Verification:** 4 input boxes + Countdown Timer
5. **Home:** Username + Horizontal Destination Cards
6. **Search:** Search Input + Grid View
7. **Details:** Destination Info + 5 Thumbnails + "Book Now" Button
8. **Status:** Real-time Accepted (Green Check) or Rejected (Red X) State

> **Constraints:** Do NOT build Chats, Payments, Complex Filtering, Offline Mode, or Profiles.

---

## 📱 3. Core Features (Owner App)

**Required Screens (Must Match Figma Exactly):**
1. **Splash:** Blue Background
2. **Location Selection:** Pick between "Kolkata Reservoir" and "Bombay Tirtugas"
3. **Active Location:** Button to "Mark as Active"
4. **Incoming Requests:** Real-time listener showing "New Request from User"
5. **Accept/Reject:** Green Checkmark (Accept) or Red X (Reject) actions

---

## 🔥 4. Firebase Sync Logic

### 4A. Database Collections
1. `destinations`: Read-only list of places (Kolkata, Bombay)
2. `bookingRequests` (Core Sync Node): Core collection shared between both apps
3. `owners`: Store what location the owner is actively managing
4. `users`: Customer profiles

### 4B. Customer App Trigger -> Owner Notification
1. Customer clicks "Book Now": Document written to `/bookingRequests/` (Status = `PENDING`).
2. Customer immediately begins `addSnapshotListener` on that specific document.
3. Owner App (which is listening for `status == PENDING` for their active location) instantly receives the update and renders the Incoming Request Card.

### 4C. Owner App Trigger -> Customer Status Update
1. Owner clicks "Accept" or "Reject".
2. Owner App updates the document in Firestore to Status = `ACCEPTED` or `REJECTED`.
3. Customer App listener instantly updates StateFlow -> Jetpack Compose automatically renders the Success/Failure screen. **No polling allowed.**

---

## 🎨 5. UI Matching & Image Assets

**This project requires pixel-perfect Figma matching.** Any visual discrepancy might lead to assignment rejection.
- All App images correspond to files found originally in the `images/` directory:
    - Customer App uses: `onboard_sailboat.png`, `user_avatar_placeholder.png`, `destination_kolkata.png`, etc.
    - Owner App uses: `location_kolkata.png`, `map_background.png`, etc.
- Always use the exact Spacing, Padding, Typography, and Colors (Hex) mandated. 

---

## 🎯 6. Automated AI / Code Quality Guidelines 

Whether you are writing this manually or generating via Antigravity, follow these rigid standards:

### DO'S ✅
- ✅ Use Jetpack Compose exclusively (No XML except for values/manifests). 
- ✅ Distinctly separate `Screens`, `Components`, `ViewModels` and `Repository` layers.
- ✅ Handle Null/Loading states gracefully through `StateFlow` sealed classes or state flags. 
- ✅ Name packages based on conventions (e.g., `com.travenor.customer`).
- ✅ Make meaningful Git Commits as requested by requirements. 

### DON'TS ❌
- ❌ Do NOT try to implement any non-requested feature to be "nice" or "fancy". Ignore anything not in this spec.
- ❌ Do NOT use imperative Android Views formatting (`findViewById`).
- ❌ Do NOT poll Firebase. Rely purely on listeners (`addSnapshotListener`) converted to Kotlin `callbackFlow`.
- ❌ Do NOT write monolithic files. Break logic into concise, testable modules.

---

## 🚨 7. Pre-Flight Checklist Before Final Git Push (Dec 21)

- [ ] `google-services.json` setup completed for both apps
- [ ] `local.properties` ignored securely (check `.gitignore`)
- [ ] Both Customer and Owner Apps build successfully independently.
- [ ] Real-time Acceptance Flow verifies flawlessly end-to-end on two emulators
- [ ] All Jetpack Compose UI constraints line up pixel-to-pixel with the Figma design.
- [ ] Code is meticulously vetted against memory leaks (no unclosed Firestore Listeners).
