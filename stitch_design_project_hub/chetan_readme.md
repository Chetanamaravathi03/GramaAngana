STANDARD OPERATING PROCEDURE (SOP)
Grama-Angana — Android App with GenAI
Complete Development Document for AI-Assisted Code Generation
DOCUMENT CONTROL
Field	Details
Document Title	Grama-Angana — Full SOP for AI Development
Version	1.0
App Name	Grama-Angana (Village Courtyard)
Platform	Android (Native — Kotlin)
Backend	Firebase Firestore + Firebase Auth + Firebase Storage
AI Integration	Google Gemini API
Architecture	MVVM (Model-View-ViewModel)
Min SDK	Android 9.0 (API 28)
Target SDK	Android 14 (API 34)
Purpose	Complete instruction set for AI code generation — hand this file directly to AI and it builds the full app
TABLE OF CONTENTS
Project Overview & Vision
User Roles & App Entry Logic
Complete Screen List with Detailed UI Prompts
Screen Navigation & Connection Map
Frontend Architecture
Backend Architecture & Database Schema
Firebase Security Rules
GenAI Integration Points & Prompts
Offline Mode Logic
Multilingual Support
Tech Stack
Full Project Folder Structure
Business Logic & Rules
Build Order for AI
Complete Feature Checklist
Success Criteria
SECTION 1 — PROJECT OVERVIEW & VISION
1.1 App Name
Grama-Angana
(Meaning: Village Courtyard in Kannada)

1.2 Tagline
"Building Smarter, Transparent & Inclusive Villages with GenAI"

1.3 What This App Does
Grama-Angana is a GenAI-powered Android application that modernizes infrastructure management at the Gram Panchayat level in India. It connects three types of users:

Citizens / Villagers — Report infrastructure problems (potholes, broken pipes, damaged streetlights) with photo and GPS evidence
Panchayat Officials — Manage, assign and resolve complaints; publish government project updates
Block/State Administrators — Oversee multiple Panchayats, configure policies, audit data
Google Gemini AI is embedded throughout — auto-categorizing complaints, translating regional language inputs, powering an AI chatbot (Gram-Bot), analyzing complaint photos and generating official reports.

1.4 Core Problems Solved
Problem	Solution
No centralized complaint system	Unified digital complaint platform with photo + GPS
Paper-based processes causing delays	Digital complaint lifecycle with real-time tracking
Citizens have no visibility on status	Push notifications + live status tracking
Officials cannot prioritize without data	AI auto-categorization + priority scoring
Language barriers for rural users	Voice-to-text + multilingual GenAI support
Corruption through ghost projects	Geo-tagged photo evidence mandatory
Slow grievance redressal	SLA-based escalation engine with auto-alerts
1.5 User Roles
Role	Description	Tech Level
Citizen / Villager	Files and tracks infrastructure complaints	Low
Panchayat Official	Manages and resolves complaints	Medium
Ward Member / Sachiv	Reviews complaints in their ward	Medium
Block-Level Admin	Oversees multiple Panchayats	High
State Administrator	Platform-wide management and audit	High
Field Contractor	Receives work orders, uploads completion evidence	Low-Medium
SECTION 2 — USER ROLES & APP ENTRY LOGIC
2.1 App Launch Decision Tree
text

App Opens
    │
    ▼
Check SharedPreferences for stored authToken + userRole
    │
    ├── Token valid + role = "citizen" ──► Citizen Home (SCR-004)
    ├── Token valid + role = "official" ──► Official Dashboard (SCR-012)
    ├── Token valid + role = "admin" ──► Admin Panel (SCR-018)
    └── No token ──► Splash → Language Selection (SCR-001)
                          │
                          └── Phone Number Entry (SCR-002)
                                    │
                                    └── OTP Verification (SCR-003)
                                              │
                                              ├── New user → Role Selection → Profile Setup
                                              └── Existing user → Auto-route to dashboard
2.2 Authentication Method
Firebase Phone Authentication (OTP)
Phone number is primary identifier — no passwords
Role is stored in Firestore /users/{uid}/role
On re-login with same number → auto-detect role → go to correct dashboard
2.3 Role-Based Access Control (RBAC)
Feature	Citizen	Official	Block Admin	State Admin
Submit Complaint	✅	❌	❌	❌
View Own Complaints	✅	✅	✅	✅
Resolve Complaints	❌	✅	✅	✅
Publish Projects	❌	✅	✅	✅
View All Complaints	❌	✅ (own ward)	✅ (multi-village)	✅ (all)
Generate AI Reports	❌	✅	✅	✅
Configure SLA	❌	❌	✅	✅
Export Audit Data	❌	❌	❌	✅
SECTION 3 — COMPLETE SCREEN LIST WITH DETAILED UI PROMPTS
SCREEN 1 — SPLASH SCREEN
Screen ID: SCR-000
Screen Name: Splash Screen
Access: All users

UI & Behavior Prompt for AI:
text

Create a Splash Screen Activity for Grama-Angana Android app.

