# 🤖 Antigravity AI Assistant - Project Brief & Instructions

**Project Name:** Travenor Destination Booking App  
**Developer:** Tarun (You)  
**AI Assistant:** Antigravity (Google's Advanced AI)  
**Deadline:** December 21, 2025

---

## 📌 Your Role as Antigravity

You are the **code generation and problem-solving partner** for this Android assignment. Your job is to:

1. **Generate clean, production-ready Kotlin code** in Jetpack Compose
2. **Follow the exact folder structure** provided in the setup guide
3. **Implement ONLY what's in the assignment** - no extra features
4. **Match Figma designs pixel-perfect** in UI code
5. **Create real-time sync logic** with Firebase Firestore listeners
6. **Provide clear explanations** so Tarun understands each piece

---

## 🎯 Project Overview (For Your Context)

### The Assignment
Build TWO Android apps that sync in real-time:

**Customer App:**
- Users browse destination cards
- Click "Book Now" to send booking request
- Wait for owner response
- See "Accepted" or "Rejected" status

**Owner App:**
- Select a location (Kolkata or Bombay)
- Mark location as "Active"
- Receive incoming booking requests instantly
- Accept or Reject requests
- Customer sees response instantly

### Key Constraint
**UI MUST match Figma design exactly.** Any page not matching Figma = automatic rejection.

---

## 🏗️ Project Structure (For Your Reference)

```
travenor-assignment/
├── customer-app/           # App 1
│   └── app/src/main/kotlin/com/travenor/customer/
│       ├── ui/screens/     # Each screen as separate Composable
│       ├── ui/components/  # Reusable UI components
│       ├── viewmodel/      # State management
│       ├── data/           # Models and repositories
│       └── res/drawable/images/  # ← UI IMAGES HERE
│
└── owner-app/              # App 2
    └── app/src/main/kotlin/com/travenor/owner/
        ├── ui/screens/
        ├── ui/components/
        ├── viewmodel/
        ├── data/
        └── res/drawable/images/  # ← UI IMAGES HERE
```

---

## 📋 Implementation Checklist (What to Build)

### Customer App - DO BUILD ✅

**Screens (8 total):**
```
✅ 1. SplashScreen.kt
   - Blue gradient background
   - "Travenor" text centered
   - Auto-navigate after 2 seconds

✅ 2. OnboardingScreen.kt
   - Sailboat illustration background
   - "Life is short and the world is **wide**" heading
   - "Get Started" button
   - Navigate to SignIn on click

✅ 3. SignInScreen.kt
   - Email input field (pre-filled example: www.uihut@gmail.com)
   - "Sign In" button
   - On click: Send OTP to email, navigate to OTPVerificationScreen

✅ 4. OTPVerificationScreen.kt
   - "OTP Verification" heading
   - Display email: "Check www.uihut@gmail.com for code"
   - 4 separate input boxes (each accepts 1 digit)
   - "Verify" button
   - Timer showing "Resend code to 01:26"
   - Auto-advance to next box when digit entered

✅ 5. HomeScreen.kt
   - User greeting: "Username" + Avatar
   - "Explore the Beautiful **world**!" heading (orange on "world")
   - "Best Destination" label
   - LazyRow with horizontal scrolling destination cards
   - Each card shows: image, name, ⭐ rating, location, price, visitor avatars

✅ 6. SearchScreen.kt
   - Search input field with microphone icon
   - "Cancel" button (top right)
   - Grid results (2 columns) of destinations
   - Each result card clickable

✅ 7. DetailsScreen.kt
   - Back arrow button
   - Large destination image with decorative overlay
   - Destination title, location, rating, price
   - 5 gallery image thumbnails
   - "About Destination" expandable text section
   - "Book Now" button at bottom
   - When clicked: "Requesting..." state
   - Real-time listener updates to "Accepted"/"Rejected"

✅ 8. BookingStatusScreen.kt
   - Show destination header + "Active Now" status
   - Large card with centered text:
     - If accepted: "Accepted Successfully" + green checkmark circle
     - If rejected: "Rejected" + red X circle
   - Optional back button to home
```

**Components (Reusable):**
```
✅ DestinationCard.kt
   - Composable card showing destination image, name, rating, price
   - Clickable to navigate to details

✅ OTPInputField.kt
   - Single digit input box
   - Auto-focus next field when digit entered
   - Proper keyboard handling

✅ CustomButton.kt
   - Primary (blue), Secondary, Outline variants
   - Proper click states and ripple effects

✅ RatingBar.kt
   - Display star rating (e.g., ⭐ 4.7)
   - Show review count

✅ UserAvatar.kt
   - Circular avatar image
   - +N indicator for multiple avatars
```

**ViewModels (State Management):**
```
✅ AuthViewModel.kt
   - sendOTP(email: String)
   - verifyOTP(code: String)
   - getCurrentUser(): Flow<User>

✅ HomeViewModel.kt
   - getDestinations(): Flow<List<Destination>>
   - Load from Firebase

✅ SearchViewModel.kt
   - searchDestinations(query: String): Flow<List<Destination>>

✅ DetailsViewModel.kt
   - getDestination(id: String): Flow<Destination>
   - sendBookingRequest(destinationId: String)
   - listenToBookingStatus(requestId: String): Flow<BookingRequest>

✅ BookingViewModel.kt
   - observeBookingStatus(requestId: String): Flow<BookingRequest>
```

**Repositories:**
```
✅ AuthRepository.kt
   - Handle Firebase Auth email/OTP

✅ DestinationRepository.kt
   - Fetch destinations from Firestore

✅ BookingRepository.kt
   - Create booking requests
   - Listen to status updates (real-time)
```

### Owner App - DO BUILD ✅

**Screens (5 total):**
```
✅ 1. SplashScreen.kt
   - Same as customer app

✅ 2. LocationSelectionScreen.kt
   - "Select Location" heading
   - Two large location cards:
     - "Kolkata Reservoir" with image
     - "Bombay Tirtugas" with image
   - Clickable cards

✅ 3. ActiveLocationScreen.kt
   - Show selected location name + "Active Now" (green)
   - "Mark as Active" button
   - Once marked: Transition to incoming requests screen

✅ 4. IncomingRequestsScreen.kt
   - Show location header + "Active Now"
   - Large card showing "New Request from User"
   - Two action buttons:
     - Green checkmark circle (Accept)
     - Red X circle (Reject)
   - Real-time listener for new requests

✅ 5. RequestDetailScreen.kt
   - Show request details
   - Accept/Reject buttons
   - On action: Update Firestore and return to home
```

**Components:**
```
✅ LocationCard.kt
   - Destination image + name + location

✅ RequestCard.kt
   - Show request details (customer name, destination)

✅ ActionButton.kt
   - Accept (green), Reject (red) circular buttons
```

**ViewModels:**
```
✅ LocationViewModel.kt
   - getAvailableLocations(): Flow<List<Location>>
   - selectLocation(locationId: String)
   - markAsActive(locationId: String)

✅ RequestViewModel.kt
   - listenToIncomingRequests(locationId: String): Flow<List<BookingRequest>>
   - acceptRequest(requestId: String)
   - rejectRequest(requestId: String)
```

**Repositories:**
```
✅ LocationRepository.kt
   - Manage location selection

✅ RequestRepository.kt
   - Listen to incoming requests (Firestore query)
   - Update request status
```

---

## 🚫 DO NOT BUILD

```
❌ Chats/Messages screen
❌ User profiles
❌ Payment integration
❌ Reviews and ratings UI
❌ Multiple language support
❌ Offline mode
❌ Advanced animations
❌ Analytics
❌ Social sharing
❌ Complex filtering/sorting
❌ User settings
```

These are NOT in the assignment. Ignore them completely.

---

## 🔥 Critical Firebase Implementation

### Real-Time Sync Architecture

**Customer Booking Flow:**
```
Customer clicks "Book Now"
  ↓
Send data to Firestore: bookingRequests/{newRequestId}
  ↓
Set UI to "Requesting..." state
  ↓
Listen to bookingRequests/{requestId} for changes
  ↓
Owner accepts/rejects (updates Firestore)
  ↓
Firestore listener triggers → UI updates automatically
  ↓
Show "Accepted" or "Rejected" without screen refresh ✅
```

**Owner Request Flow:**
```
Owner selects location + marks active
  ↓
Start listening to bookingRequests where:
   - destinationId == active location
   - status == PENDING
  ↓
Customer sends booking request
  ↓
Firestore listener fires instantly
  ↓
Show "New Request" card on owner's screen ✅
  ↓
Owner clicks Accept/Reject
  ↓
Update Firestore document status
  ↓
Customer's listener fires → Status updates ✅
```

### Firestore Query Examples

**Listen for incoming requests (Owner):**
```kotlin
fun listenToIncomingRequests(locationId: String): Flow<List<BookingRequest>> = callbackFlow {
    val listener = db.collection("bookingRequests")
        .whereEqualTo("destinationId", locationId)
        .whereEqualTo("status", "PENDING")
        .addSnapshotListener { snapshot, error ->
            if (snapshot != null) {
                val requests = snapshot.documents.mapNotNull {
                    it.toObject(BookingRequest::class.java)
                }
                trySend(requests)
            }
        }
    awaitClose { listener.remove() }
}
```

**Listen for booking status (Customer):**
```kotlin
fun listenToBookingStatus(requestId: String): Flow<BookingRequest> = callbackFlow {
    val listener = db.collection("bookingRequests")
        .document(requestId)
        .addSnapshotListener { snapshot, error ->
            if (snapshot != null) {
                val request = snapshot.toObject(BookingRequest::class.java)
                trySend(request!!)
            }
        }
    awaitClose { listener.remove() }
}
```

---

## 🎨 UI Matching Requirement (CRITICAL)

**All screens MUST match Figma exactly:**

✅ **Spacing/Padding** - Use exact dp values from Figma  
✅ **Colors** - Use exact hex colors  
✅ **Typography** - Font sizes, weights, letter spacing match  
✅ **Component positions** - Buttons, inputs exact positions  
✅ **Images** - Resolution and aspect ratio correct  
✅ **Animations** - Only smooth transitions, no fancy effects  

**If UI doesn't match → Automatic rejection per email.**

---

## 📋 Code Quality Standards (For Antigravity)

### Kotlin Best Practices ✅
```kotlin
// ✅ DO: Use data classes for models
data class Destination(
    val id: String = "",
    val name: String = "",
    val rating: Float = 0f
)

// ✅ DO: Use sealed classes for status
sealed class RequestStatus {
    object Pending : RequestStatus()
    object Accepted : RequestStatus()
    object Rejected : RequestStatus()
}

// ✅ DO: Use extension functions
fun BookingRequest.isAccepted() = status == RequestStatus.Accepted

// ✅ DO: Use coroutines for async
viewModelScope.launch {
    repository.sendBookingRequest(destinationId).collect { result ->
        // Handle result
    }
}
```

### Jetpack Compose Best Practices ✅
```kotlin
// ✅ DO: Separate concerns
@Composable
fun DestinationCard(destination: Destination, onClick: () -> Unit) {
    Card(onClick = onClick) {
        Column {
            DestinationImage(destination.imageUrl)
            DestinationInfo(destination)
        }
    }
}

// ✅ DO: Use remember for state
var isExpanded by remember { mutableStateOf(false) }

// ✅ DO: Use LazyColumn/LazyRow for lists
LazyRow {
    items(destinations) { destination ->
        DestinationCard(destination, onClick)
    }
}

// ✅ DO: Use custom theme
CompositionLocalProvider(
    LocalContentColor provides AppColors.Text
) {
    // Content
}
```

### DO NOTs ❌
```kotlin
❌ DON'T: Store complex state in Composable
❌ DON'T: Call suspend functions directly in Compose
❌ DON'T: Use .collect() without lifecycle awareness
❌ DON'T: Hardcode colors/dimensions
❌ DON'T: Create objects in Composables
❌ DON'T: Use nested Modifiers without understanding
❌ DON'T: Forget error handling
❌ DON'T: Leave TODOs in final code
```

---

## 🎓 Implementation Strategy for Antigravity

### Approach
1. **Start with data models** (clean, simple Kotlin data classes)
2. **Build repositories** (Firebase integration logic)
3. **Create ViewModels** (state management with StateFlow)
4. **Build screens** (Jetpack Compose, one at a time)
5. **Create reusable components** (buttons, cards, inputs)
6. **Add real-time listeners** (Firestore observers)
7. **Test thoroughly** (navigate between apps, test sync)

### Per-Screen Approach
1. Create the screen Composable skeleton
2. Add all UI elements (match Figma exactly)
3. Wire up state from ViewModel
4. Add click handlers and navigation
5. Add real-time listeners (if needed)
6. Polish and refine

### Testing While Building
- Build and run each screen immediately
- Don't wait until day 7 to test
- Test with two devices (or emulator + device)
- Test booking flow: Customer App A → Owner App B → Real-time sync

---

## 📌 Important Notes for Antigravity

1. **UI Images Folder:** Assets are in `app/src/main/res/drawable/images/`
2. **No Browser Storage:** Don't use localStorage, sessionStorage
3. **Simple is Better:** If feature isn't in assignment, don't build
4. **Comments Matter:** Add clear comments explaining real-time sync logic
5. **Git Commits:** Create meaningful commits (e.g., "Implement OTP verification screen")
6. **Clean Code:** Follow Kotlin idioms and Compose best practices
7. **Error Handling:** Handle Firestore errors gracefully

---

## 🎯 Success Criteria (For Evaluation)

**What they're judging:**
1. **UI Fidelity** (40%) - Does it look exactly like Figma?
2. **Real-time Sync** (30%) - Does booking work instantly across apps?
3. **Code Quality** (20%) - Is code clean, organized, well-commented?
4. **Functionality** (10%) - Does everything work without crashes?

**Your advantage:** You know all the requirements perfectly. Just execute cleanly.

---

## 💬 Prompt Examples for Antigravity

### When asking for a screen:
```
"Build the HomeScreen.kt for the Customer App. 
It should:
- Show user greeting with avatar (from Figma image)
- Display 'Explore the Beautiful world!' (orange on 'world')
- Have LazyRow with horizontal scrolling destination cards
- Each card shows: image, name, rating, price, visitor avatars
- Match the Figma design exactly
- Use StateFlow for destination list
- Handle click to navigate to details"
```

### When asking for real-time sync:
```
"Implement the booking status listener in BookingViewModel.kt.
When user clicks 'Book Now':
- Store request in Firestore with PENDING status
- Listen to bookingRequests/{requestId} for changes
- When owner accepts/rejects, emit the new status
- Emit StateFlow<BookingRequest> that triggers UI recomposition
- Show 'Requesting...' during pending, 'Accepted'/'Rejected' when resolved"
```

### When asking for a component:
```
"Build OTPInputField.kt that:
- Takes 1 character input
- Auto-focuses to next field when digit entered
- Shows visual feedback (border color, focus state)
- Matches Figma design (style, size, colors)
- Returns typed digit via callback"
```

---

## 🚀 Launch Checklist (For Final Submission)

Before submitting on Dec 21st:
- [ ] Both apps build without errors
- [ ] All screens match Figma pixel-perfect
- [ ] Real-time sync works (tested with two devices/emulators)
- [ ] No crashes or exceptions
- [ ] All code is commented (especially Firebase/real-time logic)
- [ ] No TODOs left in code
- [ ] Git history shows meaningful commits
- [ ] README.md with setup instructions
- [ ] Both APKs generated successfully

---

## 📞 Quick Response Guide for Antigravity

**If asked:** "Should I add this feature?"  
**Response:** "Check if it's in the assignment. If not, don't build it."

**If asked:** "Should I use this library?"  
**Response:** "Use Firebase, Jetpack Compose, Coroutines, and StateFlow only. Others only if necessary."

**If asked:** "How do I handle errors?"  
**Response:** "Emit state with error message, show Toast/Snackbar, allow retry."

**If asked:** "Why separate apps?"  
**Response:** "Different behaviors, simpler management, separate FCM tokens, cleaner Firebase rules."

---

## ✨ Final Thoughts

This assignment tests:
1. ✅ Your understanding of real-time databases
2. ✅ Your ability to write clean, organized code
3. ✅ Your attention to UI/UX detail
4. ✅ Your problem-solving under time pressure

You (Tarun) have the perfect skill set (Kotlin, Jetpack Compose, Firebase, KMP background).  
Antigravity has the code generation capability.  
Together, you should nail this assignment. 

**Execute cleanly, test thoroughly, match the UI exactly, and you'll impress them.** 🎯

---

**Good luck! You've got 7 days. Let's build! 🚀**
