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
Explain the responsibility of each package.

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
