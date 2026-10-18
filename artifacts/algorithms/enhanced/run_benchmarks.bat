@echo off
REM CS 499 Capstone - Milestone Three: Algorithms & Data Structures
REM Compile and run the benchmark + unit test suite
REM Run this from the artifacts\algorithms\enhanced\ directory

echo =====================================================
echo  CS 499 - C++ Course Advising Benchmark Suite
echo  Compiling HashTable.cpp ...
echo =====================================================

REM Check if cl is already in PATH
where cl >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    REM Try auto-loading MSVC from Visual Studio 2022
    if exist "C:\Program Files\Microsoft Visual Studio\2022\Community\VC\Auxiliary\Build\vcvars64.bat" (
        call "C:\Program Files\Microsoft Visual Studio\2022\Community\VC\Auxiliary\Build\vcvars64.bat" >nul 2>&1
    ) else if exist "C:\Program Files\Microsoft Visual Studio\2022\Professional\VC\Auxiliary\Build\vcvars64.bat" (
        call "C:\Program Files\Microsoft Visual Studio\2022\Professional\VC\Auxiliary\Build\vcvars64.bat" >nul 2>&1
    ) else if exist "C:\Program Files\Microsoft Visual Studio\2022\Enterprise\VC\Auxiliary\Build\vcvars64.bat" (
        call "C:\Program Files\Microsoft Visual Studio\2022\Enterprise\VC\Auxiliary\Build\vcvars64.bat" >nul 2>&1
    )
)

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
        echo ERROR: No C++ compiler found.
        echo Please run this from a Visual Studio 2022 Developer Command Prompt or install MinGW g++.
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
