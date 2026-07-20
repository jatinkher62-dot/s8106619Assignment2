# s8106619Assignment2

## NIT3213 Android Application Development – Final Assignment

**Student ID:** s8106619  
**Class location:** Sydney  
**Application theme:** Fitness-inspired Android interface  
**Project type:** API-integrated Android application

## Project Overview

This Android application demonstrates API integration, dependency injection, clean project organisation, RecyclerView usage, screen navigation, ViewModels, repositories, and error handling.

The application contains three required screens:

1. **Login Screen** – authenticates the student through the Sydney API endpoint.
2. **Dashboard Screen** – retrieves and displays entities returned by the API in a RecyclerView.
3. **Details Screen** – displays all information for the selected entity, including its description.

The visual styling uses a dark fitness-inspired theme with neon-green highlights. The entity content shown on the Dashboard is supplied dynamically by the assessment API and may not match the visual theme.

## Login Credentials

- **Username:** `s8106619`
- **Password:** `Jatin`
- **Authentication endpoint:** `POST /sydney/auth`

## API

**Base URL**

```text
https://nit3213api.onrender.com/
```

**Authentication**

```text
POST /sydney/auth
```

Example request:

```json
{
  "username": "s8106619",
  "password": "Jatin"
}
```

A successful response returns a `keypass`.

**Dashboard**

```text
GET /dashboard/{keypass}
```

The returned entities are displayed in the Dashboard RecyclerView. Their descriptions are excluded from the summary cards and displayed only on the Details screen.

## Main Features

- Student authentication through Retrofit
- Validation and user-friendly login errors
- API keypass handling
- RecyclerView dashboard
- Dynamic entity display
- Clickable entity cards
- Details screen with complete entity information
- Back navigation to the existing Dashboard
- Hilt dependency injection
- Repository pattern
- ViewModel-based business logic
- Kotlin coroutines
- Unit testing support
- Clean and commented Kotlin code

## Architecture

```text
com.example.fitnessappnew
├── data
│   ├── api
│   │   └── ApiService.kt
│   ├── model
│   │   ├── LoginRequest.kt
│   │   ├── LoginResponse.kt
│   │   └── DashboardResponse.kt
│   └── repository
│       └── AppRepository.kt
├── di
│   └── NetworkModule.kt
├── ui
│   ├── login
│   │   └── LoginViewModel.kt
│   └── dashboard
│       ├── DashboardViewModel.kt
│       └── DashboardAdapter.kt
├── FitnessApplication.kt
├── LoginActivity.kt
├── HomeActivity.kt
└── ProfileActivity.kt
```

## Technologies and Libraries

- Kotlin
- Android XML layouts
- AndroidX
- RecyclerView
- ViewModel and LiveData
- Kotlin Coroutines
- Retrofit
- Gson
- OkHttp logging interceptor
- Hilt
- JUnit
- MockK

## Build and Run Instructions

1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle to finish syncing and downloading dependencies.
4. Confirm a compatible Android SDK is installed.
5. Start an emulator or connect an Android device.
6. Select the `app` run configuration.
7. Click **Run**.
8. Log in using:
   - Username: `s8106619`
   - Password: `Jatin`

The API is hosted on Render. If the first request fails because the service is inactive, wait briefly and retry.

## Testing

Local unit tests are stored under:

```text
app/src/test/java/com/example/fitnessappnew/
```

Run tests using Android Studio or:

```text
gradlew test
```

The tests should focus on critical components such as ViewModels, repositories, and RecyclerView adapter behaviour.

## Demonstration Flow

1. Launch the application.
2. Show validation or an unsuccessful login attempt.
3. Log in with the correct credentials.
4. Explain that the returned `keypass` is passed to the Dashboard request.
5. Show the RecyclerView entities.
6. Explain that descriptions are intentionally excluded from Dashboard cards.
7. Select an entity.
8. Show all properties and the description on the Details screen.
9. Press **Back to Dashboard** and verify that the existing Dashboard remains loaded.
10. Show Hilt annotations, Retrofit endpoints, repository, ViewModels, and unit-test results.

## Important Notes

- The app theme is fitness-inspired.
- Dashboard records are not hard-coded; they are returned by the university API.
- `HomeActivity` functions as the required Dashboard screen.
- `ProfileActivity` currently functions as the required Details screen.
- Internet permission is declared in `AndroidManifest.xml`.

## Author

**Jatin**  
**Student ID:** s8106619
