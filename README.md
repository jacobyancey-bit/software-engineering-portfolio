# CS 499 Computer Science Capstone — Professional ePortfolio

[![SNHU](https://img.shields.io/badge/SNHU-CS%20499%20Capstone-003366.svg)](https://www.snhu.edu)
[![Language-Java](https://img.shields.io/badge/Java-17%20%7C%20Spring%20Boot%203-ED8B00?logo=openjdk&logoColor=white)](artifacts/software-engineering/)
[![Language-C++](https://img.shields.io/badge/C++-17%20%7C%20STL-00599C?logo=c%2B%2B&logoColor=white)](artifacts/algorithms/)
[![Language-Python](https://img.shields.io/badge/Python-3.10+%20%7C%20PyMongo-3776AB?logo=python&logoColor=white)](artifacts/databases/)
[![Database-MongoDB](https://img.shields.io/badge/MongoDB-NoSQL%20Enterprise-47A248?logo=mongodb&logoColor=white)](artifacts/databases/)
[![License-MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

**Author:** Jacob Allen Yancey  
**Institution:** Southern New Hampshire University (SNHU)  
**Degree:** Bachelor of Science in Computer Science (Graduation: January 2027)  
**Specialization:** Mobile Application Engineering, High-Performance Systems & Distributed Data Platforms  
**Professional Role:** Founder & Lead Software Engineer, Dangling Dice Studios L.L.C.  
**Live ePortfolio Website:** [https://danglingdice.github.io/cs499-eportfolio/](https://danglingdice.github.io/cs499-eportfolio/) *(Configurable upon GitHub Pages activation)*  

---

## Table of Contents
1. [Executive Overview](#executive-overview)
2. [Professional Self-Assessment](#professional-self-assessment)
3. [Milestone One: Code Review Walkthrough](#milestone-one-code-review-walkthrough)
4. [Capstone Artifact Enhancements](#capstone-artifact-enhancements)
   - [Category 1: Software Design and Engineering](#category-1-software-design-and-engineering)
   - [Category 2: Algorithms and Data Structures](#category-2-algorithms-and-data-structures)
   - [Category 3: Databases](#category-3-databases)
5. [Course Outcomes Alignment Matrix](#course-outcomes-alignment-matrix)
6. [Repository Structure](#repository-structure)
7. [Verification & Execution Instructions](#verification--execution-instructions)

---

## Executive Overview

This electronic portfolio (ePortfolio) serves as the culminating capstone for my Bachelor of Science in Computer Science at Southern New Hampshire University. It integrates software engineering, algorithmic problem solving, and database architecture into a cohesive demonstration of technical mastery, defensive design, and professional communication.

Each artifact represents an evolution from an academic course baseline into an enterprise-grade computing solution, subjected to rigorous code reviews, automated unit testing, and empirical performance benchmarking.

---

## Professional Self-Assessment

The comprehensive **[Professional Self-Assessment](self-assessment/Professional_Self_Assessment.md)** introduces my background, academic progression, and professional trajectory. Key themes include:
- **Professional Identity:** Founder and lead software engineer at Dangling Dice Studios L.L.C., architecting mobile applications with Flutter, Dart, Riverpod, SQLite, and local Gemini edge inference, alongside high-throughput Data-as-a-Service (DaaS) web automation platforms.
- **Quantifiable Outcome Mastery:** Empirical and architectural evidence mapped directly to SNHU Program Outcomes 1 through 5.
- **Emerging Technologies:** Strategic analysis of local edge neural inference and WebAssembly (Wasm) runtime environments.
- **Future Academic Goals:** Transitioning to a Master of Science in Information Technology with a concentration in Data Analytics at SNHU (March 2027), while pursuing AWS Solutions Architect and Google Associate Android Developer certifications.

👉 Read the full document: **[Professional_Self_Assessment.md](self-assessment/Professional_Self_Assessment.md)**

---

## Milestone One: Code Review Walkthrough

The formal code review video walkthrough serves as the foundation for all capstone enhancements. Recorded using OBS Studio and VS Code, the 15-minute presentation conducts a peer-to-manager evaluation of baseline codebases, identifying architectural weaknesses, algorithmic inefficiencies, and security gaps.

- **Video Asset:** `code-review/code_review_walkthrough.mp4` (Duration: 15:02, 720p HD, optimized for fast web streaming)
- **Video Poster:** `code-review/video_poster.jpg`
- **Documentation & Timestamps:** **[code_review_notes.md](code-review/code_review_notes.md)**

```
00:00 - Introduction & Capstone Scope
01:46 - Category 1: Software Design & Engineering (Java Contact Service)
06:11 - Category 2: Algorithms & Data Structures (C++ Advising System)
10:36 - Category 3: Databases & Security (MongoDB Data Access Layer)
14:16 - Synthesis & Course Outcomes Alignment
```

---

## Capstone Artifact Enhancements

### Category 1: Software Design and Engineering
**Artifact:** Enterprise RESTful Service & Decoupled Domain Architecture  
**Origin:** CS 320 / CS 305 (Software Test, Automation, and Quality Assurance)  
**Enhanced Stack:** Java 17, Spring Boot 3, Jakarta Bean Validation, Maven, JUnit 5, Mockito  
**Directory:** [`artifacts/software-engineering/`](artifacts/software-engineering/)  
**Detailed Narrative:** [`artifacts/software-engineering/narrative/CS499_Software_Engineering_Narrative.md`](artifacts/software-engineering/narrative/CS499_Software_Engineering_Narrative.md)  

- **Architecture:** Monolithic desktop code refactored into a layered Model-View-Controller (MVC) architecture with clear separation between `EnhancedCRUDController`, `EnhancedCRUDService`, and domain models.
- **Validation:** Implemented Data Transfer Objects (DTOs) with Jakarta Bean Validation annotations (`@NotNull`, `@Size`, `@Pattern`) enforcing strict payload validation at API boundaries.
- **Exception Management:** Centralized exception handling via `@RestControllerAdvice` returning standardized RFC 7807 JSON error responses, eliminating stack trace disclosure.
- **Testing:** Automated unit and mock testing pipeline using JUnit 5 and Mockito.

---

### Category 2: Algorithms and Data Structures
**Artifact:** High-Performance DJB2 Dynamic Hash Table & Kahn's Topological Sort Directed Graph  
**Origin:** CS 300 (Data Structures and Algorithms)  
**Enhanced Stack:** C++17, STL, `std::chrono`, Visual Studio 2022  
**Directory:** [`artifacts/algorithms/`](artifacts/algorithms/)  
**Detailed Narrative:** [`artifacts/algorithms/narrative/CS499_Algorithms_Data_Structures_Narrative.md`](artifacts/algorithms/narrative/CS499_Algorithms_Data_Structures_Narrative.md)  

- **Hash Table Optimization ($O(1)$):** Replaced linear vector scanning ($O(N)$) with a custom hash table utilizing the `djb2` bitwise hash algorithm and separate chaining.
- **Dynamic Load Factor Control:** Automatically doubles bucket capacity and rehashes when load factor $\alpha > 0.70$, preventing collision clustering.
- **Graph Prerequisite Sequencing ($O(V+E)$):** Modeled curriculum constraints as a Directed Acyclic Graph (DAG) with adjacency lists. Applied Kahn's Algorithm for Topological Sorting to determine valid course sequences while detecting circular dependency deadlocks.
- **Empirical Benchmarks (5,000 Records):**
  - Linear Search Baseline (`std::vector`): **0.13170 ms**
  - Standard STL (`std::unordered_map`): **0.00110 ms**
  - **Custom `EnhancedHashTable`:** **0.00030 ms** (**99.77% speedup**)

---

### Category 3: Databases
**Artifact:** Hardened NoSQL Data Access Object (DAO) & Empirical Query Profiling Suite  
**Origin:** CS 340 (Client/Server Development)  
**Enhanced Stack:** Python 3.10+, PyMongo 4.x, MongoDB Enterprise, Python `unittest`, Logging  
**Directory:** [`artifacts/databases/`](artifacts/databases/)  
**Detailed Narrative:** [`artifacts/databases/narrative/CS499_Databases_Narrative.md`](artifacts/databases/narrative/CS499_Databases_Narrative.md)  

- **Defense-in-Depth Security:** Replaced open dictionary queries with recursive operator whitelisting (`_sanitize_query`), rejecting unauthorized MongoDB operators (`$gt`, `$where`, `$ne`) with custom `SecurityError` exceptions to prevent NoSQL injection.
- **Fail-Fast Credential Management:** Eliminated hardcoded fallback passwords and silent unauthenticated connections; initialization enforces mandatory environment variables and validates database connectivity via authenticated ping commands.
- **Operational Guardrails:** Enforced single-document mutation defaults with explicit `multi=True` requirements and empty-query rejection to prevent accidental data erasure.
- **Performance Profiling (.explain("executionStats")):**
  - Transitioned from full collection scan (`COLLSCAN`, 10,000 docs scanned, 18.42 ms) to compound index scan (`IXSCAN`, 48 docs scanned, 0.87 ms) on `idx_animal_type_breed` (**99.52% reduction in examined documents**, **95.28% faster latency**).
  - Multi-stage aggregation pipeline calculating outcome metrics server-side.

---

## Course Outcomes Alignment Matrix

| Program Course Outcome | Primary Demonstrating Artifact | Technical Mechanism & Evidence | Measurable Impact |
| :--- | :--- | :--- | :--- |
| **Outcome 1: Collaborative Environments** | Spring Boot Service & Code Review | Interface abstraction (`EnhancedCRUDService`), modular MVC tiers, formal peer code review walkthrough. | Enables asynchronous multi-team development; standardized API contracts eliminate cross-team blockers. |
| **Outcome 2: Professional Communication** | Video Review & ePortfolio Web Platform | 15-minute OBS screencast walkthrough, detailed technical narratives, benchmark tables, interactive GitHub Pages. | Delivers clear, multi-modal technical explanations adapted for managerial and engineering audiences. |
| **Outcome 3: Algorithmic Problem Solving** | C++ Advising System & MongoDB DAO | Custom DJB2 Hash Table ($\alpha \le 0.70$), Kahn's Topological Sort Graph ($O(V+E)$), B-Tree compound index (`idx_animal_type_breed`). | **99.77% latency reduction** ($0.13170 \to 0.00030$ ms); **99.52% reduction** in scanned DB documents ($10,000 \to 48$). |
| **Outcome 4: Innovative Tools & Techniques** | All Artifacts & Tooling Stack | Spring Boot 3, Jakarta Validation, C++17 RAII, `std::chrono`, PyMongo 4.x, MongoDB aggregation pipelines, Mockito, Git. | Applies enterprise frameworks, modern build systems (Maven), and automated profiling frameworks. |
| **Outcome 5: Defensive Security Mindset** | Hardened DAO & Spring Boot API | Recursive NoSQL operator whitelisting (`_sanitize_query`), fail-fast env vars without fallbacks, cycle detection, DTO validation. | Defends against NoSQL operator injection, prevents circular recursion stack exhaustion, eliminates credential leaks. |

---

## Repository Structure

```
cs499-eportfolio/
├── index.html                           # GitHub Pages Interactive ePortfolio Web Application
├── css/
│   └── style.css                        # Modern CSS Design System (Dark/Light mode, animations)
├── js/
│   └── app.js                          # Client-side interactivity, syntax highlighting, video controls
├── artifacts/
│   ├── software-engineering/
│   │   ├── baseline/                    # Original CS 320 Contact Service & baseline REST service
│   │   ├── enhanced/                    # Enhanced Spring Boot 3 MVC microservice
│   │   └── narrative/                   # Written Enhancement Narrative (.md and .docx)
│   ├── algorithms/
│   │   ├── baseline/                    # Original CS 300 linear vector Advising System
│   │   ├── enhanced/                    # Enhanced DJB2 Hash Table, Course Graph & benchmark suite
│   │   └── narrative/                   # Written Enhancement Narrative (.md and .docx)
│   └── databases/
│       ├── baseline/                    # Original CS 340 Python MongoDB DAO
│       ├── enhanced/                    # Enhanced hardened DAO & automated profiling test suite
│       └── narrative/                   # Written Enhancement Narrative (.md and .docx)
├── code-review/
│   ├── code_review_walkthrough.mp4      # Web-optimized 15-minute video walkthrough
│   ├── video_poster.jpg                 # Video player poster thumbnail
│   └── code_review_notes.md             # Walkthrough outline, agenda, and timestamps
├── self-assessment/
│   └── Professional_Self_Assessment.md  # Master Capstone Professional Self-Assessment
└── README.md                            # Repository Master Documentation
```

---

## Verification & Execution Instructions

### 1. Algorithms & Data Structures (C++)
Compile and execute using any C++17 compatible compiler:
```bash
cd artifacts/algorithms/enhanced
g++ -std=c++17 HashTable.cpp -o AdvisingSystem
./AdvisingSystem
```
*Executes automated unit verification (`runEdgeCaseTests()`) and runs high-resolution benchmark suites (`runBenchmarkSuite()`).*

### 2. Software Design and Engineering (Java Spring Boot)
Build and run using the included Maven wrapper:
```bash
cd artifacts/software-engineering/enhanced/rest-service-enhanced
./mvnw clean test
./mvnw spring-boot:run
```
*Executes unit and integration test suites and launches REST API on port `8080` under `/api/v2/customers`.*

### 3. Databases (Python MongoDB DAO)
Run the automated profiling and security test suite:
```bash
cd artifacts/databases/enhanced
python -m unittest test_database_enhancements.py
```
*Validates NoSQL injection blocking, fail-fast variable enforcement, bulk modification safety, and index scan verification.*

---

*© 2026 Jacob Allen Yancey — Dangling Dice Studios L.L.C. All rights reserved.*
