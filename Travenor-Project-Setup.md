# 🎯 Travenor Project - Complete Setup & Execution Plan

**Deadline:** December 21, 2025  
**Days Available:** 7 days  
**Status:** Assignment Level Implementation (No Over-Engineering)

---

## 📋 Executive Summary

Build TWO Android apps (Customer App + Owner App) with real-time booking synchronization. Focus on **exact UI matching**, **clean code**, and **core functionality only**. No advanced features, no experimentation—just the assignment requirements.

---

## 🏗️ Project Architecture Overview

### Tech Stack (Fixed)
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Architecture:** MVVM with Repository Pattern
- **Database:** Firebase Firestore (Real-time sync)
- **Authentication:** Firebase Auth (Email + OTP)
- **Notifications:** FCM + WorkManager (Background handling)
- **Networking:** Retrofit + Coroutines
- **State Management:** StateFlow / ViewModel

### Two Separate Projects (Different Folders)

```
travenor-assignment/
├── customer-app/                 # Customer App
│   ├── app/
│   ├── build.gradle
│   └── ...
│
└── owner-app/                    # Owner App
    ├── app/
    ├── build.gradle
    └── ...
```

**Why separate folders?**
- Two different apps with different behaviors
- Easier to manage Git commits separately
- Cleaner Firebase messaging rules (one FCM token per app)
- Simpler to build and test independently

---

## 📁 Folder Structure (For Each App)

### Customer App Structure

```
customer-app/
├── app/src/main/
│   ├── kotlin/com/travenor/customer/
│   │   ├── ui/
│   │   │   ├── screens/
│   │   │   │   ├── SplashScreen.kt
│   │   │   │   ├── OnboardingScreen.kt
│   │   │   │   ├── SignInScreen.kt
│   │   │   │   ├── OTPVerificationScreen.kt
│   │   │   │   ├── HomeScreen.kt
│   │   │   │   ├── SearchScreen.kt
│   │   │   │   ├── DetailsScreen.kt
│   │   │   │   └── BookingStatusScreen.kt
│   │   │   │
│   │   │   ├── components/
│   │   │   │   ├── DestinationCard.kt
│   │   │   │   ├── OTPInputField.kt
│   │   │   │   ├── CustomButton.kt
│   │   │   │   ├── RatingBar.kt
│   │   │   │   └── UserAvatar.kt
│   │   │   │
│   │   │   ├── theme/
│   │   │   │   ├── Color.kt
│   │   │   │   ├── Typography.kt
│   │   │   │   └── Theme.kt
│   │   │   │
│   │   │   └── navigation/
│   │   │       └── CustomerNavigation.kt
│   │   │
│   │   ├── viewmodel/
│   │   │   ├── SplashViewModel.kt
│   │   │   ├── AuthViewModel.kt
│   │   │   ├── HomeViewModel.kt
│   │   │   ├── SearchViewModel.kt
│   │   │   ├── DetailsViewModel.kt
│   │   │   └── BookingViewModel.kt
│   │   │
│   │   ├── data/
│   │   │   ├── model/
│   │   │   │   ├── Destination.kt
│   │   │   │   ├── BookingRequest.kt
│   │   │   │   ├── User.kt
│   │   │   │   └── RequestStatus.kt
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── AuthRepository.kt
│   │   │   │   ├── DestinationRepository.kt
│   │   │   │   └── BookingRepository.kt
│   │   │   │
│   │   │   └── remote/
│   │   │       └── FirebaseManager.kt
│   │   │
│   │   ├── MainActivity.kt
│   │   └── App.kt
│   │
│   └── res/
│       ├── drawable/
│       │   └── images/              # ← UI Images Folder
│       │       ├── onboard_bg.png
│       │       ├── destination_*.png
│       │       └── ...
│       │
│       └── values/
│           ├── strings.xml
│           └── dimens.xml
│
├── build.gradle
├── AndroidManifest.xml
└── local.properties
```

### Owner App Structure

```
owner-app/
├── app/src/main/
│   ├── kotlin/com/travenor/owner/
│   │   ├── ui/
│   │   │   ├── screens/
│   │   │   │   ├── SplashScreen.kt
│   │   │   │   ├── LocationSelectionScreen.kt
│   │   │   │   ├── ActiveLocationScreen.kt
│   │   │   │   ├── IncomingRequestsScreen.kt
│   │   │   │   └── RequestDetailScreen.kt
│   │   │   │
│   │   │   ├── components/
│   │   │   │   ├── LocationCard.kt
│   │   │   │   ├── RequestCard.kt
│   │   │   │   ├── ActionButton.kt
│   │   │   │   └── StatusIndicator.kt
│   │   │   │
│   │   │   ├── theme/
│   │   │   │   ├── Color.kt
│   │   │   │   ├── Typography.kt
│   │   │   │   └── Theme.kt
│   │   │   │
│   │   │   └── navigation/
│   │   │       └── OwnerNavigation.kt
│   │   │
│   │   ├── viewmodel/
│   │   │   ├── SplashViewModel.kt
│   │   │   ├── LocationViewModel.kt
│   │   │   ├── RequestViewModel.kt
│   │   │   └── NotificationViewModel.kt
│   │   │
│   │   ├── data/
│   │   │   ├── model/
│   │   │   │   ├── Location.kt
│   │   │   │   ├── BookingRequest.kt
│   │   │   │   ├── Owner.kt
│   │   │   │   └── RequestStatus.kt
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── LocationRepository.kt
│   │   │   │   ├── RequestRepository.kt
│   │   │   │   └── NotificationRepository.kt
│   │   │   │
│   │   │   └── remote/
│   │   │       ├── FirebaseManager.kt
│   │   │       ├── FCMManager.kt
│   │   │       └── WorkerManager.kt
│   │   │
│   │   ├── MainActivity.kt
│   │   └── App.kt
│   │
│   └── res/
│       └── drawable/
│           └── images/              # ← UI Images Folder
│               ├── location_*.png
│               └── ...
│
├── build.gradle
├── AndroidManifest.xml
└── local.properties
```

