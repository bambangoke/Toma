# Toma - Pomodoro Timer

Toma is a clean, modern Pomodoro timer application built for Android using Jetpack Compose and Material 3. It helps you stay focused and manage your time effectively using the Pomodoro technique.

## Features

- **Three Timer Modes:**
  - **Focus:** 25-minute deep work sessions.
  - **Short Break:** 5-minute quick refresh.
  - **Long Break:** 15-minute extended rest.
- **Visual Progress:** A circular progress indicator that provides real-time visual feedback on the remaining time.
- **Notifications:** Plays a system sound and shows a snackbar message when the timer finishes.
- **Modern UI:** Built with Material 3 components, featuring a sleek, responsive design that supports dynamic themes.
- **Intuitive Controls:** Easily switch between modes, play/pause the timer, and reset whenever needed.

## Tech Stack

- **Kotlin:** The primary programming language.
- **Jetpack Compose:** For building a modern, declarative UI.
- **Material 3:** For consistent and beautiful design elements.
- **StateFlow & ViewModel:** For robust state management and architectural separation of concerns.
- **Kotlin Coroutines:** For efficient, non-blocking timer logic.

## Getting Started

### Prerequisites

- Android Studio Koala or newer.
- Android SDK 34+.

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/toma.git
   ```
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Run the app on an emulator or a physical device.

## Project Structure

- `TimerViewModel.kt`: Handles the timer logic, state management, and mode switching.
- `TimerScreen.kt`: The main UI component containing the timer display, controls, and mode selector.
- `MainActivity.kt`: The entry point of the application.
- `ui/theme/`: Contains the Material 3 theme definitions, including colors and typography.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details (if applicable).
