Write-Host "========================================" -ForegroundColor Cyan
Write-Host "       Starting Pokedex Application     " -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

Write-Host "1. Starting Backend..." -ForegroundColor Yellow
Start-Process java -ArgumentList "-cp pokedex-backend/out com.pokedex.Main" -WindowStyle Minimized

Write-Host "2. Starting Frontend..." -ForegroundColor Yellow
Set-Location pokedex-frontend
Start-Process npm -ArgumentList "run dev"

Write-Host "========================================" -ForegroundColor Green
Write-Host "Done! App is running." -ForegroundColor Green
Write-Host "Frontend: http://localhost:5173"
Write-Host "Backend:  http://localhost:8080"
Write-Host "========================================" -ForegroundColor Green
