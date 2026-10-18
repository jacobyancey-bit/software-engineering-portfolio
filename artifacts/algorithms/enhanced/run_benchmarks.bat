@echo off
REM CS 499 Capstone - Milestone Three: Algorithms & Data Structures
REM Compile and run the benchmark + unit test suite
REM Run this from the artifacts\algorithms\enhanced\ directory

echo =====================================================
echo  CS 499 - C++ Course Advising Benchmark Suite
echo  Compiling HashTable.cpp ...
echo =====================================================

REM Try MSVC first
where cl >nul 2>&1
if %ERRORLEVEL% == 0 (
    echo Using MSVC cl compiler...
    cl /std:c++17 /O2 /EHsc HashTable.cpp /Fe:HashTable.exe
) else (
    REM Fallback to g++ (MinGW or Git Bash)
    where g++ >nul 2>&1
    if %ERRORLEVEL% == 0 (
        echo Using g++ compiler...
        g++ -std=c++17 -O3 -o HashTable.exe HashTable.cpp
    ) else (
        echo ERROR: No C++ compiler found. Install MSVC (Visual Studio 2022) or MinGW g++.
        pause
        exit /b 1
    )
)

echo.
echo Compilation successful. Running benchmark and test suite...
echo =====================================================
HashTable.exe
echo =====================================================
echo Done.
pause