---

## 🎨 UI Images Folder Details

### Location: `app/src/main/res/drawable/images/`

**For Customer App:**
```
images/
├── onboard_sailboat.png          # Onboarding illustration
├── destination_kolkata.png       # Destination card images
├── destination_bombay.png
├── user_avatar_placeholder.png
├── location_pin.png
├── star_icon.png
├── bookmark_icon.png
└── gallery_sample_*.png          # Gallery images for details
```

**For Owner App:**
```
images/
├── location_kolkata.png          # Location selection images
├── location_bombay.png
├── map_background.png
└── active_status_icon.png
```

**Note:** You can:
1. Use the images from the Figma design screenshots
2. Download high-res versions from the Figma file
3. Use placeholder images initially, replace with real ones later
4. Put them directly in `drawable/` or in `drawable-xhdpi/` for different densities

---

## 🔄 Core Features (Assignment-Level Only)

### Customer App - Exact Requirements

**Required Screens:**
1. ✅ **Splash** - 2-3 sec delay
2. ✅ **Onboarding** - "Life is short and world is wide" message + Get Started button
3. ✅ **Sign In** - Email input + Sign In button
4. ✅ **OTP Verification** - 4 digit input boxes + Verify button + Timer
5. ✅ **Home** - User greeting + Horizontal scrolling destination cards
6. ✅ **Search** - Search bar + Grid results
7. ✅ **Details** - Full destination info + Book Now button
8. ✅ **Status** - Accepted/Rejected message with checkmark/X icon

**Features NOT to implement:**
- ❌ Deep linking
- ❌ Multiple language support
- ❌ Offline caching (beyond basics)
- ❌ Analytics tracking
- ❌ Crash reporting
- ❌ Advanced animations (just smooth transitions)

### Owner App - Exact Requirements

**Required Screens:**
1. ✅ **Splash** - 2-3 sec delay
2. ✅ **Location Selection** - Two location cards (Kolkata, Bombay)
3. ✅ **Mark as Active** - Button to set location active
4. ✅ **Incoming Requests** - Card showing new requests
5. ✅ **Accept/Reject** - Two buttons with icons

**Features NOT to implement:**
- ❌ Multiple locations management
- ❌ Request history
- ❌ Analytics
- ❌ Push notification UI (just handle silently)

---

## 📊 Data Models (Shared Between Apps)

```kotlin
// Destination.kt
data class Destination(
    val id: String = "",
    val name: String = "",
    val location: String = "",
    val city: String = "", // "Kolkata" or "Bombay"
    val imageUrl: String = "",
    val rating: Float = 4.7f,
    val reviewCount: Int = 2498,
    val pricePerPerson: Double = 59.0,
    val description: String = "",
    val visitorCount: Int = 50
)

// BookingRequest.kt
data class BookingRequest(
    val id: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerAvatar: String = "",
    val destinationId: String = "",
    val ownerId: String = "",
    val status: RequestStatus = RequestStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis()
)

enum class RequestStatus {
    PENDING, ACCEPTED, REJECTED
}

// User.kt
data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val avatar: String = ""
)
```

---

## 🔥 Firebase Setup (Minimal)

### Collections Structure

```
firestore/
├── destinations/
│   ├── dest001/
│   │   ├── name: "Kolkata Reservoir"
│   │   ├── city: "Kolkata"
│   │   ├── imageUrl: "..."
│   │   ├── rating: 4.7
│   │   └── ...
│   └── dest002/
│
├── bookingRequests/
│   ├── req001/
│   │   ├── customerId: "user123"
│   │   ├── destinationId: "dest001"
│   │   ├── status: "PENDING"
│   │   └── ...
│   └── req002/
│
├── owners/
│   ├── owner001/
│   │   ├── activeLocation: "dest001"
│   │   └── ...
│   └── owner002/
│
└── users/
    ├── user001/
    │   ├── name: "Username"
    │   ├── email: "user@gmail.com"
    │   └── ...
    └── user002/
```

