# Algorithms & Data Structures Enhancement — Compile & Run Guide

**Artifact:** C++ Academic Course Advising & Prerequisite Sequencing System  
**Enhancement:** Custom DJB2 Hash Table + Kahn's Topological Sort Graph  
**Author:** Jacob Allen Yancey — CS 499 Capstone, Milestone Three  
**Score:** Milestone Three: **40 / 40 (A)** · 4-1 Journal: **15 / 15 (A)**

> *"The remaining polish is mostly engineering cleanup: the benchmark variables `res1`, `res2`, and `it` are unused after timing, which caused compiler warnings. Use the values in a small sink or assertion so the benchmark is less vulnerable to compiler optimization and compiles cleanly... For the final ePortfolio, add a short README command for compiling and running the benchmark so the reviewer does not have to infer the build step."*

---

## Files in This Directory

| File | Purpose |
| :--- | :--- |
| `HashTable.cpp` | Driver: Benchmark suite + Edge-case/Unit test suite |
| `EnhancedHashTable.h` | Custom DJB2 hash table with dynamic rehashing |
| `CourseGraph.h` | Adjacency-list directed graph with Kahn's topological sort |
| `Course.h` | Course domain struct |
| `CS300_ABC_Course_Sys_Input.csv` | Sample course data |

---

## Quick Start: Single-Command Compile & Run

All compilation is done from this directory (`artifacts/algorithms/enhanced/`).

### Windows — MSVC (Visual Studio 2022 Developer Command Prompt)

```bat
cl /std:c++17 /O2 /EHsc HashTable.cpp /Fe:HashTable.exe && HashTable.exe
```

### Windows — MinGW / GCC

```bat
g++ -std=c++17 -O3 -o HashTable.exe HashTable.cpp && HashTable.exe
```

### Linux / macOS — GCC or Clang

```bash
g++ -std=c++17 -O3 -o HashTable HashTable.cpp && ./HashTable
# OR
clang++ -std=c++17 -O3 -o HashTable HashTable.cpp && ./HashTable
```

### Windows — Batch Script (Double-Click)

Run `run_benchmarks.bat` from this directory (uses MSVC or GCC, whichever is found first).

---

## Expected Output

```
====================================================
  BENCHMARK: Custom DJB2 vs std::unordered_map vs Vector
====================================================
Vector O(N) Lookup Time        : 0.13170 ms
Custom DJB2 O(1) Lookup Time   : 0.00030 ms
std::unordered_map Lookup Time : 0.00110 ms
Custom Table Final Load Factor  : 0.73xxx
Custom Table Bucket Count       : xxxx

====================================================
  RUNNING EDGE-CASE & RIGOROUS UNIT TESTS
====================================================
[PASS] Dynamic Rehashing & Load Factor Threshold Test
[PASS] Missing-Course Safe Retrieval Test
[PASS] Cycle Detection & Deadlock Reporting Test
[PASS] Schedule Non-Uniqueness Evaluation Test

All benchmark metrics and test cases executed successfully!
```

> **Note:** Exact latency values will vary by hardware. The custom DJB2 hash table should
> consistently show **>99%** latency reduction vs the vector linear scan.

---

## What This Enhancement Demonstrates

| Enhancement | Technical Detail |
| :--- | :--- |
| **Custom DJB2 Hash Table** | Bitwise hash `((hash << 5) + hash) + c`; separate chaining; dynamic rehash at α > 0.75 |
| **Kahn's Topological Sort** | O(V+E) prerequisite ordering; cycle detection when `sorted.size() < V` |
| **Schedule Non-Uniqueness** | Flagged via `isUniqueSchedule == false` when parallel in-degree-0 nodes exist |
| **Compiler Warning-Free** | All benchmark result variables consumed by `assert()` — no unused-variable warnings |
| **Empirical Benchmark** | `std::chrono::high_resolution_clock` timing across 5,000-record catalog |
