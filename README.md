# Foursquare Places Android App

This is a sample Android application that fetches a list of nearby places using the [Foursquare API](https://docs.foursquare.com/fsq-developers-places/reference), displays them in a list, and allows users to view more details for each place. It supports offline usage by caching data in a local database and uses modern Android development libraries and practices such as **Jetpack Compose**, **Room**, **Coroutines**, and **Hilt** for dependency injection.

---

## 📱 Features

- Fetches nearby places using the Foursquare API
- Displays list of places with name and basic details
- Tapping a place shows more detailed information
- Stores data locally using Room database
- Works offline with cached data
- Built with Jetpack Compose
- Reactive architecture with unidirectional data flow
- Clean MVVM architecture
- Dependency injection using Hilt
- Support for portrait and landscape mode

---

## ⚙️ Setup Instructions

1. **Clone the repository**:

2. **Get a Foursquare API Key**:

    - Follow [Foursquare for Developers](https://docs.foursquare.com/fsq-developers-places/reference/getting-started)
    - Create an app and obtain your **Service API Key**

3. **Update `build.gradle.kts`**:

   Open the `build.gradle.kts` file and replace the placeholder in the `buildConfigField` line with your actual key:

   ```kotlin
   buildConfigField("String", "FOURSQUARE_SERVICE_KEY", "\"PLACE_KEY_HERE\"")
   ```

   Replace `"PLACE_KEY_HERE"` with your real Foursquare API key:

   ```kotlin
   buildConfigField("String", "FOURSQUARE_SERVICE_KEY", "\"YOUR_API_KEY_HERE\"")
   ```

4. **Build and Run** the project on your emulator or device.

---

## 🧱 Architecture Overview

The app follows the [MVVM (Model-View-ViewModel)](https://developer.android.com/topic/architecture) architecture pattern with **unidirectional data flow** and a **reactive codebase**:

- **Model (Data Layer)**: Responsible for data sources (network and database), entities, and business logic via repositories.
- **ViewModel**: Mediates between UI and Model, exposing state and handling logic.
- **View (UI Layer)**: Composables that render UI from state and send events to the ViewModel.

### 🔄 Why MVVM and Unidirectional Data Flow?

- **Unidirectional data flow** simplifies debugging and state management by ensuring data only flows one way:  
  `Data Layer ➜ ViewModel ➜ UI ➜ ViewModel (event) ➜ Data Layer`

- The **database is treated as the single source of truth**. The repository updates the database, which emits updates to the UI via reactive flows. This design ensures consistency, simplifies caching, and guarantees real-time UI updates.

---

## 🗂️ Package Structure

### `data`

This is the **Data Layer**, containing:

- **Models**: Separated per concern — API models, database entities, domain models, etc.  
  Each module has its own models, allowing loose coupling and better scalability. In case of multimodular app changes in one module's entities would not require significant changes in other modules.
    - All entities are **immutable**
    - Networking models use `@SerializedName` annotations, which avoids issues with code obfuscation
- **Repositories**:
    - Expose data from databases using `Flow`
    - Fetch from network and cache into Room DB
    - Also expose **stateful data** (loading, error, success), not just raw entities, so UI can respond to operations triggered by various components, such as WorkManager, Services or other logic. 
- **Networking**: Retrofit interfaces, interceptors
- **Database**: Room DAOs, entities, database configuration

This layered, reactive, and state-aware repository design enables seamless UI updates and supports easily advanced features like background fetching, pagination, or being notified when other components are mutating resources and their contextual state.

### `ui`

This is the **UI Layer**, consisting of:

- **Composables** for each screen
- **ViewModels** which:
    - Observe state from repositories
    - Transform it into **view states** (marked with `@Stable` for Compose optimization)
    - Handle UI events (e.g. user clicks)
- Composables re-render automatically when state updates

This ensures a clean separation of UI rendering and logic, and leverages Compose's power for declarative UIs.

### `di` (Dependency Injection)

- Hilt modules used to provide:
    - Repositories
    - Database
    - Network clients (Retrofit, OkHttp)
    - Other shared instances

---

## 🚧 Known Limitations & Areas for Improvement

To bring this app closer to production-level quality, the following improvements would be needed:

### 🔍 Data & API Handling
- Entities currently use only a subset of available Foursquare API parameters
- API documentation lacks clarity on nullability — models should be reviewed
- **API keys should not be stored in `BuildConfig`** — prefer secure storage (e.g., server or JNI/native code)
- Interceptors do not handle expired JWTs or API token invalidation
- All requests are intercepted — should limit to Foursquare-only calls

### 💾 Database & Repository Enhancements
- DAO should support **pagination** instead of loading all places at once
- Filtering logic should be moved into DAO queries, not handled in Kotlin
- Repositories should expose **StateFlow** instead of plain `Flow` to allow active emission of state (e.g. our list screen that observes places in the database should also be notified about loading if someone calls `refreshPlaces()`)
- Repository should handle **pagination metadata**, and prefer composition over inheritance
- Repositories could use their own coroutine scopes, **decoupling from ViewModels** to allow background fetches beyond ViewModel lifespan as they are used by multiple view models
- Places should be filtered based on lat/lng — currently API defaults to IP-based location if omitted

### 🧪 Testing & UI
- No **unit tests**, **integration tests**, or **UI tests** are implemented
- No **Jetpack Compose previews** for UI components — would help with design-time iteration

---

## 📚 Tech Stack

- **Jetpack Compose** – UI framework
- **Kotlin Coroutines & Flow** – Asynchronous and reactive data streams
- **Room** – Local database
- **Retrofit & OkHttp** – Networking
- **Hilt** – Dependency injection
- **MVVM** – Architecture pattern

---
