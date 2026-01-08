# ⚡ Pokedex Challenge Submission

Welcome to my Pokedex Application! This project is a dual-layer application designed to search and display Pokemon information using the [PokeAPI](https://pokeapi.co/).

## 🌟 Project Overview

This solution is divided into two distinct components:
1.  **Backend ("The Brain")**: A robust REST API written in **Java** (Zero-Dependency). It handles data fetching, processing, and caching.
2.  **Frontend ("The Face")**: A modern, responsive web interface built with **React** and **Vite**. It provides a premium user experience with live searching and dynamic result cards.

## 🚀 Quick Start (Easiest Way)

I have provided automation scripts to get you up and running instantly.

**Prerequisites:**
-   **Java JDK (11 or higher)**
-   **Node.js & NPM**

**Steps:**
1.  **Windows**: Double-click `start_project.bat`.
2.  **PowerShell Users**: Right-click `start_project.ps1` and select "Run with PowerShell".

These scripts will:
-   Compile the Java backend.
-   Start the Backend Server (Port `8080`).
-   Start the Frontend Development Server (Port `5173`).
-   Display the URLs to access the app.

---

## 🛠️ Manual Setup

If you prefer to run things manually or debug, here is how you do it.

### 1. Backend (Java)
Located in `pokedex-backend/`.

**Compile:**
```bash
javac -d out src/com/pokedex/**/*.java
```
*(Note: Run this from inside `pokedex-backend` folder or adjust paths)*

**Run:**
```bash
java -cp out com.pokedex.Main
```
The server will start at `http://localhost:8080`.

**API Endpoint:**
-   `GET /api/pokemon/{name}`
-   Example: `http://localhost:8080/api/pokemon/pikachu`

### 2. Frontend (React)
Located in `pokedex-frontend/`.

**Install Dependencies:**
```bash
cd pokedex-frontend
npm install
```

**Run:**
```bash
npm run dev
```
The app will open at `http://localhost:5173`.

---

## ✨ Key Features

### Backend
-   **Zero-Dependency Design**: Built using standard `com.sun.net.httpserver` and `java.net.http`. No heavy frameworks like Spring Boot were used to ensure it runs on any standard environment without build tool headaches (Maven/Gradle).
-   **Smart Caching**: Implements an in-memory `Cache` with a Time-To-Live (TTL) mechanism. Repeating the same search is near-instantaneous.
-   **Error Handling**: Gracefully handles 404s (Pokemon not found), Network errors, and Bad Requests.
-   **JSON Parsing**: Custom regex-based JSON parser to handle PokeAPI responses efficiently.

### Frontend
-   **Modern UI/UX**: Dark mode aesthetic with "Glassmorphism" design.
-   **Real-time Interactions**: Smooth animations on hover and load.
-   **Responsive**: Looks good on different screen sizes.
-   **Type-Specific Visuals**: Colored badges for Pokemon types (Grass, Fire, Water, etc.).

## 📝 Design Decisions

For a deeper dive into how the code is structured and why certain choices were made (like avoiding Maven for this specific submission), please read [ARCHITECTURE.md](./ARCHITECTURE.md).

## 👨‍💻 Credits

-   **Data Source**: [PokeAPI](https://pokeapi.co/)
-   **Icons/Images**: Official Pokemon Sprites via PokeAPI.

Happy Coding! 🎮
