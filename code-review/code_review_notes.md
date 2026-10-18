# Milestone One: Code Review Video Presentation & Walkthrough Notes

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** Formal Code Review Walkthrough (Milestone One)  
**Recording Tool:** OBS Studio with VS Code Dual-Pane Presentation  
**Video File:** `code_review_walkthrough.mp4` (Duration: 15:02, 720p HD H.264 / AAC)  

---

## 1. Executive Summary

As the foundational deliverable for the CS 499 Capstone, this video presentation conducts a comprehensive, structured code review of the three legacy course artifacts selected for enhancement. The review adopts the perspective of a peer-to-manager technical walkthrough, systematically examining the existing baseline functionality, identifying architectural and algorithmic deficiencies, proposing concrete remediation strategies, and mapping each planned enhancement directly to the five SNHU Computer Science Course Outcomes.

---

## 2. Walkthrough Structure & Agenda

The code review is organized into four distinct segments following the project checklist and rubric guidelines:

```mermaid
graph TD
    A[1. Introduction & Capstone Scope] --> B[2. Software Design & Engineering: Contact Service]
    B --> C[3. Algorithms & Data Structures: Advising System]
    C --> D[4. Databases & Security: Animal Shelter DAO]
    D --> E[5. Synthesis & Course Outcomes Mapping]
```

### Video Timestamp Breakdown

| Timestamp | Segment Title | Focus & Discussion Points |
| :---: | :--- | :--- |
| **00:00 – 01:45** | **Introduction & Overview** | Introduction of Jacob Yancey; capstone goals; overview of the three candidate artifacts and their academic origins (CS 320, CS 300, CS 340). |
| **01:46 – 06:10** | **Software Design & Engineering** | **Baseline:** Monolithic CS 320 Java Contact Service using in-memory `HashMap`/`ArrayList`.<br>**Code Analysis:** Tight coupling, lack of abstraction layers, generic inline exception handling, lack of web API contracts.<br>**Enhancement Plan:** Migration to Spring Boot MVC architecture, separation into Controller/Service/Model layers, Jakarta Bean Validation (`@NotNull`, `@Size`), centralized `@ControllerAdvice`, and Mockito unit testing. |
| **06:11 – 10:35** | **Algorithms & Data Structures** | **Baseline:** CS 300 C++ Course Advising System using `std::vector<Course>`.<br>**Code Analysis:** Linear search latency ($O(N)$), quadratic prerequisite traversal ($O(N^2)$), vulnerability to circular prerequisite deadlocks.<br>**Enhancement Plan:** Implementation of a custom dynamic Hash Table using the `djb2` hash algorithm with separate chaining and dynamic resizing ($\alpha > 0.70$); implementation of an adjacency-list Directed Graph with Kahn's Topological Sort algorithm for $O(V+E)$ prerequisite sequencing and cycle detection; high-resolution `std::chrono` benchmarking. |
| **10:36 – 14:15** | **Databases & Security** | **Baseline:** CS 340 Python MongoDB Data Access Object (`crudmodule.py`).<br>**Code Analysis:** Hardcoded credentials and silent fallback to unauthenticated connections; raw dictionary queries vulnerable to NoSQL operator injection; unindexed collection scans ($O(N)$ COLLSCAN).<br>**Enhancement Plan:** Strict fail-fast initialization from environment variables; URL-encoded connection strings; recursive operator whitelisting (`_sanitize_query`) rejecting unauthorized operators ($gt, $ne, $where); compound index optimization (`idx_animal_type_breed`); multi-stage aggregation pipelines; automated test suite with `.explain("executionStats")`. |
| **14:16 – 15:02** | **Conclusion & Outcomes Alignment** | Final synthesis of planned enhancements, review of course outcome targets, and transition to milestone implementation. |

---

## 3. Code Review Checklist & Findings

### Category 1: Software Design and Engineering (Java Contact Service)
- [x] **Structure & Modularity:** Legacy implementation lacked service interfaces and decoupled layers. Refactored into standard Spring Boot MVC.
- [x] **Error Handling:** Replaced console error logging with `@RestControllerAdvice` emitting RFC 7807 compliant JSON error structures.
- [x] **Input Validation:** Enforced DTO boundary validation using Jakarta Bean Validation annotations.
- [x] **Testability:** Introduced Inversion of Control (IoC) to enable Mockito mock testing.

### Category 2: Algorithms and Data Structures (C++ Course Advising System)
- [x] **Time Complexity:** Search complexity optimized from $O(N)$ linear scan to $O(1)$ average-case hash table lookup.
- [x] **Data Structures:** Replaced sequential vector with custom `EnhancedHashTable` (djb2 hash function, separate chaining) and `CourseGraph` (adjacency list).
- [x] **Defensive Algorithms:** Implemented Kahn's algorithm with vertex in-degree tracking to isolate circular dependency deadlocks without crashing.
- [x] **Empirical Metrics:** Validated performance using automated `std::chrono` benchmarking.

### Category 3: Databases (Python MongoDB DAO)
- [x] **Credential Security:** Eliminated hardcoded passwords and silent unauthenticated fallbacks in favor of mandatory environment variables.
- [x] **NoSQL Injection Prevention:** Implemented recursive operator whitelisting (`_sanitize_query`) permitting only approved operators (`$eq`, `$in`, `$regex`).
- [x] **Bulk Mutation Guardrails:** Required explicit `multi=True` flags for multi-document operations and rejected empty query filters.
- [x] **Query Optimization:** Implemented compound indexing (`animal_type` + `breed`) and verified shift from `COLLSCAN` to `IXSCAN` via execution stats.

---

## 4. Course Outcomes Realization Through the Code Review

- **Outcome 1 (Collaborative Environments):** Modeled professional peer code review protocols, demonstrating how structured architectural evaluations facilitate organizational decision-making.
- **Outcome 2 (Professional Technical Communications):** Delivered a coherent, professional-quality visual and oral screencast walkthrough tailored for technical managers and engineering peers.
- **Outcome 3 (Algorithmic Principles & Trade-offs):** Articulated the mathematical justification for migrating from linear to hashed data structures and quadratic to linearithmic graph algorithms.
- **Outcome 4 (Innovative Tools & Techniques):** Demonstrated command of modern development tooling, including Spring Boot, C++ STL, PyMongo, OBS Studio, and VS Code.
- **Outcome 5 (Security Mindset):** Proactively diagnosed potential exploits—including NoSQL injection, unhandled cycle deadlocks, and credential exposure—and formulated robust defensive mitigations.
