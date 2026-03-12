# 🚀 Updated Project Structure - Travenor & Travenor Admin

**Main Project Folder:** `Travenor-Project`

---

## 📁 Final Folder Structure

```
Travenor-Project/                          # ← Main super folder
│
├── Travenor/                              # ← Customer App
│   ├── app/src/main/
│   │   ├── kotlin/com/travenor/customer/
│   │   │   ├── ui/
│   │   │   │   ├── screens/
│   │   │   │   │   ├── SplashScreen.kt
│   │   │   │   │   ├── OnboardingScreen.kt
│   │   │   │   │   ├── SignInScreen.kt
│   │   │   │   │   ├── OTPVerificationScreen.kt
│   │   │   │   │   ├── HomeScreen.kt
│   │   │   │   │   ├── SearchScreen.kt
│   │   │   │   │   ├── DetailsScreen.kt
│   │   │   │   │   └── BookingStatusScreen.kt
│   │   │   │   │
│   │   │   │   ├── components/
│   │   │   │   │   ├── DestinationCard.kt
│   │   │   │   │   ├── OTPInputField.kt
│   │   │   │   │   ├── CustomButton.kt
│   │   │   │   │   ├── RatingBar.kt
│   │   │   │   │   └── UserAvatar.kt
│   │   │   │   │
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   ├── Typography.kt
│   │   │   │   │   └── Theme.kt
│   │   │   │   │
│   │   │   │   └── navigation/
│   │   │   │       └── CustomerNavigation.kt
│   │   │   │
│   │   │   ├── viewmodel/
│   │   │   │   ├── SplashViewModel.kt
│   │   │   │   ├── AuthViewModel.kt
│   │   │   │   ├── HomeViewModel.kt
│   │   │   │   ├── SearchViewModel.kt
│   │   │   │   ├── DetailsViewModel.kt
│   │   │   │   └── BookingViewModel.kt
│   │   │   │
│   │   │   ├── data/
│   │   │   │   ├── model/
│   │   │   │   │   ├── Destination.kt
│   │   │   │   │   ├── BookingRequest.kt
│   │   │   │   │   ├── User.kt
│   │   │   │   │   └── RequestStatus.kt
│   │   │   │   │
│   │   │   │   ├── repository/
│   │   │   │   │   ├── AuthRepository.kt
│   │   │   │   │   ├── DestinationRepository.kt
│   │   │   │   │   └── BookingRepository.kt
│   │   │   │   │
│   │   │   │   └── remote/
│   │   │   │       └── FirebaseManager.kt
│   │   │   │
│   │   │   ├── MainActivity.kt
│   │   │   └── App.kt
│   │   │
│   │   └── res/
│   │       ├── drawable/
│   │       │   └── images/              # ← UI Images Folder
│   │       │       ├── onboard_sailboat.png
│   │       │       ├── destination_kolkata.png
│   │       │       ├── destination_bombay.png
│   │       │       ├── user_avatar_placeholder.png
│   │       │       └── ...
│   │       │
│   │       └── values/
│   │           ├── strings.xml
│   │           └── dimens.xml
│   │
│   ├── build.gradle
│   ├── AndroidManifest.xml
│   └── local.properties
│
│
├── Travenor-Admin/                        # ← Owner/Admin App
│   ├── app/src/main/
│   │   ├── kotlin/com/travenor/admin/
│   │   │   ├── ui/
│   │   │   │   ├── screens/
│   │   │   │   │   ├── SplashScreen.kt
│   │   │   │   │   ├── LocationSelectionScreen.kt
│   │   │   │   │   ├── ActiveLocationScreen.kt
│   │   │   │   │   ├── IncomingRequestsScreen.kt
│   │   │   │   │   └── RequestDetailScreen.kt
│   │   │   │   │
│   │   │   │   ├── components/
│   │   │   │   │   ├── LocationCard.kt
│   │   │   │   │   ├── RequestCard.kt
│   │   │   │   │   ├── ActionButton.kt
│   │   │   │   │   └── StatusIndicator.kt
│   │   │   │   │
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   ├── Typography.kt
│   │   │   │   │   └── Theme.kt
│   │   │   │   │
│   │   │   │   └── navigation/
│   │   │   │       └── AdminNavigation.kt
│   │   │   │
│   │   │   ├── viewmodel/
│   │   │   │   ├── SplashViewModel.kt
│   │   │   │   ├── LocationViewModel.kt
│   │   │   │   ├── RequestViewModel.kt
│   │   │   │   └── NotificationViewModel.kt
│   │   │   │
│   │   │   ├── data/
│   │   │   │   ├── model/
│   │   │   │   │   ├── Location.kt
│   │   │   │   │   ├── BookingRequest.kt
│   │   │   │   │   ├── Owner.kt
│   │   │   │   │   └── RequestStatus.kt
│   │   │   │   │
│   │   │   │   ├── repository/
│   │   │   │   │   ├── LocationRepository.kt
│   │   │   │   │   ├── RequestRepository.kt
│   │   │   │   │   └── NotificationRepository.kt
│   │   │   │   │
│   │   │   │   └── remote/
│   │   │   │       ├── FirebaseManager.kt
│   │   │   │       ├── FCMManager.kt
│   │   │   │       └── WorkerManager.kt
│   │   │   │
│   │   │   ├── MainActivity.kt
│   │   │   └── App.kt
│   │   │
│   │   └── res/
│   │       ├── drawable/
│   │       │   └── images/              # ← UI Images Folder
│   │       │       ├── location_kolkata.png
│   │       │       ├── location_bombay.png
│   │       │       ├── map_background.png
│   │       │       └── ...
│   │       │
│   │       └── values/
│   │           ├── strings.xml
│   │           └── dimens.xml
│   │
│   ├── build.gradle
│   ├── AndroidManifest.xml
│   └── local.properties
│
│
├── settings.gradle                       # ← Root level
│   # Include both projects:
│   # include ':Travenor'
│   # include ':Travenor-Admin'
│
├── build.gradle                          # ← Root level
│
├── README.md                             # ← Project documentation
│
├── .gitignore
│
└── Documentation/                        # ← Optional: Keep guides here
    ├── Travenor-Project-Setup.md
    ├── Antigravity-Brief.md
    └── Antigravity-Quick-Prompts.md
```

