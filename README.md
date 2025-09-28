# MySukiTechnicalApp

A simple Login/Register app built with Jetpack Compose following Clean Architecture and MVVM, with proper validation and unit testing.  
This project was created as part of a technical exam to demonstrate modern Android development best practices.

---

## Features
- User Login with Supabase Authentication  
- User Register with email + password validation  
- Sign Out support  
- Real-time form validation for email, password, and confirm password  
- Error messages displayed for invalid inputs or failed authentication  
- Unit tests for repository, use cases, ViewModel, and validation utilities  

---

## Tech Stack
- Language: [Kotlin](https://kotlinlang.org/)  
- UI: [Jetpack Compose](https://developer.android.com/jetpack/compose)  
- Architecture: Clean Architecture + MVVM  
- Dependency Injection: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)  
- Coroutines & Flow for async programming  
- Backend: [Supabase](https://supabase.com/) (Authentication only)  
- Testing: JUnit, Coroutine Test, Mockk  

---

## Architecture Overview
The app is structured using Clean Architecture and MVVM:  

- Presentation layer → Compose UI + `AuthViewModel`  
- Domain layer → Use cases (`LoginUseCase`, `SignUpUseCase`, `SignOutUseCase`)  
- Data layer → `AuthRepositoryImpl` handling Supabase API calls  

This separation ensures better testability and maintainability.

---

## Design / Branding
The app uses a simple color palette:  

val PrimaryGreen   = Color(0xFF2F4F4F)
val TealAccent     = Color(0xFF008080)
val GoldAccent     = Color(0xFFFFD700)

val BackgroundLight = Color(0xFFF9FAFB)
val SurfaceLight    = Color(0xFFFFFFFF)

val BackgroundDark  = Color(0xFF121212)
val SurfaceDark     = Color(0xFF1E1E1E)

val TextPrimary   = Color(0xFF1F2937)
val TextSecondary = Color(0xFF4B5563)

val ErrorRed     = Color(0xFFD32F2F)
val SuccessGreen = Color(0xFF388E3C)
val ButtonGreen  = Color(0xFF388E3C)

Notes
 
-Supabase is used only for authentication (login/register).
-Password validation enforces:
-At least 8 characters
-One uppercase, one lowercase
-One number
-One special character
-Future improvements could include:
-Dark theme support
-More Supabase features (e.g., user profiles, storage)
-UI polish & animations
