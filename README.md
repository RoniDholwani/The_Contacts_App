# The Contacts App 📱

A modern, professional Android contact management application built with Kotlin and Jetpack Compose. Manage your contacts with a beautiful, intuitive interface that supports both light and dark themes.

![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-purple?style=flat-square&logo=kotlin)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2026.04.01-blue?style=flat-square&logo=android)
![Minimum SDK](https://img.shields.io/badge/Min%20SDK-24-green?style=flat-square&logo=android)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-brightgreen?style=flat-square&logo=android)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

</div>

## ✨ Features

- 🎨 **Modern UI/UX** - Beautiful Material 3 design with smooth animations
- 🌓 **Dark & Light Theme** - Automatically adapts to your device theme
- 📷 **Contact Images** - Add and manage contact photos with circle crop
- ✏️ **Full CRUD Operations** - Create, Read, Update, and Delete contacts
- 💾 **Local Storage** - All data stored securely using Room Database
- 🖼️ **Image Management** - Images stored in internal storage for privacy
- 📱 **Responsive Design** - Adapts to different screen sizes and system bars
- 🎯 **Input Validation** - Proper validation for phone numbers and emails
- 🔍 **Expandable Cards** - Click to expand and view full contact details
- 🎭 **Splash Screen** - Animated splash screen with loading animations

## 🛠️ Tech Stack

### Core
- **[Kotlin](https://kotlinlang.org/)** - Modern programming language for Android
- **[Jetpack Compose](https://developer.android.com/jetpack/compose)** - Modern UI toolkit
- **[Material 3](https://m3.material.io/)** - Latest Material Design components

### Architecture & State Management
- **MVVM Architecture** - Model-View-ViewModel pattern
- **[LiveData](https://developer.android.com/topic/libraries/architecture/livedata)** - Observable data holder
- **[ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)** - UI state management
- **[Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)** - Asynchronous programming

### Database & Storage
- **[Room Database](https://developer.android.com/training/data-storage/room)** - Local SQLite abstraction
- **Internal Storage** - Secure image file storage

### Image Loading
- **[Coil](https://coil-kt.github.io/coil/)** - Kotlin-first image loading library

### Navigation
- **[Navigation Compose](https://developer.android.com/jetpack/compose/navigation)** - Type-safe navigation

## 📁 Project Structure

```
com.rdcontactsapp/
├── Contacts.kt # Data entity class
├── ContactsDao.kt # Database access object
├── ContactDB.kt # Room database class
├── ContactRepo.kt # Repository layer
├── ContactVM.kt # ViewModel layer
├── SplashActivity.kt # Splash screen with animations
├── MainActivity.kt # Main activity with all screens
└── ui/theme/
├── Color.kt # Color definitions
├── Theme.kt # Theme configuration
└── Type.kt # Typography definitions
```


## 🚀 Getting Started

### Prerequisites

- Android Studio Ladybug or later
- JDK 11 or higher
- Android SDK 36
- Kotlin 2.0.21

### Installation

1. **Clone the repository**
```
git clone https://github.com/ronitdholwani/the-contacts-app.git
```

2. **Open in Android Studio**

```
cd the-contacts-app
```

3. **Sync Gradle**

- Open the project in Android Studio
- Wait for Gradle sync to complete
- Run the app
- Connect an Android device or start an emulator
- Click Run ▶️ or press Shift + F10
- Build from Command Line
```
./gradlew assembleDebug
```

### 📱 App Screens

1. **Splash Screen**
   
- Animated app icon with rotation effects
- Loading progress bar
- App name and developer credits
- Smooth transitions

2. **Main Dashboard (Display Contacts)**
   
- List of all contacts with images
- Empty state when no contacts exist
- FAB button to add new contacts
- Expandable cards showing details
- Swipe/click to view full details

3. **Add Contact Screen**

- Image picker from gallery
- Circle crop image preview
- Form fields for name, phone, email
- Input validation
- Save to Room database

4. **Edit Contact Screen**

- Pre-filled form with existing data
- Update contact image
- Modify any contact field
- Validation on update

5. **Contact Details (Expanded Card)**

- Full contact information display
- Edit button navigation
- Delete with confirmation dialog
- Professional layout

## 🗄️ Database Schema

### Contacts Table

Column	Type	Description
id	INTEGER	Primary Key (Auto-generated)
imagePath	TEXT	Path to image in internal storage
name	TEXT	Contact full name
phoneNo	TEXT	Contact phone number
email	TEXT	Contact email address

## 🎨 Theme Configuration
The app automatically switches between themes based on device settings:

### Light Theme
- Background: Off-white (#F5F5F5)
- Surface: Light gray (#FAFAFA)
- Accent: Purple (#6200EE)

### Dark Theme
- Background: Dark (#121212)
- Surface: Jet black (#2A2A2A)
- Accent: Light purple (#BB86FC)

## 🔧 Configuration

### Permissions
```
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES"/>
```

### Build Configuration
- Min SDK: 24 (Android 7.0)
- Target SDK: 36 (Android 15)
- Compile SDK: 36
- AGP: 8.11.2
- Kotlin: 2.0.21

## 📦 Dependencies

### Gradle Plugins
- Android Gradle Plugin 8.11.2
- Kotlin Android 2.0.21
- Kotlin Compose Compiler 2.0.21
- Google DevTools KSP 2.0.21-1.0.25

### Main Libraries
- Compose BOM - 2026.04.01
- Room - 2.8.4
- Navigation Compose - 2.9.8
- Coil Compose - 2.7.0
- Lifecycle - 2.10.0

## 🤝 Contributing

Contributions are welcome! Here's how you can help:
1. Fork the repository
2. Create a feature branch (git checkout -b feature/AmazingFeature)
3. Commit your changes (git commit -m 'Add some AmazingFeature')
4.Push to the branch (git push origin feature/AmazingFeature)
5. Open a Pull Request


## 👨‍💻 Developer

<div align="center">
Ronit Dholwani
Android Developer | Kotlin Enthusiast | UI/UX Designer

📧 ronitkailash1006@gmail.com <br>
💻 GitHub: [https://github.com/RoniDholwani](https://github.com/RoniDholwani) <br>
💻 Linkedin: [https://github.com/RoniDholwani](https://www.linkedin.com/in/ronit-dholwani/) <br>

</div>

### 🙏 Acknowledgments

- Android Developers - Official documentation
- Jetpack Compose - Modern Android UI
- Material Design 3 - Design system
- Kotlin - Programming language

## 📊 Project Status

✅ Splash Screen - Completed with animations <br>
✅ Contact Management - Full CRUD operations <br>
✅ Image Handling - Gallery picker and internal storage <br>
✅ Dark Theme - Automatic theme switching <br>
✅ Input Validation - Form validation <br>
✅ Navigation - Multi-screen navigation <br>
🚧 Search Functionality - Planned for future <br>
🚧 Contact Groups - Planned for future <br>
🚧 Backup & Restore - Planned for future <br>

<div align="center">
Made with ❤️ by Ronit Dholwani
Efficient. Elegant. Exceptional.
</div> 
