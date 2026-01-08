# 🏗️ Technical Architecture & Design Document

This document outlines the architectural decisions, code structure, and performance considerations for the Pokedex application.

## 🎯 Design Philosophy

The core philosophy for this submission was **"Simplicity & Robustness"**.
-   **Backend**: Instead of using a heavyweight framework like Spring Boot (which requires Maven/Gradle validation), I chose a **Zero-Dependency** approach using core Java libraries. This proves a strong understanding of HTTP, Threads, and Streams without relying on "Magic" annotations.
-   **Frontend**: React was chosen for its component-based architecture, allowing for a modular and maintainable UI layer.

---

## 🔌 Backend Architecture (Java)

### Layered Structure
The backend follows a strict separation of concerns:

1.  **`Main.java`**: The entry point. It sets up the HTTP Server and routes.
2.  **`api` Package (`PokemonHandler`)**: The **Controller** layer. It handles incoming HTTP requests, validates input, handles CORS (Cross-Origin Resource Sharing), and properly formats HTTP responses.
3.  **`service` Package (`PokemonService`)**: The **Business Logic** layer. It orchestrates the checking of the cache vs. fetching from the external API.
4.  **`util` Package**:
    -   `Cache.java`: A custom thread-safe caching solution.
    -   `JsonParser.java`: A lightweight utility to parse JSON without adding 3rd party libraries like Jackson or Gson.

### Performance & Caching
To meet the specific requirement of "Speedier result for repeating queries":
-   **Implementation**: A `ConcurrentHashMap` stores the JSON responses keye by Pokemon name.
-   **Expiry**: A wrapper class stores the `timestamp` of insertion. On retrieval, if the entry is older than 5 minutes (TTL), it is invalidated and re-fetched.
-   **Memory Safety**: A simple max-entry limit prevents the server from running out of memory.

---

## 💻 Frontend Architecture (React)

### Component Hierarchy
The UI is broken down into small, reusable pieces:
-   **`App.jsx`**: The main container managing state (`loading`, `data`, `error`).
-   **`SearchBar.jsx`**: A controlled form component for user input.
-   **`PokemonCard.jsx`**: A pure presentational component that renders the data.

### Styling Strategy
-   **CSS Variables**: Used for consistent theming (colors, fonts).
-   **Animations**: CSS Keyframes (`fadeIn`, `pulse`) are used to make the application feel "alive" without the performance cost of JavaScript animation libraries.

---

## 🧪 Extensibility

The code is designed to be easily extended:
-   **Adding new endpoints**: Simply create a new `HttpHandler` in the `api` package and register it in `Main.java`.
-   **Changing the Data Source**: The `PokemonService` encapsulates the API logic. You could swap PokeAPI for another provider without touching the Controller or UI.
-   **Better Parser**: If Maven/Gradle becomes available, `JsonParser` can be replaced with `Jackson` in one single file.

## ⚠️ Known Limitations
-   **JSON Parsing**: The custom regex parser is optimized for the specific PokeAPI structure. It is not a fully strictly compliant JSON parser, but acts as a highly efficient extractor for this specific use case.