### Firestore Security Rules (Development)

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Allow authenticated users to read destinations
    match /destinations/{document=**} {
      allow read: if request.auth != null;
    }
    
    // Allow users to read/write their own data
    match /users/{userId} {
      allow read, write: if request.auth.uid == userId;
    }
    
    // Allow booking requests
    match /bookingRequests/{requestId} {
      allow read, write: if request.auth != null;
    }
    
    // Allow owners to manage active locations
    match /owners/{ownerId} {
      allow read, write: if request.auth.uid == ownerId;
    }
  }
}
```

---

## 📱 Implementation Priority (7-Day Timeline)

### **Day 1-2: Project Setup & Authentication**
- [ ] Create two Android projects
- [ ] Firebase setup (Firestore, Auth, FCM)
- [ ] Configure Email + OTP authentication
- [ ] Create base navigation structure
- [ ] Set up MVVM with dependency injection

**Deliverable:** Both apps can sign in/verify OTP

### **Day 3: Customer App - UI Screens**
- [ ] Splash screen
- [ ] Onboarding screen
- [ ] Sign In + OTP screens
- [ ] Home screen with card list
- [ ] Search screen

**Deliverable:** Customer app navigates through all screens

### **Day 4: Customer App - Booking Logic**
- [ ] Details screen with full info
- [ ] Book Now button implementation
- [ ] Real-time status listener
- [ ] Status display (Accepted/Rejected)

**Deliverable:** Customer can book and see status updates

### **Day 5: Owner App - Core Features**
- [ ] Splash screen
- [ ] Location selection
- [ ] Mark as Active button
- [ ] Incoming requests listener
- [ ] Request card UI

**Deliverable:** Owner can select location and receive requests

### **Day 6: Owner App - Accept/Reject + Polish**
- [ ] Accept/Reject buttons
- [ ] Status update to Firestore
- [ ] Background notification handling
- [ ] Real-time sync testing between apps

**Deliverable:** Complete flow works (Customer books → Owner receives → Owner accepts → Customer sees status)

### **Day 7: Final Polish & Submission**
- [ ] Exact Figma UI matching
- [ ] Code cleanup and comments
- [ ] Test all real-time sync scenarios
- [ ] Package both apps
- [ ] Submit before deadline

**Deliverable:** Production-ready code with perfect UI match

---

## 🎯 Code Quality Guidelines (For Antigravity)

### DO's ✅
- ✅ Use Jetpack Compose for all UI
- ✅ Separate concerns: Screens, Components, ViewModels, Repositories
- ✅ Use StateFlow for state management
- ✅ Implement proper error handling
- ✅ Add meaningful comments
- ✅ Follow Kotlin naming conventions
- ✅ Use coroutines for async operations
- ✅ Implement MVVM pattern strictly

### DON'Ts ❌
- ❌ Don't use imperative code in Compose
- ❌ Don't mix UI logic with business logic
- ❌ Don't hardcode values (use constants/enums)
- ❌ Don't use findViewById (Jetpack Compose only)
- ❌ Don't implement features not in the assignment
- ❌ Don't over-engineer or add "nice-to-haves"
- ❌ Don't use deprecated APIs
- ❌ Don't forget to handle null cases

---

## 🔐 Security Basics

- Use Firebase Auth for email/OTP (no custom auth)
- Don't store sensitive data in local SharedPreferences
- Use HTTPS only for API calls
- Validate all user inputs before sending to Firestore
- Don't log sensitive data
- Use ProGuard/R8 for code obfuscation

---

## 📦 Submission Checklist

**Before December 21st, 2025, 11:59 PM:**

- [ ] Both apps compile without errors
- [ ] All screens match Figma design exactly
- [ ] Real-time sync works (Customer → Owner → Customer)
- [ ] Background notifications are handled
- [ ] Code is clean and well-commented
- [ ] No TODOs or placeholder comments
- [ ] Both APKs can be built
- [ ] Git history is clean (meaningful commits)
- [ ] README.md included (setup instructions)
- [ ] Firebase configuration included

---

## 🎓 Key Success Factors

1. **UI Fidelity First** - Spend 30% time matching Figma exactly
2. **Real-time Sync Second** - Spend 40% time on Firebase listeners
3. **Code Quality Last** - Spend 30% time on clean code
4. **Test Frequently** - Don't wait until day 7 to test
5. **Keep It Simple** - If it's not in the assignment, don't build it

---

## 📞 Quick Reference

**Firebase Collections:**
- `destinations` - Read-only list of all destinations
- `bookingRequests` - Core sync point between apps
- `owners` - Store active location per owner
- `users` - Store user profile info

**Real-time Listeners:**
- Customer: Listen to `bookingRequests/{requestId}` for status changes
- Owner: Listen to `bookingRequests` where `status == PENDING` and `destinationId == active`

**Authentication:**
- Use Firebase Auth email+password initially
- OTP can be a mock (e.g., always "1234") or real Firebase OTP
- Store user ID after login

---

## ✨ Final Note

This is an **assignment**, not a production app. The goal is to:
1. ✅ Show clean code ability
2. ✅ Demonstrate real-time sync understanding
3. ✅ Match UI design exactly
4. ✅ Implement MVVM properly
5. ✅ Show problem-solving skills

Focus on these 5 things, ignore everything else. You've got this! 🚀

---

**Good luck! Start building! 💪**
