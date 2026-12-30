@echo off
git add .
git commit -m "%*"
if errorlevel 1 exit /b 1
git push