---

## 🎯 Naming Convention

| Component | Name | Purpose |
|-----------|------|---------|
| **Super Folder** | `Travenor-Project` | Root directory containing everything |
| **Customer App** | `Travenor` | User-facing booking app |
| **Owner/Admin App** | `Travenor-Admin` | Owner-facing request management app |
| **Package Name (Customer)** | `com.travenor.customer` | Android package for customer app |
| **Package Name (Admin)** | `com.travenor.admin` | Android package for admin/owner app |
| **App Name (User)** | Travenor | Display name in Play Store |
| **App Name (Admin)** | Travenor Admin | Display name in Play Store |

---

## 📱 Project Configuration

### `settings.gradle` (Root Level)
```gradle
pluginManagement {
    repositories {
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Travenor"
include ':Travenor'
include ':Travenor-Admin'
```

### Android Manifest (Customer App)
```xml
<!-- Travenor/app/src/main/AndroidManifest.xml -->
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.travenor.customer">

    <application
        android:label="Travenor"
        android:theme="@style/AppTheme">
        <!-- Activities -->
    </application>

</manifest>
```

### Android Manifest (Admin App)
```xml
<!-- Travenor-Admin/app/src/main/AndroidManifest.xml -->
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.travenor.admin">

    <application
        android:label="Travenor Admin"
        android:theme="@style/AppTheme">
        <!-- Activities -->
    </application>

</manifest>
```

---

## 🔧 Build & Run Commands

```bash
# From Travenor-Project root directory

# Build Customer App (Travenor)
./gradlew :Travenor:build

# Build Admin App (Travenor-Admin)
./gradlew :Travenor-Admin:build

# Run Customer App on device/emulator
./gradlew :Travenor:installDebug

# Run Admin App on device/emulator
./gradlew :Travenor-Admin:installDebug

# Run both in parallel
./gradlew :Travenor:build :Travenor-Admin:build

# Clean all
./gradlew clean
```

---

## 📝 README.md (Root Level)

Create this file in `Travenor-Project/README.md`:

