@echo off
echo ========================================
echo       Starting Pokedex Application
echo ========================================

echo 1. Starting Backend...
start "Pokedex Backend" /MIN java -cp pokedex-backend/out com.pokedex.Main

echo 2. Starting Frontend...
cd pokedex-frontend
start "Pokedex Frontend" npm run dev

echo ========================================
echo Done! App is running.
echo Frontend: http://localhost:5173
echo Backend:  http://localhost:8080
echo ========================================
pause
