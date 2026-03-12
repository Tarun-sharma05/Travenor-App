# 🚀 Quick Start - First Prompts for Antigravity

Copy and paste these prompts directly into Google Antigravity. Each section is a complete, ready-to-use prompt.

---

## ✅ PROMPT 1: Project Setup & Dependencies

```
I'm building the Travenor Destination Booking app - two Android apps that sync in real-time using Firebase.

Setup Requirements:
1. Create two separate Android projects: customer-app and owner-app
2. Each app needs these dependencies:
   - Jetpack Compose (latest)
   - Firebase (Firestore, Authentication, Cloud Messaging)
   - Kotlin Coroutines and Flow
   - Retrofit (for API calls, optional)
   - Lifecycle and ViewModel extensions
   - Coil (for image loading)

Create:
1. A clean build.gradle template for both apps with all dependencies
2. A basic Theme.kt file with Material Design 3 colors
3. A Color.kt file with these exact colors:
   - Primary Blue: #0066FF
   - Success Green: #34A853
   - Accent Orange: #FF9900
   - Background Light: #F5F5F5
   - Text Dark: #1F1F1F
4. A basic MainActivity.kt for both apps with navigation setup

Make sure everything follows Kotlin best practices.
```

---

## ✅ PROMPT 2: Data Models & Repositories

```
Create these Kotlin data classes and repositories for the Travenor app:

Data Classes (put in data/model/):
1. Destination.kt - with fields: id, name, location, city, imageUrl, rating (Float), reviewCount (Int), pricePerPerson (Double), description, visitorCount
2. BookingRequest.kt - with fields: id, customerId, customerName, destinationAvatar, destinationId, ownerId, status (enum: PENDING/ACCEPTED/REJECTED), createdAt (Long), respondedAt (Long)
3. User.kt - with fields: id, name, email, avatar
4. Location.kt - for owner app: id, name, city, imageUrl
5. RequestStatus enum - with PENDING, ACCEPTED, REJECTED

Repositories (put in data/repository/):
1. AuthRepository.kt - with methods:
   - sendOTP(email: String): Flow<Result>
   - verifyOTP(code: String): Flow<Result>
   - getCurrentUser(): Flow<User>

2. DestinationRepository.kt - with methods:
   - getDestinations(): Flow<List<Destination>>
   - getDestination(id: String): Flow<Destination>

3. BookingRepository.kt - with methods:
   - sendBookingRequest(customerId: String, destinationId: String): Flow<String> // returns requestId
   - listenToBookingStatus(requestId: String): Flow<BookingRequest>
   - acceptRequest(requestId: String): Flow<Result>
   - rejectRequest(requestId: String): Flow<Result>

4. LocationRepository.kt - with methods:
   - getAvailableLocations(): Flow<List<Location>>
   - markLocationActive(ownerId: String, locationId: String): Flow<Result>

Make sure:
- All repositories use Firebase Firestore
- All methods return Flow<> for reactive updates
- Error handling is included
- Comments explain real-time sync logic
```

---

## ✅ PROMPT 3: Customer App - Authentication Screens

```
Build the Customer App authentication flow with these screens:

1. SplashScreen.kt
   - Blue gradient background (#0066FF)
   - "Travenor" text centered (white, large, bold)
   - Auto-navigate to OnboardingScreen after 2 seconds using LaunchedEffect
   - ViewModel: SplashViewModel with navigation logic

2. OnboardingScreen.kt
   - Illustration image (from drawable/images/onboard_sailboat.png)
   - Main text: "Life is short and the world is " with "wide" in orange (#FF9900)
   - Description text: "At Friends tours and travel, we customize reliable and trustworthy educational tours..."
   - "Get Started" button (blue #0066FF, full width)
   - On click: Navigate to SignInScreen
   - ViewModel: OnboardingViewModel

3. SignInScreen.kt
   - Back arrow button (top left)
   - "Sign in now" heading
   - "Please sign in to continue our app" subtitle
   - Email input field (outlined, hint text: "Enter your email")
   - Pre-fill example: "www.uihut@gmail.com"
   - "Sign In" button (blue, full width)
   - On click:
     - Call AuthRepository.sendOTP(email)
     - Show loading state
     - Navigate to OTPVerificationScreen
   - ViewModel: AuthViewModel with:
     - var email: StateFlow<String>
     - fun sendOTP(): StateFlow<Result>
     - Error handling with Snackbar

4. OTPVerificationScreen.kt
   - "OTP Verification" heading
   - "Please check your email [email] to see the verification code" subtitle
   - 4 separate OTPInputField components in Row (each 1 character)
   - "Verify" button (blue, full width)
   - "Resend code to" + Timer showing countdown (01:26 format)
   - When 1 character entered in each field → auto-advance focus to next
   - On "Verify" click:
     - Call AuthRepository.verifyOTP(combinedCode)
     - If success: Navigate to HomeScreen (clear backstack)
     - If error: Show error message
   - ViewModel: AuthViewModel with:
     - var otp: StateFlow<String>
     - var timerCount: StateFlow<Int>
     - fun verifyOTP(): StateFlow<Result>
     - Countdown timer logic (starts at 86 seconds = 01:26)

All screens should:
- Use Jetpack Compose Scaffold with proper top bars
- Match the Figma design exactly (spacing, colors, fonts)
- Have proper error handling
- Show loading states where needed
- Be recomposition-safe
```