```markdown
# Travenor - Destination Booking Platform

A real-time booking platform with two Android apps: **Travenor** (Customer) and **Travenor Admin** (Owner/Manager).

## Project Structure

```
Travenor-Project/
├── Travenor/              # Customer App
├── Travenor-Admin/        # Owner/Admin App
└── Documentation/         # Project guides
```

## Apps

### Travenor (Customer App)
- Browse and book destinations
- Real-time booking status updates
- OTP-based authentication
- Package: `com.travenor.customer`

### Travenor Admin (Owner/Manager App)
- Manage locations and bookings
- Receive real-time booking requests
- Accept/Reject bookings
- Package: `com.travenor.admin`

## Tech Stack

- **UI:** Jetpack Compose
- **Architecture:** MVVM
- **Database:** Firebase Firestore
- **Auth:** Firebase Authentication
- **Messaging:** Firebase Cloud Messaging
- **Language:** Kotlin
- **Async:** Coroutines & Flow

## Prerequisites

- Android Studio (latest)
- JDK 11+
- Firebase project configured
- google-services.json files in both apps

## Setup

1. Clone the repository
2. Open in Android Studio
3. Add `google-services.json` to:
   - `Travenor/app/`
   - `Travenor-Admin/app/`
4. Sync Gradle
5. Run either app

## Building

```bash
# Customer App
./gradlew :Travenor:build

# Admin App
./gradlew :Travenor-Admin:build
```

## Testing

Run both apps simultaneously:
- Device 1: Travenor (Customer)
- Device 2: Travenor-Admin (Owner)

Test booking flow:
1. Customer: Browse destinations
2. Customer: Click "Book Now"
3. Admin: See incoming request instantly
4. Admin: Accept/Reject
5. Customer: See status update instantly

## Deadline

December 21, 2025

## Author

Tarun (Assignment for Cognito Innovations)
```

---

## 🎯 Git Repository Setup

```bash
# Initialize git (in Travenor-Project root)
git init

# Create .gitignore
cat > .gitignore << 'EOF'
*.iml
.gradle
.idea
local.properties
*.keystore
build/
.DS_Store
*.apk
*.jks
gradle.properties
google-services.json
EOF

# Initial commit
git add .
git commit -m "Initial commit: Project structure setup"

# Create meaningful commits after each feature
git commit -m "feat: Implement splash and onboarding screens"
git commit -m "feat: Add authentication flow (OTP)"
git commit -m "feat: Build home and details screens"
git commit -m: "feat: Implement real-time booking sync"
```

---

## 📦 Gradle Files for Both Apps

Both `Travenor/build.gradle` and `Travenor-Admin/build.gradle` should have:

```gradle
android {
    compileSdk 34
    
    defaultConfig {
        minSdk 24
        targetSdk 34
        versionCode 1
        versionName "1.0.0"
    }
}

dependencies {
    // Core
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.6.2'
    
    // Compose
    implementation 'androidx.activity:activity-compose:1.8.0'
    implementation 'androidx.compose.ui:ui:1.5.4'
    implementation 'androidx.compose.material3:material3:1.1.2'
    
    // Firebase
    implementation 'com.google.firebase:firebase-firestore-ktx'
    implementation 'com.google.firebase:firebase-auth-ktx'
    implementation 'com.google.firebase:firebase-messaging-ktx'
    
    // Coroutines
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'
    
    // ViewModel
    implementation 'androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2'
    
    // Image loading
    implementation 'io.coil-kt:coil-compose:2.4.0'
}
```

---

## 🗂️ Project Organization Summary

| Item | Value |
|------|-------|
| **Super Folder Name** | `Travenor-Project` |
| **Customer App Name** | `Travenor` |
| **Admin App Name** | `Travenor-Admin` |
| **Customer Package** | `com.travenor.customer` |
| **Admin Package** | `com.travenor.admin` |
| **Firebase Project** | Shared (one project, two apps) |
| **Git Repo** | Travenor-Project root |
| **Documentation** | Travenor-Project/Documentation/ |

---

## ✅ Folder Creation Checklist

Before you start coding:

- [ ] Create `Travenor-Project/` folder
- [ ] Create `Travenor-Project/Travenor/` folder (customer app)
- [ ] Create `Travenor-Project/Travenor-Admin/` folder (admin app)
- [ ] Create all subfolders (ui/screens, ui/components, viewmodel, data, res/drawable/images)
- [ ] Create `settings.gradle` at root
- [ ] Create `build.gradle` at root
- [ ] Create `README.md` at root
- [ ] Create `.gitignore` at root
- [ ] Create `AndroidManifest.xml` in each app
- [ ] Run `git init` and first commit

---

## 🚀 Ready to Code

After setting up this structure, you can immediately start with:
1. **Copy Antigravity-Quick-Prompts.md to Antigravity**
2. **Start with PROMPT 1** (Project Setup & Dependencies)
3. **Build and test** as you go
4. **Commit after each feature**

---

**Your project structure is now clean, organized, and ready! 🎯**
