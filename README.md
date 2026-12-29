# coforgeTestApp
AssessmentRepository

## 1. Project Overview
- Application purpose
- Functional features
- Supported Android version

## 2. Features
- Splash screen
- Mock login authentication
- Customer account summary
- REST API integration
- Bottom navigation
- Payments placeholder
- Cards placeholder
- Profile screen
- Logout

## 3. Architecture
- MVVM
- Clean Architecture
- Presentation layer
- Domain layer
- Data layer
- Dependency injection
- Repository pattern

## 4. Project Structure
Presentation Layer
-  Displays UI and handles user interactions.

Domain Layer
- Contains business logic and use cases. Independent of Android frameworks.

Data Layer
- Provides data through APIs, local storage and repositories.

Dependency Injection (DI) Modules
- Hilt is used to manage dependencies and object creation.
    - NetworkModule: Provides a singleton Retrofit `UserApiService` with Gson converter and JSONPlaceholder API configuration.
    - RepositoryModule: Uses `@Binds` to map repository interfaces (`AuthRepository`, `UserRepository`, `AccountRepository`) to their respective implementations.
    
Benefits: Reduces coupling, simplifies dependency management, and improves testability and maintainability.

Dark Mode Support
- Supports Light and Dark themes based on Android system settings.
   - Uses Jetpack Compose isSystemInDarkTheme() for automatic theme detection.
   - Applies Material 3 dynamic color schemes based on the selected theme.

## 5. Technology Stack
- Kotlin
- Jetpack Compose
- Retrofit
- Coroutines
- StateFlow
- Navigation Compose
- Hilt
- DataStore
- JUnit
- MockK

## 6. API Integration
Endpoint:
https://jsonplaceholder.typicode.com/users

Explain:
- API request
- Response model
- DTO mapping
- Loading state
- Error handling

## 7. Mock Authentication
Explain:
- Demo credentials
- Validation
- Session handling
- Logout

## 8. Mock Banking Accounts
Explain the local account data source
and the sample account information.

## 9. Setup and Execution
- Prerequisites
- Clone repository
- Open in Android Studio
- Sync Gradle
- Run application

## 10. Testing
- Unit test coverage
- Test execution command
- Test scenarios

## 11. Design Decisions
The technology and architecture choices were made to demonstrate a maintainable, testable and scalable Android application.

MVVM handles presentation logic, Clean Architecture separates business logic from implementation details, Hilt manages dependencies, Retrofit handles networking, DataStore manages local authentication state, and Jetpack Compose provides a declarative UI.

The design also keeps authentication navigation separate from the authenticated application area, making it easier to extend the application with additional screens and features.