---

## ✅ PROMPT 4: Customer App - Home & Details Screens

```
Build the Customer App home and details flow:

1. HomeScreen.kt
   - Scaffold with no top bar
   - Top section:
     - User avatar + "Username" (left side)
     - "Explore the Beautiful " + "world" (orange) heading
   - Middle section:
     - "Best Destination" label
     - LazyRow with horizontal scrolling destination cards
     - Each card calls DestinationCard component
   - ViewModel: HomeViewModel with:
     - var destinations: StateFlow<List<Destination>>
     - init block: Call repo.getDestinations() on launch
     - Navigation handler

2. SearchScreen.kt
   - Top bar with "Search" title and "Cancel" button
   - Search input field (with microphone icon hint)
   - "Search Places" label below
   - LazyVerticalGrid (2 columns) of destination cards
   - Real-time filtering as user types
   - ViewModel: SearchViewModel with:
     - var searchQuery: StateFlow<String>
     - var searchResults: StateFlow<List<Destination>>
     - fun searchDestinations(query: String) - filters destinations

3. DetailsScreen.kt
   - Back arrow button (top left, clickable to go back)
   - "Details" text (top center)
   - Large destination image from params (high resolution)
   - Destination info below:
     - Name (large bold)
     - Location with pin icon
     - Rating with stars (e.g., ⭐ 4.7 (2498 reviews))
     - Price per person (blue text)
     - 5 gallery thumbnail images in Row
   - "About Destination" expandable text section
   - "Read More" link
   - "Book Now" button at bottom (blue, full width)
   - States:
     - "Book Now" - clickable
     - "Requesting..." - loading state (button disabled)
     - "Accepted Successfully" - green checkmark icon, green background
     - "Rejected" - red X icon, red background
   - ViewModel: DetailsViewModel with:
     - var destination: StateFlow<Destination>
     - var bookingStatus: StateFlow<BookingStatus>
     - fun sendBookingRequest(destinationId)
     - Real-time listener updates bookingStatus

All screens should:
- Use MVVM with StateFlow
- Have proper navigation
- Match Figma design exactly
- Handle loading/error states
- Be responsive to screen sizes
```

---

## ✅ PROMPT 5: Customer App - Reusable Components

```
Build these reusable Jetpack Compose components:

1. DestinationCard.kt
   - Dimensions: 160.dp height, full width
   - Contains:
     - Card background with corner radius 12.dp
     - Image at top (160.dp height, ContentScale.Crop)
     - Bookmark icon (top right, white)
     - Gradient overlay at bottom
   - Content inside gradient:
     - Destination name (bold)
     - Location with pin icon
     - Rating with stars
     - Price (blue color)
   - Clickable: onClick callback
   - Takes Destination object as parameter

2. OTPInputField.kt
   - Single digit input field
   - Square shape (48.dp x 48.dp)
   - Centered text, large font
   - Border/background states:
     - Default: gray border
     - Focused: blue border
     - Filled: show dot or number
   - Keyboard type: Number
   - Max length: 1
   - On digit entered: Call onNext() callback to focus next field
   - On backspace: Call onPrevious() callback if field empty

3. CustomButton.kt - Primary variant
   - Full width by default
   - Height: 48.dp
   - Background: blue (#0066FF)
   - Text: white, bold
   - Corner radius: 8.dp
   - Ripple effect on click
   - Loading state:
     - Disabled = true
     - Show CircularProgressIndicator instead of text
   - Parameters: text, onClick, enabled, isLoading

4. RatingBar.kt
   - Show filled stars for rating
   - Example: ⭐ 4.7 (2498)
   - Text color: gray
   - Parameters: rating (Float), reviewCount (Int)

5. UserAvatar.kt
   - Circular image
   - Size: 40.dp (default, customizable)
   - Parameters: imageUrl (String), username (String)

6. ExpandableText.kt
   - Long text that can expand/collapse
   - Default: show first 3 lines
   - "Read More" link to expand
   - Smooth transition

All components should:
- Use Jetpack Compose best practices
- Have default parameters
- Be reusable across screens
- Match Material Design 3 style
- Have proper accessibility labels
```