UI:
- Full screen dark green background (#1B5E20)
- Centered: Village courtyard illustration icon (simple line art —
  a panchayat building with trees on sides) in golden yellow #FFC107
- App name "Grama-Angana" in bold white text, 30sp, centered
- Kannada text below: "ಗ್ರಾಮ ಅಂಗಣ" in white 18sp
- Tagline: "Building Smarter, Transparent Villages" in golden yellow
  italic 13sp
- Government of Karnataka logo placeholder at bottom left
- "Powered by Google Gemini AI" badge at bottom right, small white text

Behavior:
- Display for 2.5 seconds using Handler postDelayed
- During display: check SharedPreferences for authToken
  - Valid token found → read stored userRole
    - role="citizen" → navigate to SCR-004 (Citizen Home)
    - role="official" → navigate to SCR-012 (Official Dashboard)
    - role="admin" → navigate to SCR-018 (Admin Panel)
  - No token → navigate to SCR-001 (Language Selection)
- No back button, FLAG_KEEP_SCREEN_ON not needed here
SCREEN 2 — LANGUAGE SELECTION SCREEN
Screen ID: SCR-001
Screen Name: Language Selection
Access: New users / first launch

UI & Behavior Prompt for AI:
text

Create a Language Selection Screen for Grama-Angana.

UI:
- White background
- App logo + name at top center
- Heading: "Select Your Language" in bold dark green 22sp
- Sub-heading: "ನಿಮ್ಮ ಭಾಷೆಯನ್ನು ಆಯ್ಕೆ ಮಾಡಿ" in grey 14sp
- Grid of language option cards (2 columns, 3 rows):

  Each language card:
  - 160x80dp card, rounded 12dp, border green
  - Language name in that language (large bold 18sp)
  - Language name in English below (small grey 13sp)

  CARD 1: "ಕನ್ನಡ" (Kannada)
  CARD 2: "हिंदी" (Hindi)
  CARD 3: "தமிழ்" (Tamil)
  CARD 4: "తెలుగు" (Telugu)
  CARD 5: "मराठी" (Marathi)
  CARD 6: "English" (English)

- Selected card: golden yellow fill, white text, no border
- "Continue" green full-width button at bottom
- Disabled until a language is selected

Behavior:
- Store selected language code to SharedPreferences
  ("kn" for Kannada, "hi" for Hindi, etc.)
- Set app locale using AppCompatDelegate.setApplicationLocales()
- On "Continue": navigate to SCR-002 (Phone Entry)
- This screen only appears on first launch
- After language selection, all subsequent screens use selected language
SCREEN 3 — PHONE NUMBER ENTRY SCREEN
Screen ID: SCR-002
Screen Name: Phone Number Entry
Access: All users during first login

UI & Behavior Prompt for AI:
text

Create Phone Number Entry Screen for Grama-Angana.

UI:
- White background
- Back arrow top left
- App logo (small, 50dp) centered top
- Heading: "Enter Mobile Number" bold dark green 22sp
  (show in selected language)
- Subtext: "We will send you a verification code" grey 14sp
- Country code row: "+91" flag selector (India default) + phone input
- Phone input: numeric keyboard, 10 digits max, rounded card style
- Large "Send OTP" green button, full width, rounded
  - Disabled when < 10 digits entered
  - Shows CircularProgressIndicator inside when sending
- "By continuing, you agree to our Terms & Privacy Policy"
  text at bottom, small grey with clickable links

Behavior:
- Validate: exactly 10 digits, starts with 6/7/8/9
- On Send OTP tap:
  - Call Firebase signInWithPhoneNumber()
  - Show loading state
  - On success → navigate to SCR-003 (OTP Verify) passing phone + verificationId
  - On failure → Snackbar: "Could not send OTP. Check number and try again."
- Check Firestore /users/ for existing phone number:
  - If found → set existingUser = true (used for routing after OTP verify)
SCREEN 4 — OTP VERIFICATION SCREEN
Screen ID: SCR-003
Screen Name: OTP Verification
Access: All users during login

UI & Behavior Prompt for AI:
text

Create OTP Verification Screen for Grama-Angana.

UI:
- White background
- Back arrow top left
- Heading: "Verify OTP" bold dark green 22sp
- Subtext: "Enter the 6-digit code sent to +91-XXXXXXXXXX" grey 14sp
  (show actual phone number)
- 6 individual OTP input boxes in a row:
  - Each: 48x56dp, white background, green bottom border (inactive)
  - Green filled border (active/focused)
  - Numeric keyboard, auto-advance to next box
  - Auto-submit when 6th digit entered
- "Verify" green full-width button (auto-triggered on 6th digit)
- Resend OTP: greyed text with 30-second countdown
  "Resend OTP in 0:XX"
  After countdown: "Resend OTP" becomes tappable green text

Behavior:
- Auto-verify on 6th digit entry
- On correct OTP:
  - Firebase returns UserCredential with uid
  - IF existingUser == true:
    - Fetch /users/{uid} from Firestore
    - Read role field
    - Navigate based on role:
      - citizen → SCR-004
      - official → SCR-012
      - block_admin OR state_admin → SCR-018
  - IF new user:
    - Navigate to SCR-Role-Selection (choose citizen or official)
    - Then profile setup
- On wrong OTP → shake animation + error: "Invalid OTP. Please try again."
- On expiry → show resend button, error: "OTP expired. Please resend."
SCREEN 5 — ROLE SELECTION SCREEN (NEW USERS)
Screen ID: SCR-003B
Screen Name: Role Selection (New User Only)
Access: New users after OTP verification

UI & Behavior Prompt for AI:
text

Create Role Selection Screen for new Grama-Angana users.

UI:
- White background
- Heading: "How will you use Grama-Angana?" bold dark green 22sp
- Two large role cards, stacked vertically, 16dp gap:

  CARD 1 — Citizen:
  - Green gradient background
  - Icon: person with house (community icon, 50dp, white)
  - Title: "I am a Citizen" white bold 20sp
  - Subtitle: "Report infrastructure issues in my village" white 13sp
  - On tap: set role="citizen", navigate to Citizen Profile Setup

  CARD 2 — Panchayat Official:
  - Golden yellow background
  - Icon: government building icon (50dp, dark green)
  - Title: "I am a Panchayat Official" dark green bold 20sp
  - Subtitle: "Manage complaints and village projects" dark 13sp
  - On tap: set role="official", navigate to Official Profile Setup
    (Officials require additional verification - show info dialog first)

- Small text at bottom: "Role cannot be changed later. Choose carefully."
- Note: Block/State Admin accounts are created by State Administrator only
  — no self-registration for admin roles

Behavior:
- Store selected role temporarily
- Citizen → go to citizen profile form
- Official → show dialog: "Official accounts require Panchayat ID verification.
  An admin will approve your account within 24 hours."
  → Navigate to official profile setup with "Pending Approval" status
SCREEN 6 — CITIZEN HOME SCREEN
Screen ID: SCR-004
Screen Name: Citizen Home / Dashboard
Access: Citizens only

UI & Behavior Prompt for AI:
text

Create the Citizen Home Screen for Grama-Angana.

UI:
- White background
- Top AppBar (dark green):
  - Left: Hamburger menu (opens navigation drawer)
  - Center: "Grama-Angana" white bold
  - Right: Notification bell icon (with red badge count)
         + Language toggle icon
- Greeting card (green gradient, rounded 16dp):
  - "Namaskara, [Citizen Name]! 🙏" white bold 20sp
  - Village name + Panchayat name in white 13sp
  - Weather-like: "Your village has X open complaints" in white

- AI Crop Season / Civic Alert card (golden yellow):
  - Gemini AI icon (sparkle ✨)
  - Header: "Gram-Bot Alert" bold
  - Short AI-generated civic tip or infrastructure alert for their village
  - "Ask Gram-Bot" button → SCR-008 (AI Chatbot)

- Quick Actions row (horizontal, 4 icons):
  [📷 Report Issue] [📋 My Complaints] [📢 Projects] [💬 Gram-Bot]
  Each: circular icon button with label below, 72dp size

- "Nearby Complaints" section heading with "View All" link:
  - Horizontal scrollable cards showing recent complaints in their ward
  Each mini card:
  - Category icon + category name
  - Short complaint title
  - Status badge (Pending/In Progress/Resolved)
  - Distance from citizen's location
  - On tap: SCR-007 (Complaint Detail — read only)

- "Government Projects" section:
  - 2 most recent project announcement cards
  - "View All →" link → SCR-010 (Projects Feed)

- Bottom Navigation Bar:
  [🏠 Home] [📝 Report] [📋 My Complaints] [📢 Projects] [💬 Chat]

Behavior:
- On load: fetch citizen's village complaints from Firestore
- Real-time listener: notification badge updates when new response arrives
- AI alert card: fetch Gemini-generated civic tip on screen load
  (cache for 24 hours per village — don't call API on every open)
- Location permission requested on first home screen load
SCREEN 7 — SUBMIT COMPLAINT SCREEN
Screen ID: SCR-005
Screen Name: Submit Infrastructure Complaint
Access: Citizens only

UI & Behavior Prompt for AI:
text

Create the Submit Complaint Screen for Grama-Angana citizens.

UI:
- White background
- Top AppBar: Back arrow, title "Report an Issue"
- Scrollable form:

  1. PHOTO SECTION (most prominent — at top):
     - Large dashed rectangle (full width, 200dp height)
     - Camera icon centered + "Tap to add photo (required)" text
     - On tap: show bottom sheet with choices:
       "📷 Take Photo" | "🖼️ Choose from Gallery"
     - After photo selected: show preview in rectangle
     - Photo is MANDATORY before submission
     - Up to 3 photos allowed (show 3 slots)

  2. VOICE INPUT BUTTON:
     - Large microphone button (green, 64dp)
     - Label: "🎤 Speak your complaint"
     - On press: start speech recognition in selected language
     - On release: transcribe speech → auto-fill description field below
     - Show waveform animation while recording

  3. COMPLAINT CATEGORY:
     - Label: "Category *"
     - Grid of category chips (2 columns):
       🛣️ Road/Pothole | 💧 Water Supply
       💡 Streetlight | 🚰 Drainage/Sewage
       🏫 Public Building | 🌳 Park/Public Space
       🗑️ Waste/Sanitation | 📶 Other
     - Single selection, selected chip: green fill

  4. SEVERITY:
     - Label: "How urgent is this? *"
     - 3 horizontal button group:
       [🟡 Low] [🟠 Medium] [🔴 High Emergency]
     - High Emergency changes color to red and shows warning:
       "This will be escalated immediately to officials"

  5. COMPLAINT TITLE:
     - Label: "Brief Title *"
     - Single line text, max 100 chars
     - Placeholder: "e.g., Large pothole on main road"

  6. DESCRIPTION:
     - Label: "Describe the problem"
     - Multi-line, 5 lines visible, max 500 chars
     - Pre-filled from voice input (if used)
     - Character counter shown

  7. LOCATION SECTION:
     - Label: "📍 Location"
     - Auto-detected GPS location shown as:
       "Village Name, Ward No., Latitude, Longitude"
     - Green checkmark if GPS detected
     - "Detecting location..." with spinner while detecting
     - "Retry Location" button if GPS fails
     - Small map preview (non-interactive) showing pinpoint location

  8. AI CATEGORIZATION PREVIEW:
     - Card with sparkle icon: "🤖 AI Analysis"
     - "Tap to get AI category suggestion" button
     - After tapping: shows spinner → shows Gemini's suggested category
       and priority level with explanation
     - Citizen can accept or override AI suggestion

- Full-width "Submit Complaint" green button at bottom
  (disabled until photo + category + title + location all filled)

Behavior:
- GPS requested on screen open using FusedLocationProviderClient
- Photo compressed to max 800px, 80% quality before upload
- On Submit:
  - Upload photos to Firebase Storage: /complaints/{complaintId}/photos/
  - Create complaint document in Firestore /complaints/{complaintId}:
    Fields: complaintId, citizenId, citizenName, villageId, panchayatId,
    wardId, category, aiCategory, severity, title, description,
    photoUrls[], gpsLat, gpsLng, gpsAddress, status="pending",
    createdAt, updatedAt, aiPriorityScore
  - Trigger FCM notification to relevant Panchayat Officials
  - Navigate to SCR-006 (Complaint Submitted Success Screen)
- Show upload ProgressDialog with percentage
- AI categorization: call Gemini API with complaint title + description
  (See Section 8 for exact prompt)
SCREEN 8 — COMPLAINT SUBMITTED SUCCESS SCREEN
Screen ID: SCR-006
Screen Name: Complaint Submitted Successfully
Access: Citizens only

UI & Behavior Prompt for AI:
text

Create a Complaint Submission Success Screen for Grama-Angana.

UI:
- White background, no AppBar (full screen celebration)
- Center of screen:
  - Animated green checkmark (Lottie animation — checkmark drawing in)
  - "Complaint Submitted!" bold dark green 24sp
  - "Your complaint ID: GA-2025-XXXXX" in green, bold, copyable
  - Subtext: "Panchayat officials have been notified.
    You will receive updates via push notification." grey 14sp

- Complaint Summary card:
  - Category icon + name
  - Title of complaint
  - Severity badge
  - Submitted time

- "What happens next?" section:
  - Timeline showing:
    Step 1 (active): Submitted ✅
    Step 2 (inactive): Official Reviews 🕐
    Step 3 (inactive): Work Assigned 🔧
    Step 4 (inactive): Issue Resolved ✅

- Buttons at bottom:
  [Track Complaint] → SCR-007 (Complaint Detail)
  [Submit Another] → SCR-005 (Submit Complaint)
  [Go to Home] → SCR-004 (Citizen Home)

Behavior:
- Lottie animation plays automatically on screen open
- Complaint ID is tappable — copies to clipboard with toast "Copied!"
- Back button disabled — use provided navigation buttons
SCREEN 9 — MY COMPLAINTS LIST SCREEN
Screen ID: SCR-006B
Screen Name: My Complaints (Citizen)
Access: Citizens only

UI & Behavior Prompt for AI:
text

Create the My Complaints List Screen for Grama-Angana citizens.

UI:
- White background
- Top AppBar: Back arrow, title "My Complaints"
- Filter tabs (horizontal scroll):
  "All" | "Pending 🟡" | "In Progress 🔵" | "Resolved ✅" | "Closed ⚫"
- Summary stats row (3 mini cards):
  Total | Active | Resolved
- RecyclerView complaint cards:
  Each card:
  - Category icon (left, colored circle, 48dp)
  - Complaint title (bold 16sp)
  - Complaint ID (grey 12sp)
  - Status badge (pill: yellow/blue/green/grey based on status)
  - Submitted date (grey small)
  - "X days ago" relative time
  - If resolved: show "⭐ Rate this resolution" golden button
  - Arrow icon → tap opens SCR-007 (Complaint Detail)
- Pull-to-refresh
- Empty state: "No complaints yet. Report an issue to get started!"
  with "Report Issue" button

Behavior:
- Fetch from Firestore /complaints/ where citizenId == current uid
- Real-time listener for status updates
- Filter tabs filter locally
- Sort by createdAt descending (newest first)
SCREEN 10 — COMPLAINT DETAIL SCREEN
Screen ID: SCR-007
Screen Name: Complaint Detail View
Access: Citizens (own complaints) + Officials (all complaints)

UI & Behavior Prompt for AI:
text

Create the Complaint Detail Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "Complaint Details"
  For officials: right side has "Update Status" button
- Image carousel (swipeable, full width, 220dp height):
  - Shows all submitted complaint photos
  - Dot indicators at bottom
- Status progress bar:
  [Submitted] ──► [Under Review] ──► [Work Assigned] ──► [Resolved]
  Active step highlighted in green, completed steps filled
- Complaint info cards:

  CARD 1 — Basic Info:
  - Complaint ID (copyable)
  - Category: icon + name
  - Severity badge (colored)
  - Submitted: date and time

  CARD 2 — Description:
  - Full complaint title (bold)
  - Full description text

  CARD 3 — Location:
  - Address text
  - Small interactive Google Maps view (300dp height)
    with pin at complaint GPS coordinates

  CARD 4 — AI Analysis (green card with sparkle icon):
  - AI-assigned category
  - AI priority score (1-10)
  - AI severity assessment
  - Short AI explanation

  CARD 5 — Timeline (Activity Log):
  - Chronological list of all status updates
  - Each entry: timestamp + actor + action + remarks
  - Icons: 📤 Submitted | 👁️ Reviewed | 🔧 Assigned | ✅ Resolved

  CARD 6 — Resolution (only visible if status=resolved):
  - Resolution remarks from official
  - Resolution photos (carousel)
  - Resolved by: [Official Name]
  - Resolved at: [timestamp]

- If citizen viewing own resolved complaint:
  - "Rate this Resolution" section at bottom:
    5-star rating + text feedback → submits to Firestore

Behavior:
- Fetch complete complaint document from Firestore
- Real-time listener so status updates appear instantly
- Map shows pin at gpsLat, gpsLng using Google Maps SDK
- Officials see "Update Status" button → opens bottom sheet:
  Status options + Remarks input + Photo upload for resolution
SCREEN 11 — AI CHATBOT SCREEN (GRAM-BOT)
Screen ID: SCR-008
Screen Name: Gram-Bot — AI Citizen Assistant
Access: All users (Citizens primarily)

UI & Behavior Prompt for AI:
text

Create the Gram-Bot AI Chatbot Screen for Grama-Angana.

UI:
- White background
- Top AppBar:
  - Back arrow
  - Bot avatar (green circle with sparkle ✨ icon, 40dp)
  - Title: "Gram-Bot" bold
  - Subtitle: "AI Assistant for Village Services" small grey
  - Language selector icon (top right)
- Chat messages area (RecyclerView, scrollable):
  Message bubbles:
  - Bot messages: LEFT aligned, green-tinted background (#E8F5E9),
    bot avatar on left, dark text, rounded 12dp (top-left corner sharp)
  - User messages: RIGHT aligned, dark green background,
    white text, rounded 12dp (top-right corner sharp)
  - Timestamps below each message in small grey

- Bot welcome message (auto-shown on open):
  "Namaskara! 🙏 I am Gram-Bot, your village service assistant.
  I can help you:
  • File a complaint
  • Check complaint status
  • Find government schemes
  • Answer questions about Panchayat services
  How can I help you today?"

- Quick reply suggestion chips below welcome message:
  [📋 Check my complaint status]
  [📷 How to file a complaint?]
  [🏛️ Government schemes]
  [📞 Panchayat contact info]

- Input row at bottom (always visible):
  - 🎤 Microphone button (voice input in selected language)
  - Text input field: "Type your message..." rounded card
  - Send button (green, arrow icon)

Behavior:
- On message send:
  - Add user message to chat list immediately
  - Show typing indicator (three bouncing dots) for bot
  - Call Gemini API with conversation history + system prompt
    (See Section 8 for Gram-Bot system prompt)
  - Display bot response when received
  - Response within 3 seconds target
- Voice input:
  - On mic press: start speech recognition (selected language)
  - Transcribed text → fill input field
  - User reviews and sends
- If user asks about their complaint status:
  - Bot queries Firestore for their complaints
  - Returns actual live status in response
- Conversation history maintained for session (clear on exit)
- Error handling: "I'm having trouble connecting. Please try again."
SCREEN 12 — GOVERNMENT PROJECTS FEED
Screen ID: SCR-010
Screen Name: Government Projects & Announcements
Access: All users (read-only for citizens)

UI & Behavior Prompt for AI:
text

Create the Government Projects Feed Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "Village Projects"
  For officials: right side "+" button to add project → SCR-011
- Filter tabs: "All" | "Ongoing 🔵" | "Completed ✅" | "Upcoming 🟡"
- RecyclerView project cards:
  Each card:
  - Project header image (if available, 160dp height)
  - Project name (bold 18sp)
  - Project type badge (Road / Water / Sanitation / Building etc.)
  - Status badge + colored indicator
  - Progress bar (0-100%) for ongoing projects
  - Budget: "Allocated: ₹X Lakh | Spent: ₹Y Lakh" in grey small
  - Start date - Expected end date
  - "View Details →" button
  - On tap: opens project detail bottom sheet or full screen

- Project detail view shows:
  - All milestone photos (scrollable)
  - Timeline of milestones with dates
  - Budget breakdown
  - Contractor name (if applicable)
  - Geo-tagged location on map

Behavior:
- Fetch from Firestore /projects/ where villageId == citizen's village
- Filter by panchayatId for relevant projects
- Real-time listener for project status updates
- Citizens can tap "I support this project" (upvote) button
SCREEN 13 — COMPLAINT MAP VIEW
Screen ID: SCR-009
Screen Name: Geo-Map Complaint View
Access: Citizens (view nearby) + Officials (heatmap view)

UI & Behavior Prompt for AI:
text

Create the Geo-Map Complaint View Screen for Grama-Angana.

UI:
- Full screen Google Maps view (no AppBar — floating elements)
- Floating back button (top left, white card, rounded)
- Floating title card (top center): "Complaint Map" white card
- Map settings:
  - Default zoom: village level (zoom 14-15)
  - Center: user's current GPS location
  - Map type: Normal (street map)

- Complaint markers on map:
  - Color-coded by category:
    🔴 Road/Pothole
    🔵 Water Supply
    🟡 Streetlight
    🟢 Drainage
    🟣 Public Building
    ⚫ Other
  - Color-coded by status (border):
    Solid = Pending
    Half-filled = In Progress
    Checkmark = Resolved

- For Officials only: HEATMAP MODE toggle button:
  - Switches from individual markers to heat intensity map
  - Shows density of complaints per ward/zone

- Complaint info card (shows when marker tapped):
  - Slides up from bottom (like Google Maps place card)
  - Category icon + title
  - Status badge
  - Date submitted
  - "View Details" button → SCR-007

- Filter FAB (bottom right, green):
  - Filter by: Category / Status / Date Range
  - Apply filter → refresh markers on map

- Floating "My Location" button (bottom right, above FAB)

Behavior:
- Load complaints from Firestore /complaints/ for the village
- Place markers at gpsLat, gpsLng coordinates
- Cluster markers when zoomed out (use Google Maps clustering)
- For officials: load ALL complaints for their Panchayat
- Citizens: load complaints in 5km radius
- Real-time listener: new complaints add markers without reload
SCREEN 14 — NOTIFICATION CENTER
Screen ID: SCR-011
Screen Name: Notifications
Access: All users

UI & Behavior Prompt for AI:
text

Create the Notification Center Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "Notifications"
  Right: "Mark all read" text button
- Filter chips: "All" | "Complaints" | "Projects" | "Alerts"
- RecyclerView notification cards:
  Each notification:
  - Icon (category-specific: 📋 complaint / 📢 project / ⚠️ alert)
  - Title (bold if unread, normal if read)
  - Message preview (2 lines)
  - Relative time ("2 hours ago", "Yesterday")
  - Green left border if unread
  - Swipe to dismiss (delete notification)
  - On tap: navigate to relevant screen (complaint detail or project)
- Empty state: "No notifications yet"

Behavior:
- Fetch from Firestore /notifications/{uid}/ ordered by createdAt desc
- Real-time listener for instant notification appearance
- Mark as read on tap (update Firestore)
- FCM handles push delivery when app is background/killed
SCREEN 15 — OFFICIAL DASHBOARD
Screen ID: SCR-012
Screen Name: Panchayat Official Dashboard
Access: Officials only

UI & Behavior Prompt for AI:
text

Create the Panchayat Official Dashboard Screen for Grama-Angana.

UI:
- White background
- Top AppBar (dark green):
  - Left: Hamburger menu
  - Center: "[Panchayat Name] Dashboard" white bold
  - Right: Notification bell + Profile icon
- Summary stats cards (horizontal scrollable row):
  CARD 1: Total Complaints (number, bold 28sp)
  CARD 2: Pending (red number)
  CARD 3: In Progress (blue number)
  CARD 4: Resolved Today (green number)
  CARD 5: Avg Resolution Time (hours, grey)

- SLA Alert banner (red, if any complaints exceed SLA):
  "⚠️ X complaints have exceeded SLA deadline"
  "View Now →" button

- Tabs layout (3 tabs):

  TAB 1 — "PENDING":
  - List of all pending complaints sorted by AI priority score
  - Each card:
    - Priority badge (P1/P2/P3 from AI)
    - Category icon + complaint title
    - Village/Ward name
    - Submitted time + SLA deadline countdown
    - "Assign →" green button
    - On tap: SCR-014 (Official Complaint Detail)

  TAB 2 — "IN PROGRESS":
  - List of complaints being worked on
  - Each card shows assigned department + progress

  TAB 3 — "RESOLVED":
  - Recently resolved complaints
  - Shows citizen rating received (if any)

- Bottom Navigation:
  [🏠 Dashboard] [📋 Complaints] [🗺️ Map View] [📢 Projects] [📊 Reports]

Behavior:
- Fetch all complaints for this official's panchayatId from Firestore
- Sort Pending tab by AI priority score (descending) — highest priority first
- Real-time listener — new complaints appear instantly with push alert
- SLA check: calculate time since createdAt vs SLA hours configured
  Show red badge if exceeded
SCREEN 16 — OFFICIAL COMPLAINT MANAGEMENT SCREEN
Screen ID: SCR-013
Screen Name: Official — Complaint Management
Access: Officials / Ward Members only

UI & Behavior Prompt for AI:
text

Create the Official Complaint Management Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "Manage Complaint"
- Same complaint detail layout as SCR-007 (Complaint Detail)
  PLUS official-only action sections at bottom:

  SECTION — "AI Assessment" (green card):
  - AI category + confidence score
  - AI suggested department to assign
  - AI priority score (1-10 with explanation)
  - "Accept AI Suggestion" button or "Override" option

  SECTION — "Assign to Department":
  - Spinner: Select Department
    (Roads / Water / Electricity / Sanitation / Public Works / Other)
  - Spinner: Assign to Field Officer (list of officers in that dept)
  - Expected Resolution Date: DatePicker
  - Remarks for assignee: text input

  SECTION — "Update Status":
  - Current status shown (badge)
  - "Update Status" button → opens bottom sheet:
    Status options: [Under Review] [Work Assigned] [In Progress]
                    [Work Completed — Pending Verification] [Resolved] [Rejected]
  - Remarks field (required for Resolved/Rejected)
  - Photo upload (required for Resolved — proof of resolution)

  SECTION — "Escalate":
  - "Escalate to Block Admin" red outlined button
  - Escalation reason text input

- All action buttons: full width, 56dp height minimum

Behavior:
- On "Assign Department":
  - Update Firestore: /complaints/{id}/assignedDept, /assignedOfficerId
  - Update status to "in_progress"
  - Send FCM to assigned field officer
  - Send FCM to citizen: "Your complaint has been assigned to [Dept]"

- On "Update Status to Resolved":
  - Validate: resolution photo uploaded + remarks not empty
  - Update Firestore: status="resolved", resolvedAt, resolvedBy, resolutionRemarks, resolutionPhotoUrls
  - Update complaint entry in Firestore
  - Send FCM to citizen: "Your complaint has been resolved! Please rate the service."

- On "Escalate":
  - Create escalation document in Firestore /escalations/
  - Notify Block Admin via FCM
  - Update complaint with escalationStatus=true
SCREEN 17 — COMPLAINTS LIST (OFFICIAL)
Screen ID: SCR-014
Screen Name: All Complaints List (Official View)
Access: Officials only

UI & Behavior Prompt for AI:
text

Create the Official Complaints List Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "All Complaints"
  Right: Search icon + Filter icon
- Search bar (expandable from search icon):
  - Search by complaint ID, title, citizen name
- Advanced filter bottom sheet (on Filter icon):
  - Status: multi-select checkboxes
  - Category: multi-select chips
  - Priority: All / P1 / P2 / P3
  - Date range: start date + end date pickers
  - Ward: dropdown
  - "Apply Filter" + "Reset" buttons

- Sort options: "Newest" | "Highest Priority" | "SLA Deadline" | "Oldest"
- Complaint cards (same as official dashboard tab cards)
  with full information and action button

- FAB: "📊 Generate AI Report" → calls Gemini to generate report

Behavior:
- Paginated list (20 per page, infinite scroll)
- All filters applied client-side from Firestore query results
- Export option in overflow menu: "Export as CSV" / "Export as PDF"
SCREEN 18 — PUBLISH PROJECT SCREEN
Screen ID: SCR-015
Screen Name: Publish / Edit Government Project
Access: Officials only

UI & Behavior Prompt for AI:
text

Create the Publish Project Screen for Grama-Angana officials.

UI:
- White background
- Top AppBar: Back arrow, title "New Project" or "Edit Project"
  Right: "Publish" text button
- Scrollable form:

  1. Project Photos (up to 5):
     - Horizontal row of 5 upload slots
     - First slot mandatory, rest optional
     - Dashed border with + icon

  2. Project Name: text input, 150 chars max

  3. Project Type: Spinner (Road / Water Supply / Drainage /
     Public Building / Street Lighting / Park / Other)

  4. Status: Spinner (Upcoming / Ongoing / Completed)

  5. Budget Allocated (₹): numeric input with ₹ prefix

  6. Budget Spent So Far (₹): numeric input

  7. Start Date: DatePicker

  8. Expected Completion Date: DatePicker

  9. Project Location: GPS auto-detect + address text

  10. Project Description: multi-line, 1000 chars max

  11. Milestones section:
      - Add milestone button
      - Each milestone: Title + Date + Status + Photo upload
      - Reorderable list

  12. Contractor Name (optional): text input

  13. Government Scheme (if applicable): text input

- "Publish to Gram Sabha" green full-width button at bottom

Behavior:
- Images uploaded to Firebase Storage: /projects/{projectId}/photos/
- Create project document in Firestore /projects/{projectId}
- On publish: FCM notification to all citizens in the village:
  "New project announced: [Project Name] in your Panchayat"
- Citizens can see this on their home screen projects section
SCREEN 19 — AI REPORTS SCREEN (OFFICIAL)
Screen ID: SCR-016
Screen Name: AI-Generated Infrastructure Reports
Access: Officials and Admins

UI & Behavior Prompt for AI:
text

Create the AI Reports Screen for Grama-Angana officials.

UI:
- White background
- Top AppBar: Back arrow, title "AI Infrastructure Reports"
  Right: Share icon (share report as PDF)
- Report type selector (tabs or chips):
  "Weekly Summary" | "Monthly Report" | "Category Analysis" | "Budget Report"

- Date range selector:
  - Two date pickers (From / To)
  - Quick presets: "This Week" | "This Month" | "Last 3 Months"

- "Generate AI Report" green full-width button

- Report display card (shown after generation):
  - "Generated by Google Gemini AI" badge with timestamp
  - Report title (bold 20sp)
  - Formatted report content:
    - Executive Summary (bold heading + paragraph)
    - Key Statistics (mini cards: total complaints, resolved %, avg time)
    - Category Breakdown (simple bar chart view)
    - Top Issues this period (numbered list)
    - AI Recommendations section (bulleted, golden background)
    - Trend Analysis ("Compared to last period...")
  - "Share Report" button → share as text/PDF
  - "Save Report" button → save to Firestore /reports/

- Loading state: skeleton loader while Gemini generates

Behavior:
- On "Generate AI Report":
  - Fetch complaint data from Firestore for selected date range
  - Compile statistics (totals, averages, category counts)
  - Call Gemini API with statistics + prompt (See Section 8)
  - Display formatted report
  - Show loading skeleton (max 5 seconds)
- Share: use Android share intent with report text
- Saved reports listed below the generator
SCREEN 20 — ADMIN PANEL SCREEN
Screen ID: SCR-018
Screen Name: Block/State Admin Panel
Access: Block Admin and State Admin only

UI & Behavior Prompt for AI:
text

Create the Admin Panel Screen for Grama-Angana administrators.

UI:
- White background
- Top AppBar: "Admin Panel — [Admin Name]" + Logout icon
- Admin level badge: "Block Admin" or "State Admin" (colored pill)
- Summary dashboard (grid of 4 large stat cards):
  - Total Panchayats Managed
  - Total Complaints (all Panchayats)
  - Avg Resolution Time (across all)
  - Pending Escalations

- Sections list (cards with arrow, navigate to sub-screens):
  SECTION 1: Panchayat Management
  - View all Panchayats under jurisdiction
  - Add new Panchayat
  - Configure ward boundaries
  - Approve new official accounts

  SECTION 2: Cross-Panchayat Analytics
  - Comparative stats across villages
  - Performance ranking of Panchayats
  - Complaint trend charts

  SECTION 3: SLA Policy Configuration
  - Set SLA hours per complaint category
  - Set escalation triggers
  - Configure escalation chain

  SECTION 4: Escalated Complaints
  - List of all escalated complaints
  - Take action or reassign

  SECTION 5: Data Export
  - Export all data as CSV or PDF
  - Date range selection
  - "Download" button

  SECTION 6: User Management
  - View all registered users
  - Approve/reject official accounts
  - Suspend accounts

Behavior:
- State Admin sees ALL panchayats
- Block Admin sees only their block's panchayats
- SLA configuration saved to Firestore /config/sla/{region}
- Official account approval: update user document status="approved"
  + send FCM to official: "Your account has been approved"
SCREEN 21 — SETTINGS & PROFILE SCREEN
Screen ID: SCR-019
Screen Name: Profile & Settings
Access: All users

UI & Behavior Prompt for AI:
text

Create the Profile and Settings Screen for Grama-Angana.

UI:
- White background
- Top AppBar: Back arrow, title "Profile & Settings"
- Profile section:
  - Avatar circle (initials, green, 72dp)
  - User name (bold 20sp)
  - Role badge ("Citizen" / "Official" / "Admin")
  - Village and Panchayat name (grey 14sp)
  - Phone number (grey 14sp)
  - "Edit Profile" button

- Language section:
  - "App Language" label
  - Current language shown with flag
  - "Change Language" → opens language picker

- Settings list:
  🔔 Notifications → toggle sub-options:
     - Complaint status updates
     - New project announcements
     - Nearby infrastructure alerts
  🌙 Dark Mode → toggle switch
  📍 Location → toggle (allow/deny)
  ℹ️ About Grama-Angana → info screen
  🔒 Privacy Policy → WebView
  📋 Terms of Service → WebView
  🚪 Logout → confirmation dialog → clear all → SCR-001

- App version at very bottom: "v1.0.0"

Behavior:
- All settings saved to SharedPreferences
- Language change: restart app with new locale
- Logout: clear Firebase auth, clear SharedPreferences, navigate to SCR-001
SECTION 4 — SCREEN NAVIGATION & CONNECTION MAP
4.1 Complete Navigation Flow
text

SCR-000 [Splash]
    │
    ├── Token valid (citizen) ─────────────────► SCR-004 [Citizen Home]
    ├── Token valid (official) ─────────────────► SCR-012 [Official Dashboard]
    ├── Token valid (admin) ───────────────────► SCR-018 [Admin Panel]
    └── No token ──────────────────────────────► SCR-001 [Language Selection]
                                                      │
                                                      ▼
                                               SCR-002 [Phone Entry]
                                                      │
                                                      ▼
                                               SCR-003 [OTP Verify]
                                                      │
                                    ┌─────────────────┼──────────────────┐
                                    ▼                 ▼                  ▼
                             Existing           Existing            New User
                             Citizen            Official           SCR-003B
                                │                  │              [Role Select]
                                ▼                  ▼
                          SCR-004             SCR-012

━━━━━━━━━━━━━ CITIZEN FLOW ━━━━━━━━━━━━━

SCR-004 [Citizen Home]
    │
    ├── Report Issue ──────────────────► SCR-005 [Submit Complaint]
    │                                        │
    │                                        └──► SCR-006 [Success Screen]
    │                                                  │
    │                                                  └──► SCR-007 [Complaint Detail]
    │
    ├── My Complaints ─────────────────► SCR-006B [My Complaints List]
    │                                        │
    │                                        └──► SCR-007 [Complaint Detail]
    │
    ├── Projects ──────────────────────► SCR-010 [Projects Feed]
    │
    ├── Gram-Bot ──────────────────────► SCR-008 [AI Chatbot]
    │
    ├── Map View ───────────────────────► SCR-009 [Geo-Map View]
    │                                        │
    │                                        └──► SCR-007 [Complaint Detail]
    │
    └── Notifications ─────────────────► SCR-011 [Notification Center]

━━━━━━━━━━━━━ OFFICIAL FLOW ━━━━━━━━━━━━━

SCR-012 [Official Dashboard]
    │
    ├── Tap complaint card ─────────────► SCR-013 [Official Complaint Mgmt]
    │
    ├── All Complaints tab ─────────────► SCR-014 [Complaints List — Official]
    │                                        │
    │                                        └──► SCR-013 [Official Complaint Mgmt]
    │
    ├── Map View ───────────────────────► SCR-009 [Geo-Map — Heatmap mode]
    │
    ├── Projects ──────────────────────► SCR-010 [Projects Feed]
    │                                        │
    │                                        └──► SCR-015 [Publish Project]
    │
    └── AI Reports ─────────────────────► SCR-016 [AI Reports]

━━━━━━━━━━━━━ ADMIN FLOW ━━━━━━━━━━━━━

SCR-018 [Admin Panel]
    ├── Panchayat Management sub-screen
    ├── Cross-Panchayat Analytics sub-screen
    ├── SLA Configuration sub-screen
    ├── Escalated Complaints → SCR-013
    ├── Data Export sub-screen
    └── User Management sub-screen

━━━━━━━━━━━━━ SHARED ━━━━━━━━━━━━━

Any screen → Profile icon → SCR-019 [Settings]
Any screen → Notification bell → SCR-011 [Notifications]
SCR-019 → Logout → SCR-001 [Language Selection]
4.2 Screen-to-Screen Table
From Screen	Action	To Screen
SCR-000 Splash	Token valid citizen	SCR-004 Citizen Home
SCR-000 Splash	Token valid official	SCR-012 Official Dashboard
SCR-000 Splash	Token valid admin	SCR-018 Admin Panel
SCR-000 Splash	No token	SCR-001 Language Selection
SCR-001 Language	Continue	SCR-002 Phone Entry
SCR-002 Phone	OTP sent	SCR-003 OTP Verify
SCR-003 OTP	Existing citizen	SCR-004 Citizen Home
SCR-003 OTP	Existing official	SCR-012 Official Dashboard
SCR-003 OTP	New user	SCR-003B Role Selection
SCR-004 Citizen Home	Report Issue	SCR-005 Submit Complaint
SCR-004 Citizen Home	My Complaints	SCR-006B Complaints List
SCR-004 Citizen Home	Projects	SCR-010 Projects Feed
SCR-004 Citizen Home	Gram-Bot	SCR-008 AI Chatbot
SCR-004 Citizen Home	Map	SCR-009 Geo-Map
SCR-005 Submit	On success	SCR-006 Success Screen
SCR-006 Success	Track Complaint	SCR-007 Complaint Detail
SCR-006B Complaints	Tap complaint	SCR-007 Complaint Detail
SCR-009 Map	Tap marker	SCR-007 Complaint Detail
SCR-012 Official Dashboard	Tap complaint	SCR-013 Official Complaint Mgmt
SCR-012 Official Dashboard	Projects	SCR-010 Projects Feed
SCR-012 Official Dashboard	AI Reports	SCR-016 AI Reports
SCR-010 Projects	"+" (official)	SCR-015 Publish Project
Any screen	Notification bell	SCR-011 Notifications
Any screen	Profile icon	SCR-019 Settings
SCR-019 Settings	Logout	SCR-001 Language Selection
SECTION 5 — FRONTEND ARCHITECTURE
5.1 Architecture Pattern
MVVM (Model — View — ViewModel)

Single Activity with multiple Fragments
Jetpack Navigation Component with Safe Args
Repository pattern — ViewModels never access Firestore directly
Kotlin Coroutines + StateFlow for async operations
5.2 Navigation Structure
text

MainActivity (Single Activity)
├── AuthNavGraph
│   ├── SplashFragment (SCR-000)
│   ├── LanguageSelectionFragment (SCR-001)
│   ├── PhoneEntryFragment (SCR-002)
│   ├── OTPVerificationFragment (SCR-003)
│   └── RoleSelectionFragment (SCR-003B)
│
├── CitizenNavGraph (BottomNavigation)
│   ├── CitizenHomeFragment (SCR-004)
│   ├── SubmitComplaintFragment (SCR-005)
│   ├── ComplaintSuccessFragment (SCR-006)
│   ├── MyComplaintsFragment (SCR-006B)
│   ├── ComplaintDetailFragment (SCR-007)
│   ├── GramBotFragment (SCR-008)
│   ├── GeoMapFragment (SCR-009)
│   └── ProjectsFeedFragment (SCR-010)
│
├── OfficialNavGraph (BottomNavigation)
│   ├── OfficialDashboardFragment (SCR-012)
│   ├── OfficialComplaintMgmtFragment (SCR-013)
│   ├── AllComplaintsListFragment (SCR-014)
│   ├── PublishProjectFragment (SCR-015)
│   └── AIReportsFragment (SCR-016)
│
└── SharedFragments
    ├── NotificationCenterFragment (SCR-011)
    ├── AdminPanelFragment (SCR-018)
    └── SettingsFragment (SCR-019)
SECTION 6 — BACKEND ARCHITECTURE & DATABASE SCHEMA
6.1 Backend Platform
Primary Database: Firebase Firestore (NoSQL, scalable, offline-capable)
Real-Time: Firebase Realtime Database for notification counters only
Authentication: Firebase Phone Auth (OTP)
Storage: Firebase Cloud Storage (complaint photos, project photos, resolution photos)
Push Notifications: Firebase Cloud Messaging (FCM)
AI: Google Gemini API
6.2 Complete Firestore Schema
Collection: /users
JSON

{
  "uid": "string (Firebase Auth UID)",
  "phoneNumber": "string (+91XXXXXXXXXX)",
  "role": "string (citizen | official | ward_member | block_admin | state_admin | contractor)",
  "name": "string",
  "village": "string",
  "villageId": "string",
  "panchayatId": "string",
  "wardId": "string",
  "district": "string",
  "state": "string (default Karnataka)",
  "preferredLanguage": "string (kn | hi | ta | te | mr | en)",
  "fcmToken": "string",
  "profilePhotoUrl": "string",
  "accountStatus": "string (pending | approved | suspended)",
  "createdAt": "timestamp",
  "lastLoginAt": "timestamp",

  "officialDetails": {
    "designation": "string (Panchayat Development Officer, etc.)",
    "employeeId": "string",
    "departmentId": "string",
    "approvedBy": "string (admin uid)"
  }
}
Collection: /complaints
JSON

{
  "complaintId": "string (auto-generated)",
  "complaintDisplayId": "string (GA-2025-XXXXX — formatted ID)",
  "citizenId": "string (uid)",
  "citizenName": "string",
  "citizenPhone": "string (masked after acceptance)",

  "villageId": "string",
  "panchayatId": "string",
  "wardId": "string",
  "district": "string",

  "category": "string (road | water | electricity | drainage | building | park | sanitation | other)",
  "aiCategory": "string (Gemini AI suggestion)",
  "aiPriorityScore": "number (1-10)",
  "aiSeverityAssessment": "string",
  "aiExplanation": "string",

  "severity": "string (low | medium | high)",
  "title": "string",
  "description": "string",
  "originalLanguage": "string (kn | hi | etc.)",
  "translatedDescription": "string (English translation if non-English)",

  "photoUrls": ["string"],
  "gpsLat": "number",
  "gpsLng": "number",
  "gpsAddress": "string",

  "status": "string (pending | under_review | assigned | in_progress | work_completed | resolved | rejected | escalated)",

  "assignedDept": "string",
  "assignedOfficialId": "string",
  "assignedOfficialName": "string",
  "assignedAt": "timestamp",
  "expectedResolutionDate": "string",

  "slaDeadline": "timestamp",
  "slaBreached": "boolean",
  "escalated": "boolean",
  "escalatedAt": "timestamp",
  "escalatedTo": "string (block_admin uid)",
  "escalationReason": "string",

  "resolutionRemarks": "string",
  "resolutionPhotoUrls": ["string"],
  "resolvedAt": "timestamp",
  "resolvedBy": "string (official uid)",

  "citizenRating": "number (1-5)",
  "citizenFeedback": "string",
  "ratedAt": "timestamp",

  "activityLog": [
    {
      "timestamp": "timestamp",
      "actorId": "string",
      "actorName": "string",
      "actorRole": "string",
      "action": "string",
      "remarks": "string"
    }
  ],

  "upvoteCount": "number",
  "upvotedBy": ["string (citizen uids)"],

  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
Collection: /projects
JSON

{
  "projectId": "string",
  "panchayatId": "string",
  "villageId": "string",
  "publishedBy": "string (official uid)",

  "projectName": "string",
  "projectType": "string (road | water | drainage | building | lighting | park | other)",
  "description": "string",
  "status": "string (upcoming | ongoing | completed)",

  "budgetAllocated": "number",
  "budgetSpent": "number",
  "currency": "string (INR)",

  "startDate": "string",
  "expectedEndDate": "string",
  "completedDate": "string",

  "projectPhotoUrls": ["string"],
  "gpsLat": "number",
  "gpsLng": "number",
  "location": "string",

  "contractorName": "string",
  "governmentScheme": "string",

  "milestones": [
    {
      "milestoneId": "string",
      "title": "string",
      "date": "string",
      "status": "string (pending | completed)",
      "photoUrl": "string",
      "remarks": "string"
    }
  ],

  "progressPercent": "number (0-100)",
  "citizenSupportCount": "number",

  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
Collection: /notifications
JSON

{
  "notificationId": "string",
  "recipientUid": "string",
  "type": "string (complaint_update | project_announcement | escalation_alert | sla_breach)",
  "title": "string",
  "message": "string",
  "relatedId": "string (complaintId or projectId)",
  "relatedType": "string (complaint | project)",
  "isRead": "boolean",
  "createdAt": "timestamp"
}
Collection: /villages
JSON

{
  "villageId": "string",
  "villageName": "string",
  "panchayatId": "string",
  "panchayatName": "string",
  "blockId": "string",
  "district": "string",
  "state": "string",
  "wardIds": ["string"],
  "geoJsonBoundary": "string (GeoJSON polygon)"
}
Collection: /config
JSON

{
  "sla": {
    "road": "number (hours — default 72)",
    "water": "number (default 24)",
    "electricity": "number (default 12)",
    "drainage": "number (default 48)",
    "building": "number (default 168)",
    "other": "number (default 72)"
  },
  "escalation": {
    "firstEscalationAfterHours": "number (default SLA + 24)",
    "escalationChain": ["ward_member", "official", "block_admin", "state_admin"]
  }
}
SECTION 7 — FIREBASE SECURITY RULES
JavaScript

rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {

    // Helper functions
    function isAuthenticated() {
      return request.auth != null;
    }

    function getUserRole() {
      return get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role;
    }

    function isCitizen() {
      return getUserRole() == 'citizen';
    }

    function isOfficial() {
      return getUserRole() in ['official', 'ward_member'];
    }

    function isAdmin() {
      return getUserRole() in ['block_admin', 'state_admin'];
    }

    function isOfficialOrAdmin() {
      return isOfficial() || isAdmin();
    }

    // Users collection
    match /users/{uid} {
      allow read: if isAuthenticated();
      allow create: if request.auth.uid == uid;
      allow update: if request.auth.uid == uid || isAdmin();
      allow delete: if isAdmin();
    }

    // Complaints collection
    match /complaints/{complaintId} {
      // Citizens can read own complaints; officials can read all in their panchayat
      allow read: if isAuthenticated() &&
        (resource.data.citizenId == request.auth.uid || isOfficialOrAdmin());

      // Only citizens can CREATE complaints
      allow create: if isAuthenticated() && isCitizen() &&
        request.resource.data.citizenId == request.auth.uid;

      // Officials can UPDATE (status changes, assignment, resolution)
      // Citizens can update ONLY rating fields
      allow update: if isAuthenticated() && (
        isOfficialOrAdmin() ||
        (resource.data.citizenId == request.auth.uid &&
         request.resource.data.diff(resource.data).affectedKeys()
           .hasOnly(['citizenRating', 'citizenFeedback', 'ratedAt']))
      );

      // Only admins can delete
      allow delete: if isAdmin();
    }

    // Projects collection
    match /projects/{projectId} {
      allow read: if isAuthenticated();
      allow create, update: if isAuthenticated() && isOfficialOrAdmin();
      allow delete: if isAdmin();
    }

    // Notifications collection
    match /notifications/{notificationId} {
      allow read: if isAuthenticated() &&
        resource.data.recipientUid == request.auth.uid;
      allow create: if isAuthenticated() && isOfficialOrAdmin();
      allow update: if isAuthenticated() &&
        resource.data.recipientUid == request.auth.uid;
      allow delete: if isAuthenticated() &&
        resource.data.recipientUid == request.auth.uid;
    }

    // Villages collection (read-only for all)
    match /villages/{villageId} {
      allow read: if isAuthenticated();
      allow write: if isAdmin();
    }

    // Config collection (read-only for all, write only admin)
    match /config/{document} {
      allow read: if isAuthenticated();
      allow write: if isAdmin();
    }
  }
}
SECTION 8 — GENAI INTEGRATION POINTS & PROMPTS
8.1 GenAI Feature 1 — Complaint Auto-Categorization & Priority
Trigger: When citizen taps "Get AI Category Suggestion" in SCR-005, or automatically after submission

Kotlin

suspend fun categorizeComplaint(
    title: String,
    description: String,
    photoDescription: String = ""
): ComplaintAIAnalysis {

    val prompt = """
        You are an infrastructure complaint classification system for Indian village Panchayats.
        Analyze this citizen complaint and provide structured assessment.

        Complaint Title: $title
        Complaint Description: $description
        ${if (photoDescription.isNotEmpty()) "Photo Description: $photoDescription" else ""}

        Provide your response in this EXACT format:
        CATEGORY: [one of: road, water, electricity, drainage, building, park, sanitation, other]
        PRIORITY_SCORE: [number from 1-10, where 10 is most urgent]
        SEVERITY: [low, medium, or high]
        DEPARTMENT: [Roads Department / Water & Sanitation / Electricity Board / Public Works / Other]
        EXPLANATION: [one sentence explaining your assessment]
        ESTIMATED_RESOLUTION_DAYS: [number]

        Priority scoring guide:
        9-10: Immediate public safety risk (broken road causing accidents, water supply failure)
        7-8: Significant inconvenience affecting many people (major pothole, drainage overflow)
        4-6: Moderate issue (damaged streetlight, minor pipe leak)
        1-3: Minor aesthetic issue (park maintenance, broken bench)

        Respond only with the structured format above. No additional text.
    """.trimIndent()

    val response = model.generateContent(prompt)
    return parseAIResponse(response.text ?: "")
}
8.2 GenAI Feature 2 — Gram-Bot Conversational AI
System Prompt (set once per session):

Kotlin

val gramBotSystemPrompt = """
    You are Gram-Bot, an AI assistant for the Grama-Angana village infrastructure management app.
    You help citizens of Indian villages (primarily Karnataka) with:

    1. Filing infrastructure complaints (roads, water, electricity, drainage, public buildings)
    2. Checking complaint status (you have access to their complaint data)
    3. Information about government schemes (PMGSY, PMAY, Jal Jeevan Mission, etc.)
    4. Panchayat services and processes
    5. General civic information

    Guidelines:
    - Respond in the user's preferred language: ${userLanguage}
    - Use simple, clear language suitable for rural citizens
    - Be warm, respectful and encouraging (use "Namaskara" for Kannada users)
    - If asked about complaint status, I will provide you the actual data
    - Keep responses concise (under 150 words unless detailed explanation needed)
    - If you cannot help, direct them to visit the Panchayat office
    - Do not make up complaint status or government information
    - Use ₹ symbol for Indian Rupees

    User's Village: ${userVillage}
    User's Panchayat: ${userPanchayat}
    User's Name: ${userName}
""".trimIndent()
Complaint Status Query Handling:

Kotlin

// When user asks about complaint status in Gram-Bot:
// 1. Detect intent "check complaint status"
// 2. Fetch user's complaints from Firestore
// 3. Include in next Gemini prompt:

val statusContext = """
    User's Complaints:
    ${complaintsJson}

    The user is asking about their complaint status.
    Use the above data to answer accurately.
    Format complaint status in a friendly, readable way.
"""
8.3 GenAI Feature 3 — Multilingual Translation
Kotlin

suspend fun translateComplaint(
    text: String,
    fromLanguage: String,
    toLanguage: String = "English"
): String {
    val prompt = """
        Translate the following text from $fromLanguage to $toLanguage.
        This is an infrastructure complaint from a rural Indian village.
        Maintain the original meaning and urgency.
        Provide ONLY the translated text, nothing else.

        Text to translate:
        $text
    """.trimIndent()

    val response = model.generateContent(prompt)
    return response.text ?: text
}
8.4 GenAI Feature 4 — AI Infrastructure Report Generation
Kotlin

suspend fun generateInfrastructureReport(
    panchayatName: String,
    reportPeriod: String,
    totalComplaints: Int,
    resolvedComplaints: Int,
    pendingComplaints: Int,
    avgResolutionHours: Double,
    categoryBreakdown: Map<String, Int>,
    topIssues: List<String>,
    budgetUtilization: String
): String {
    val prompt = """
        Generate a professional infrastructure health report for a Gram Panchayat official.
        Write in clear, formal English suitable for government documentation.

        Panchayat: $panchayatName
        Report Period: $reportPeriod

        Statistics:
        - Total Complaints Received: $totalComplaints
        - Complaints Resolved: $resolvedComplaints
        - Complaints Pending: $pendingComplaints
        - Resolution Rate: ${(resolvedComplaints * 100 / totalComplaints)}%
        - Average Resolution Time: $avgResolutionHours hours

        Category Breakdown:
        ${categoryBreakdown.entries.joinToString("\n") { "- ${it.key}: ${it.value}" }}

        Top Issues Reported:
        ${topIssues.joinToString("\n") { "- $it" }}

        Budget: $budgetUtilization

        Generate a report with these sections:
        1. EXECUTIVE SUMMARY (2-3 sentences)
        2. KEY PERFORMANCE INDICATORS (formatted stats)
        3. INFRASTRUCTURE HEALTH ASSESSMENT (paragraph analysis)
        4. CRITICAL ISSUES REQUIRING IMMEDIATE ATTENTION (list)
        5. AI RECOMMENDATIONS (3-5 actionable bullet points)
        6. TREND ANALYSIS (compared to typical patterns)
        7. CONCLUSION

        Keep total length under 600 words. Professional, data-driven tone.
    """.trimIndent()

    val response = model.generateContent(prompt)
    return response.text ?: "Report generation failed. Please try again."
}
8.5 GenAI Feature 5 — Civic Alert for Citizen Home Screen
Kotlin

suspend fun generateCivicAlert(
    village: String,
    district: String,
    currentMonth: String,
    openComplaintCount: Int
): String {
    val prompt = """
        Generate a short, helpful civic tip or infrastructure alert for a villager
        in rural Karnataka, India.

        Village: $village, $district
        Month: $currentMonth
        Open complaints in their village: $openComplaintCount

        Generate ONE of the following (choose most relevant for current season/month):
        - Seasonal infrastructure advice (monsoon drainage, summer water conservation, etc.)
        - Reminder about Panchayat services
        - Civic awareness tip
        - Quick note about reporting infrastructure issues

        Requirements:
        - Maximum 60 words
        - Warm, encouraging tone
        - Practical and actionable
        - Can include 1-2 relevant emojis
        - Simple language for rural audience

        Provide ONLY the tip text, nothing else.
    """.trimIndent()

    val response = model.generateContent(prompt)
    return response.text ?: "Stay engaged with your village Panchayat for a better community!"
}
SECTION 9 — OFFLINE MODE LOGIC
9.1 Firebase Offline Persistence
Kotlin

// In Application class (GramaAnganaApp.kt)
val settings = firestoreSettings {
    isPersistenceEnabled = true
    cacheSizeBytes = FirebaseFirestoreSettings.CACHE_SIZE_UNLIMITED
}
FirebaseFirestore.getInstance().firestoreSettings = settings
9.2 Offline Complaint Draft Preservation
Kotlin

// Room Database entity for draft complaints
@Entity(tableName = "complaint_drafts")
data class ComplaintDraft(
    @PrimaryKey val draftId: String,
    val categoryJson: String,
    val title: String,
    val description: String,
    val severity: String,
    val localPhotoUris: String,
    val gpsLat: Double,
    val gpsLng: Double,
    val gpsAddress: String,
    val savedAt: Long,
    val submitted: Boolean = false
)
9.3 Offline Behavior Rules
text

READ operations:
  - Firestore serves cached data automatically when offline
  - Show orange "Offline Mode" banner at top of lists
  - Data may be up to X hours old (show last updated timestamp)

WRITE operations (Submit Complaint):
  - Save draft to Room DB immediately
  - Attempt Firestore write (will queue locally via Firebase)
  - Show: "Complaint saved. Will submit when connection returns."
  - Firebase auto-sends when connectivity restored

PHOTO UPLOADS:
  - Save photo URIs locally (Room DB draft)
  - Show: "Photos will upload when connected"
  - Upload queue processed when internet returns

NOTIFICATIONS:
  - FCM delivers when device comes online
  - Local Room DB stores notification history

NETWORK DETECTION:
  - ConnectivityManager registers callback
  - Online: normal mode
  - Offline: show banner, disable submit button with message
SECTION 10 — MULTILINGUAL SUPPORT
10.1 Supported Languages
Language	Code	Script
Kannada	kn	ಕನ್ನಡ
Hindi	hi	हिंदी
Tamil	ta	தமிழ்
Telugu	te	తెలుగు
Marathi	mr	मराठी
English	en	English
10.2 Implementation
Kotlin

// Language switching implementation
fun setAppLocale(context: Context, languageCode: String) {
    val locale = Locale(languageCode)
    Locale.setDefault(locale)

    val config = Configuration(context.resources.configuration)
    config.setLocale(locale)

    context.createConfigurationContext(config)

    // Save to SharedPreferences
    PreferenceManager.getDefaultSharedPreferences(context)
        .edit()
        .putString("app_language", languageCode)
        .apply()
}
10.3 String Resources
Create separate strings.xml files:

text

res/values/strings.xml (English — default)
res/values-kn/strings.xml (Kannada)
res/values-hi/strings.xml (Hindi)
res/values-ta/strings.xml (Tamil)
res/values-te/strings.xml (Telugu)
res/values-mr/strings.xml (Marathi)
10.4 Voice Input (Speech-to-Text)
Kotlin

// Voice input in selected language
val speechIntent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
             RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
    putExtra(RecognizerIntent.EXTRA_LANGUAGE, selectedLanguageCode) // e.g., "kn-IN"
    putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak your complaint...")
    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
}
startActivityForResult(speechIntent, SPEECH_REQUEST_CODE)

// Language codes for Indian languages:
// Kannada: "kn-IN"
// Hindi: "hi-IN"
// Tamil: "ta-IN"
// Telugu: "te-IN"
// Marathi: "mr-IN"
SECTION 11 — TECH STACK
Layer	Technology	Details
Language	Kotlin	100% Kotlin, Coroutines
Architecture	MVVM	ViewModel + StateFlow + Repository
UI	XML Layouts + Material Design 3	Green/white govt theme
Navigation	Jetpack Navigation Component	Single Activity, multiple Fragments
Database	Firebase Firestore	NoSQL, offline-capable, scalable
Auth	Firebase Phone Auth	OTP-based
Storage	Firebase Cloud Storage	Complaint and project photos
Push	Firebase Cloud Messaging	Complaint status notifications
Maps	Google Maps SDK	Complaint geo-map + heatmap
AI	Google Gemini API (gemini-1.5-flash)	Classification, chatbot, reports
Speech	Android SpeechRecognizer API	Voice complaint filing
Offline	Firestore offline persistence + Room	Draft preservation
Animation	Lottie	Success screen animations
Image	Glide	Photo loading and caching
Min SDK	Android 9.0 (API 28)	Target: API 34
Max APK Size	30 MB	As per constraints
SECTION 12 — FULL PROJECT FOLDER STRUCTURE
text

GramaAngana/
├── app/src/main/
│   ├── java/com/gramaangana/
│   │   │
│   │   ├── GramaAnganaApp.kt            # Application class — Firebase init
│   │   │
│   │   ├── ui/
│   │   │   ├── auth/
│   │   │   │   ├── SplashFragment.kt    # SCR-000
│   │   │   │   ├── LanguageSelectionFragment.kt  # SCR-001
│   │   │   │   ├── PhoneEntryFragment.kt  # SCR-002
│   │   │   │   ├── OTPVerificationFragment.kt  # SCR-003
│   │   │   │   ├── RoleSelectionFragment.kt  # SCR-003B
│   │   │   │   └── AuthViewModel.kt
│   │   │   │
│   │   │   ├── citizen/
│   │   │   │   ├── home/
│   │   │   │   │   ├── CitizenHomeFragment.kt  # SCR-004
│   │   │   │   │   └── CitizenHomeViewModel.kt
│   │   │   │   ├── complaint/
│   │   │   │   │   ├── SubmitComplaintFragment.kt  # SCR-005
│   │   │   │   │   ├── ComplaintSuccessFragment.kt  # SCR-006
│   │   │   │   │   ├── MyComplaintsFragment.kt  # SCR-006B
│   │   │   │   │   ├── ComplaintDetailFragment.kt  # SCR-007
│   │   │   │   │   └── ComplaintViewModel.kt
│   │   │   │   ├── chatbot/
│   │   │   │   │   ├── GramBotFragment.kt  # SCR-008
│   │   │   │   │   └── GramBotViewModel.kt
│   │   │   │   └── map/
│   │   │   │       ├── GeoMapFragment.kt  # SCR-009
│   │   │   │       └── GeoMapViewModel.kt
│   │   │   │
│   │   │   ├── projects/
│   │   │   │   ├── ProjectsFeedFragment.kt  # SCR-010
│   │   │   │   ├── PublishProjectFragment.kt  # SCR-015
│   │   │   │   └── ProjectViewModel.kt
│   │   │   │
│   │   │   ├── notifications/
│   │   │   │   ├── NotificationCenterFragment.kt  # SCR-011
│   │   │   │   └── NotificationViewModel.kt
│   │   │   │
│   │   │   ├── official/
│   │   │   │   ├── dashboard/
│   │   │   │   │   ├── OfficialDashboardFragment.kt  # SCR-012
│   │   │   │   │   └── OfficialDashboardViewModel.kt
│   │   │   │   ├── complaints/
│   │   │   │   │   ├── OfficialComplaintMgmtFragment.kt  # SCR-013
│   │   │   │   │   ├── AllComplaintsListFragment.kt  # SCR-014
│   │   │   │   │   └── OfficialComplaintViewModel.kt
│   │   │   │   └── reports/
│   │   │   │       ├── AIReportsFragment.kt  # SCR-016
│   │   │   │       └── AIReportsViewModel.kt
│   │   │   │
│   │   │   ├── admin/
│   │   │   │   ├── AdminPanelFragment.kt  # SCR-018
│   │   │   │   └── AdminViewModel.kt
│   │   │   │
│   │   │   └── shared/
│   │   │       └── SettingsFragment.kt  # SCR-019
│   │   │
│   │   ├── data/
│   │   │   ├── model/
│   │   │   │   ├── User.kt
│   │   │   │   ├── Complaint.kt
│   │   │   │   ├── Project.kt
│   │   │   │   ├── Notification.kt
│   │   │   │   ├── Village.kt
│   │   │   │   ├── ActivityLog.kt
│   │   │   │   ├── Milestone.kt
│   │   │   │   └── ComplaintAIAnalysis.kt
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── AuthRepository.kt
│   │   │   │   ├── ComplaintRepository.kt
│   │   │   │   ├── ProjectRepository.kt
│   │   │   │   ├── NotificationRepository.kt
│   │   │   │   └── UserRepository.kt
│   │   │   │
│   │   │   └── local/
│   │   │       ├── GramaAnganaDatabase.kt  # Room DB
│   │   │       ├── ComplaintDraft.kt       # Room entity
│   │   │       └── ComplaintDraftDao.kt    # Room DAO
│   │   │
│   │   ├── service/
│   │   │   ├── GeminiService.kt            # All Gemini AI calls
│   │   │   ├── FCMService.kt               # Push notification handling
│   │   │   └── SLAMonitorService.kt        # SLA breach detection
│   │   │
│   │   └── utils/
│   │       ├── NetworkMonitor.kt
│   │       ├── LocationHelper.kt
│   │       ├── LanguageHelper.kt
│   │       ├── PhotoCompressor.kt
│   │       ├── SLACalculator.kt
│   │       ├── ComplaintIDGenerator.kt
│   │       ├── Constants.kt
│   │       └── Extensions.kt
│   │
│   ├── res/
│   │   ├── layout/
│   │   ├── navigation/
│   │   │   ├── auth_nav_graph.xml
│   │   │   ├── citizen_nav_graph.xml
│   │   │   └── official_nav_graph.xml
│   │   ├── values/strings.xml
│   │   ├── values-kn/strings.xml
│   │   ├── values-hi/strings.xml
│   │   ├── values-ta/strings.xml
│   │   ├── values-te/strings.xml
│   │   ├── values-mr/strings.xml
│   │   ├── values/colors.xml
│   │   ├── values/themes.xml
│   │   └── raw/
│   │       └── success_animation.json  # Lottie animation
│   │
│   └── AndroidManifest.xml
│
├── google-services.json
├── local.properties          # GEMINI_API_KEY, MAPS_API_KEY
└── build.gradle.kts
SECTION 13 — BUSINESS LOGIC & RULES
13.1 Complaint ID Generation
Kotlin

fun generateComplaintId(): String {
    val year = Calendar.getInstance().get(Calendar.YEAR)
    val random = (10000..99999).random()
    return "GA-$year-$random"
}
13.2 SLA Rules
Category	SLA Hours	Escalation Trigger
Electricity	12 hours	SLA + 6 hours
Water Supply	24 hours	SLA + 12 hours
Drainage	48 hours	SLA + 24 hours
Road/Pothole	72 hours	SLA + 24 hours
Public Building	168 hours (7 days)	SLA + 48 hours
Other	72 hours	SLA + 24 hours
13.3 AI Priority Score to Department Mapping
AI Score	Priority Level	Action
9-10	P1 — Critical	Immediate notification to official + block admin
7-8	P2 — High	Notification to official, SLA = standard
4-6	P3 — Medium	Added to queue, normal processing
1-3	P4 — Low	Standard queue, longer SLA
13.4 Status Flow Rules
text

Valid status transitions:
pending → under_review → assigned → in_progress → work_completed → resolved
pending → rejected (only with reason)
any_status → escalated (when SLA breached)
escalated → in_progress (when block admin assigns)
resolved → (final — cannot be changed)
rejected → (final — cannot be changed)

Invalid transitions:
resolved → any other status
rejected → any other status
pending → resolved (must go through intermediate states)
13.5 Privacy Rules
text

Phone number visibility:
- Before booking accepted: phone number HIDDEN from all parties
  (masked as +91 98XXX X1234)
- Officials see full phone only after complaint is accepted/assigned
- Citizens never see official's personal phone (only official title)

Photo access:
- Complaint photos visible to: citizen (own), officials (all in panchayat)
- Resolution photos visible to: everyone (transparency)

Personal data:
- Comply with DPDP Act 2023
- Data encrypted at rest (AES-256) — handled by Firebase
- Data in transit encrypted (TLS 1.3) — handled by Firebase
SECTION 14 — BUILD ORDER FOR AI
text

PHASE 1 — SETUP:
  Step 1: Create Android project (Kotlin, Min API 28, Material 3 theme)
  Step 2: Add all dependencies to build.gradle
  Step 3: Configure Firebase (google-services.json, initialize Firestore + Auth + Storage + FCM)
  Step 4: Set up MVVM folder structure
  Step 5: Create all data model data classes
  Step 6: Define all Firestore path constants in Constants.kt
  Step 7: Set up green/white government color theme

PHASE 2 — AUTH FLOW:
  Step 8: SplashFragment with token check and role routing
  Step 9: LanguageSelectionFragment with locale switching
  Step 10: PhoneEntryFragment with Firebase Phone Auth
  Step 11: OTPVerificationFragment with auto-submit
  Step 12: RoleSelectionFragment for new users

PHASE 3 — CITIZEN FLOW:
  Step 13: CitizenHomeFragment with stats + AI alert card
  Step 14: SubmitComplaintFragment with camera, GPS, voice input
  Step 15: Photo upload to Firebase Storage
  Step 16: Complaint document creation in Firestore
  Step 17: ComplaintSuccessFragment with Lottie animation
  Step 18: MyComplaintsFragment with real-time listener
  Step 19: ComplaintDetailFragment with timeline and map
  Step 20: GramBotFragment with Gemini API chatbot
  Step 21: GeoMapFragment with Google Maps + complaint markers

PHASE 4 — OFFICIAL FLOW:
  Step 22: OfficialDashboardFragment with stats and tabs
  Step 23: SLA calculation and breach detection
  Step 24: OfficialComplaintMgmtFragment with assignment and update
  Step 25: FCM notification sending on status update
  Step 26: AllComplaintsListFragment with search and filter
  Step 27: PublishProjectFragment with milestone management
  Step 28: AIReportsFragment with Gemini report generation

PHASE 5 — GENAI INTEGRATION:
  Step 29: GeminiService.kt with all AI functions
  Step 30: Complaint categorization on submit
  Step 31: Gram-Bot conversational flow
  Step 32: Multilingual translation integration
  Step 33: AI civic alert on citizen home
  Step 34: AI infrastructure report generation

PHASE 6 — MULTILINGUAL:
  Step 35: Create strings.xml for all 6 languages
  Step 36: LanguageHelper.kt with locale switching
  Step 37: Voice input with language-specific speech recognition
  Step 38: Test all screens in Kannada

PHASE 7 — MAPS & NOTIFICATIONS:
  Step 39: GeoMapFragment with complaint density clustering
  Step 40: Heatmap mode for officials
  Step 41: NotificationCenterFragment with real-time updates
  Step 42: FCMService.kt for push notification handling

PHASE 8 — OFFLINE & ADMIN:
  Step 43: Firestore offline persistence configuration
  Step 44: Room DB for complaint drafts
  Step 45: NetworkMonitor with offline banner
  Step 46: AdminPanelFragment with sub-sections
  Step 47: SLA policy configuration screen

PHASE 9 — POLISH:
  Step 48: All empty states
  Step 49: All error states with retry options
  Step 50: Loading skeletons (not just spinners)
  Step 51: Accessibility — content descriptions, font scaling
  Step 52: Final Firestore security rules
  Step 53: End-to-end testing of complete complaint lifecycle
SECTION 15 — COMPLETE FEATURE CHECKLIST
Authentication
 Language selection on first launch
 Phone OTP authentication (Firebase)
 Role selection for new users
 Auto-login for returning users (role-based routing)
 Official account pending approval flow
 Logout with state clear
Citizen Features
 Home dashboard with AI civic alert
 Submit complaint with mandatory photo
 GPS location auto-detection
 Voice-to-text complaint in regional language
 Complaint category selection (8 categories)
 Severity selection (Low/Medium/High)
 AI auto-categorization suggestion
 Complaint submitted success with ID
 Real-time complaint status tracking
 Push notifications for status changes
 Complaint detail with activity timeline
 Rating resolved complaints (1-5 stars)
 View nearby complaints on map
 Government projects feed
 Gram-Bot AI chatbot
 Complaint upvoting
Official Features
 Dashboard with stats (pending, in progress, resolved)
 SLA breach alert banner
 AI priority-sorted complaint queue
 Assign complaint to department and officer
 Update complaint status with remarks
 Upload resolution photos (required for resolved)
 Escalate to block admin
 Heatmap view of complaint density
 Publish government projects with milestones
 Generate AI infrastructure reports
 Export complaints as CSV/PDF
 Send FCM notifications to citizens on update
GenAI Features
 Complaint auto-categorization (Gemini)
 AI priority scoring (1-10)
 Gram-Bot conversational assistant
 Multilingual complaint translation
 Civic alert/tip on citizen home
 AI weekly/monthly infrastructure report
 Smart complaint status query in chatbot
Admin Features
 Panchayat management
 Official account approval
 SLA policy configuration
 Cross-Panchayat analytics
 Escalated complaints management
 Data export for government audit
Non-Functional
 6 language support (kn, hi, ta, te, mr, en)
 Voice input in selected language
 Offline mode with draft preservation
 Firestore offline persistence
 SLA breach auto-escalation
 RBAC enforced via Firestore rules
 AES-256 encryption (Firebase handles)
 App loads in < 2 seconds
 Complaint submits in < 5 seconds
 AI response in < 3 seconds
 APK size < 30 MB
 Minimum 48dp touch targets
 WCAG 2.1 AA accessibility basics
SECTION 16 — SUCCESS CRITERIA
ID	Criteria	Definition of Done
SC-01	Complaint Submission	Citizen can submit complaint with photo + GPS in < 5 seconds
SC-02	AI Categorization	Gemini correctly categorizes complaint in < 3 seconds
SC-03	Real-Time Status	Status updates visible to citizen within 2 seconds of official update
SC-04	Multilingual	All 6 languages work correctly including voice input
SC-05	Gram-Bot	Chatbot answers complaint status queries with live data
SC-06	SLA Escalation	Breached complaints auto-escalate to block admin
SC-07	Offline Mode	Draft complaints preserved and submitted on reconnect
SC-08	Official Dashboard	Priority-sorted queue loads correctly with SLA countdown
SC-09	AI Report	Infrastructure report generated within 5 seconds
SC-10	Security	Citizens cannot edit official listings — Firestore rules enforced
SC-11	Map View	All active complaints visible as color-coded markers on map
SC-12	Photo Evidence	Resolution photos mandatory and properly stored in Firebase Storage
END OF STANDARD OPERATING PROCEDURE

Document: Grama-Angana App SOP v1.0 | Based on Grama_Angana_Project_chetan.pdf PRD | Complete AI Development Instruction Set | All screens, navigation flows, Firestore schema, RBAC rules, GenAI prompts (5 features), multilingual implementation, SLA logic, offline mode, and full build sequence specified | Hand this document directly to any AI coding tool to generate the complete Android application