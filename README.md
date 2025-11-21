# Chess Android App ♟️

**International Chess Tournament Platform**

![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-purple)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Enabled-green)
![Android](https://img.shields.io/badge/Platform-Android-green)

A modern Android chess application built with **Kotlin** and **Jetpack Compose**. It features a robust chess engine, a sleek UI, and a simulated online tournament system.

## 🚀 Features

- **Play Chess**: Fully functional chess board with move validation and piece logic.
- **Modern UI**: Built entirely with Jetpack Compose for a responsive experience.
- **Online Tournaments**: Browse and join international tournaments (Simulated).
- **Matchmaking**: Find opponents from around the world (Simulated).

## 🛠️ Setup & Installation

This project is designed to be opened in **Android Studio**.

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/rashedhasan090/chess_android.git
    ```
2.  **Open in Android Studio**:
    - Launch Android Studio.
    - Select "Open" and navigate to the `chess_android` directory.
3.  **Sync Gradle**:
    - Allow Android Studio to download dependencies and sync the project.
4.  **Run**:
    - Connect an Android device or start an emulator.
    - Click the "Run" button (green play icon).

## 📱 Project Structure

- `logic/`: Contains the pure Kotlin chess engine (`GameEngine.kt`).
- `ui/`: Contains Jetpack Compose UI components (`ChessBoard.kt`, `TournamentScreen.kt`).
- `network/`: Contains networking stubs for matchmaking (`Matchmaker.kt`).

## ⚠️ Note
This is a client-side implementation. The online features use mock data to demonstrate the user flow and architecture.