---

## ✅ PROMPT 6: Owner App - Core Screens

```
Build the Owner App screens:

1. SplashScreen.kt
   - Same as Customer App (reusable)

2. LocationSelectionScreen.kt
   - "Select Location" heading
   - Two large cards displayed vertically:
     - Kolkata Reservoir card:
       - Image from drawable/images/location_kolkata.png
       - Name: "Kolkata Reservoir"
       - Location: "Kolkata, India"
       - Price: "$894/Person"
     - Bombay Tirtugas card:
       - Image from drawable/images/location_bombay.png
       - Name: "Bombay Tirtugas"
       - Location: "Bombay, India"
       - Price: "$894/Person"
   - On card click: Navigate to ActiveLocationScreen with selected locationId
   - ViewModel: LocationViewModel with:
     - var locations: StateFlow<List<Location>>
     - var selectedLocation: StateFlow<Location?>

3. ActiveLocationScreen.kt
   - Header showing selected location name + "Active Now" (green badge)
   - Large empty state or incoming requests placeholder
   - "Mark as Active" button (blue, full width)
   - On click:
     - Call LocationRepository.markLocationActive(ownerId, locationId)
     - Start listening for incoming requests
     - Navigate to IncomingRequestsScreen or update state
   - ViewModel: LocationViewModel with:
     - fun markLocationActive(locationId: String): StateFlow<Result>

4. IncomingRequestsScreen.kt
   - Header: Selected location name + "Active Now" (green)
   - Center of screen:
     - Large card with text: "New Request from User"
     - Destination name shown
   - Two action buttons at bottom:
     - Left button: Green checkmark circle icon (Accept)
     - Right button: Red X circle icon (Reject)
   - On Accept:
     - Update Firestore: bookingRequests/{requestId} status = ACCEPTED
     - Slight animation/feedback
     - Show next request or empty state
   - On Reject:
     - Update Firestore: bookingRequests/{requestId} status = REJECTED
     - Show next request or empty state
   - Real-time listener:
     - Listen to bookingRequests where destinationId == active && status == PENDING
     - Show new requests as they arrive
   - ViewModel: RequestViewModel with:
     - var incomingRequests: StateFlow<List<BookingRequest>>
     - var currentRequest: StateFlow<BookingRequest?>
     - fun listenToRequests(locationId: String)
     - fun acceptRequest(requestId: String): StateFlow<Result>
     - fun rejectRequest(requestId: String): StateFlow<Result>
     - Real-time listener from Firestore

All screens should:
- Follow MVVM pattern
- Have proper real-time listeners
- Match Figma design exactly
- Handle loading and error states
- Update Firestore correctly
```

---

## ✅ PROMPT 7: Real-Time Sync Implementation

