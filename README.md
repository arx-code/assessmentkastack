# AI Personal Assistant – Android Developer Internship Assignment

## Overview

This project is a modern Android application built as part of the Android Developer Internship assessment. The application demonstrates a personalized AI assistant experience using **Kotlin**, **Jetpack Compose**, and the latest Android Jetpack libraries while following the **MVVM (Model-View-ViewModel)** architecture.

The application is designed with an **offline-first approach**, reactive UI using **StateFlow**, persistent local storage, and a custom animated user experience.

---

# Features

## Part 1 – Onboarding

### Step 1 – Value Proposition

* Swipeable onboarding screen
* Animated text reveal
* One value proposition displayed at a time

### Step 2 – User Information

Collects:

* Name
* Age
* Phone Number
* OTP Verification (Mock OTP: **1234**)

Validation:

* Name cannot be empty
* Age must be valid
* Phone number must contain exactly 10 digits
* OTP must match **1234**

### Step 3 – Personality Selection

* Tag grid built with Jetpack Compose
* User selects exactly **three personality traits**
* Selection validation before continuing

### Persistence

All onboarding data is stored inside a single **UserProfile** model and persisted using **Jetpack DataStore**.

Back navigation preserves all entered information.

---

# Home Screen

## Aura Circle

Implemented using **Jetpack Compose Canvas API** only.

Features:

* Breathing animation while idle
* Dynamic glow animation
* Microphone amplitude visualization using **AudioRecord**
* Reusable composable accepting UI state

No external animation libraries are used.

---

## Input Behaviour

* Microphone button activates listening mode.
* Keyboard button reveals an animated bottom input panel.
* Input panel uses custom animation instead of default keyboard resizing.

---

## Chat History

* Stored locally using Room Database
* Displays:

  * Sender
  * Message
  * Timestamp
* Supports pagination (20 messages per page)

---

# Coroutine State Machine

Every outgoing message follows the pipeline:

```text
Typing
   ↓
Validating
   ↓
Processing
   ↓
Responding
   ↓
Idle
```

Implementation details:

* Kotlin Coroutines
* StateFlow
* Sealed Classes

Features:

* Automatic cancellation when a new message arrives
* Processing timeout after **8 seconds**
* Error state with retry support

---

# Offline-First Data Layer

## Room Database

Entities:

* UserProfile
* ChatMessage
* Reminder

ChatMessage stores a custom **MessageMeta** object using Room TypeConverters.

All DAO queries expose **Flow**.

---

## WorkManager Sync

Background synchronization runs only when:

* Network is available
* Changed rows exist

Synchronization strategy:

* Upload only modified rows
* Track synchronization using `lastSyncedAt`
* Local changes always win during conflicts

Sync status is exposed through **StateFlow** and observed by the UI.

---

# Architecture

The project follows the **MVVM architecture** with a clear separation of responsibilities.

```text
Presentation (Jetpack Compose)
        │
        ▼
ViewModel
        │
        ▼
Repository
        │
 ┌──────┼──────────────┐
 ▼      ▼              ▼
Room  DataStore   WorkManager
        │
        ▼
     StateFlow
        │
        ▼
Jetpack Compose UI
```

---

# Project Structure

```text
app
│
├── data
│   ├── database
│   ├── datastore
│   ├── repository
│   ├── worker
│   └── audio
│
├── model
│
├── navigation
│
├── state
│
├── ui
│   ├── onboarding
│   ├── home
│   ├── chat
│   └── components
│
├── util
│
└── MainActivity.kt
```

---

# Technologies Used

* Kotlin
* Jetpack Compose
* Material 3
* MVVM Architecture
* StateFlow
* Kotlin Coroutines
* Room Database
* DataStore
* WorkManager
* Canvas API
* AudioRecord
* Navigation Compose
* JUnit
* Mockito / MockK
* Coroutine Test Library

---

# Architecture Decisions

## Why MVVM?

MVVM separates UI, business logic, and data access, making the application easier to maintain and test.

---

## Why Repository Pattern?

The Repository acts as a single source of truth by abstracting local storage and synchronization logic from the ViewModels.

---

## Why StateFlow?

StateFlow provides lifecycle-aware, reactive state updates for Jetpack Compose and integrates naturally with Kotlin Coroutines.

---

## Why DataStore?

DataStore is used to persist user preferences and onboarding information because it is asynchronous, type-safe, and replaces SharedPreferences.

---

## Why Room?

Room provides structured local persistence with compile-time query validation and reactive Flow support.

---

## Why WorkManager?

WorkManager guarantees reliable background synchronization that respects Android lifecycle and network constraints.

---

# Unit Testing

The following scenarios are covered:

* Happy path state transition
* Cancellation during processing
* Timeout transition to Error state

Tests are implemented using:

* JUnit
* kotlinx-coroutines-test
* MockK / Mockito

---

# Assumptions

* OTP verification is mocked using the value **1234**.
* Synchronization is demonstrated locally without a production backend.
* Only changed records are synchronized using the `lastSyncedAt` timestamp.
* Local data takes precedence during synchronization conflicts.

---

# Future Improvements

* Real authentication service
* Cloud synchronization
* Push notifications
* AI backend integration
* Voice recognition
* Encryption for local database
* Proto DataStore migration
* UI testing with Compose Test
* End-to-end integration testing

---

# Build Instructions

## Requirements

* Android Studio Narwhal (or newer)
* Android SDK 35+
* Kotlin 2.x
* Gradle 8+

## Steps

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run the application on an emulator or physical device.
5. Grant microphone permission when prompted.

---

# Author

**Amer Shabbir Khan**

Bachelor of Engineering (Computer Engineering)

Android & Java Developer
