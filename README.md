# Travel Planner


## Overview

Travel Planner is an Android mobile application designed to help users organize and manage trips more efficiently. Instead of storing travel plans across multiple apps or documents, this application provides a centralized platform for creating trips, organizing destinations, planning itineraries, and storing travel journal entries.

The app was inspired by the experience of manually organizing travel ideas and schedules using tools like Google Docs. Travel Planner simplifies this process by allowing users to manage everything directly from their mobile device.


---

# Features

## Trip Management
- View all planned trips
- Create new trips
- Edit existing trip details
- View detailed trip information

## Activity Planning
- Add activities to trips
- Edit activity details
- View activity information
- Organize activities using color categories

## Travel Journal
- Create travel journal entries
- Edit journal entries
- View entries for specific trips
- Store notes, memories, likes/dislikes, and discoveries


---

# Tech Stack

- Kotlin
- Android Studio
- Jetpack Compose
- Room Database
- MVVM Architecture

---

# Architecture

The application follows the **Model–View–ViewModel (MVVM)** architecture pattern.

## Components

### Model
- Room database entities
- Data storage logic
- Trip, Activity, and Journal models

### View
- Jetpack Compose UI screens
- Navigation components
- User interaction components

### ViewModel
- UI state management
- Business logic
- Database communication

---

# Database

The application uses a local Room database to allow offline access to travel plans and journal entries.

Stored data includes:
- Trips
- Activities
- Journal Entries

---

# Requirements and Features

## Essential Features
- View Trips
- Create Trips
- Edit Trips
- View Trip Details
- Add Activities
- Edit Activities
- View Activity Details

## Desirable Features
- Travel Journal Entries

---


# How to Run

1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle dependencies
4. Run the application on an emulator or Android device