```
Implement the real-time synchronization between Customer and Owner apps:

In BookingViewModel.kt (Customer App):
- When user clicks "Book Now":
  1. Create BookingRequest with status = PENDING
  2. Save to Firestore: db.collection("bookingRequests").document(newId).set(request)
  3. Store the requestId in ViewModel
  4. Start listening: listenToBookingStatus(requestId)
  5. Update UI to "Requesting..." state
  
- listenToBookingStatus(requestId) should:
  1. Use callbackFlow to create a Flow
  2. Add snapshot listener to bookingRequests/{requestId}
  3. Emit the BookingRequest whenever document changes
  4. Automatically update StateFlow, triggering Compose recomposition
  5. Handle errors gracefully

In RequestViewModel.kt (Owner App):
- When location is marked "Active":
  1. Start listening to incoming requests
  2. Query: bookingRequests where (destinationId == activeLocationId AND status == PENDING)
  3. Use callbackFlow with addSnapshotListener
  4. Emit List<BookingRequest> whenever query results change
  5. Update currentRequest to show to owner

- acceptRequest(requestId) should:
  1. Update Firestore: db.collection("bookingRequests").document(requestId).update("status", "ACCEPTED")
  2. Also update "respondedAt" timestamp
  3. The Firestore listener in Customer App detects change automatically
  4. Customer's UI updates without any polling

Key Implementation Details:
- Use Firebase's addSnapshotListener for real-time updates
- Use callbackFlow { } for Flow creation
- Emit data whenever snapshot arrives
- Handle errors in snapshotListener callback
- Close listener in awaitClose block
- No polling, no manual refresh needed

Example code pattern:
\`\`\`kotlin
fun listenToBookingStatus(requestId: String): Flow<BookingRequest> = callbackFlow {
    val listener = db.collection("bookingRequests")
        .document(requestId)
        .addSnapshotListener { snapshot, error ->
            if (snapshot != null) {
                val request = snapshot.toObject(BookingRequest::class.java)
                if (request != null) {
                    trySend(request)
                }
            } else if (error != null) {
                // Handle error
            }
        }
    
    awaitClose { listener.remove() }
}
\`\`\`

Make sure:
- No delays or polling
- Instant updates when Firestore changes
- Proper error handling
- Comments explaining the flow
```

---

## ✅ PROMPT 8: Firebase Configuration & Testing

```
Set up Firebase for the Travenor project:

1. Create a FirebaseManager.kt singleton (in data/remote/):
   - Initialize Firebase
   - Get Firestore instance
   - Get Auth instance
   - Get FCM instance
   - Methods for database access

2. Create initial Firestore data:
   - Add 2 destinations:
     * Kolkata Reservoir (city: Kolkata, rating: 4.7, price: $59, reviews: 2498)
     * Bombay Tirtugas (city: Bombay, rating: 4.5, price: $89, reviews: 1200)
   - Create empty bookingRequests collection (will be populated during flow)
   - Create owners collection with sample owners

3. Firestore Security Rules (development - permissive):
   \`\`\`
   match /databases/{database}/documents {
     match /destinations/{doc=**} {
       allow read: if request.auth != null;
     }
     match /bookingRequests/{doc=**} {
       allow read, write: if request.auth != null;
     }
     match /owners/{ownerId} {
       allow read, write: if request.auth.uid == ownerId;
     }
     match /users/{userId} {
       allow read, write: if request.auth.uid == userId;
     }
   }
   \`\`\`

4. Testing checklist:
   - Customer App can sign in
   - Customer can browse destinations
   - Customer can click "Book Now" and see "Requesting..."
   - Open Owner App with same Firebase project
   - Owner can select location and mark active
   - Owner immediately sees incoming request (no delay!)
   - Owner clicks Accept
   - Customer's screen IMMEDIATELY shows "Accepted Successfully" (no manual refresh)
   - Test Reject flow similarly
   - Test with 2 emulators/devices simultaneously

Make sure:
- Google-Services.json configured for both apps
- Both apps point to same Firebase project
- Real-time listeners working (watch console logs)
- No crashes when switching between apps
```

---

## 🎯 Execution Order

Use these prompts in this order:
1. **Prompt 1** - Setup dependencies ← START HERE
2. **Prompt 2** - Create data models and repositories
3. **Prompt 3** - Build authentication screens
4. **Prompt 4** - Build home and details screens
5. **Prompt 5** - Create reusable components
6. **Prompt 6** - Build owner app screens
7. **Prompt 7** - Implement real-time sync
8. **Prompt 8** - Firebase setup and testing

---

## 💡 Tips

- After each prompt, build and test immediately
- Don't wait to test all features at the end
- If something looks wrong, ask Antigravity: "This doesn't match Figma. Here's the Figma screenshot. Fix this."
- Keep your Figma design open side-by-side
- Test with two devices/emulators running apps simultaneously
- Create meaningful Git commits after each feature

---

**Good luck! Copy these prompts one at a time into Antigravity and build! 🚀**
