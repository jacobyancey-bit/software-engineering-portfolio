# Milestone One: Code Review Video Presentation & Walkthrough Notes

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** Formal Code Review Walkthrough (Milestone One)  
**Recording Tool:** OBS Studio with VS Code Dual-Pane Presentation  
**Video File:** `code_review_walkthrough.mp4` (Duration: 15:02, 720p HD H.264 / AAC)  
**Evaluation Score:** **97.5 / 100** (Meets Expectations across all categories)  

---

## 1. Executive Summary

As the foundational deliverable for the CS 499 Capstone, this video presentation conducts a comprehensive, structured code review of the three legacy course artifacts selected for enhancement. The review adopts the perspective of a peer-to-manager technical walkthrough, systematically examining the existing baseline functionality, identifying architectural and algorithmic deficiencies, proposing concrete remediation strategies, and mapping each planned enhancement directly to the five SNHU Computer Science Course Outcomes.

> **Comprehensive Walkthrough Script:** A formal presentation cue sheet and walkthrough script detailing dual-pane window staging, demonstration steps, and timestamped speaking tracks is available in [CS499_Comprehensive_Code_Review_Video_Script.md](file:///c:/Users/jacob/source/repos/cs499-eportfolio/code-review/CS499_Comprehensive_Code_Review_Video_Script.md).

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
| **01:46 – 06:10** | **Software Design & Engineering** | **Baseline:** CS 305 / CS 320 Java Contact & REST service (`CRUDController.java`).<br>**Code Analysis:** Tight coupling, mixed responsibilities, missing validation, unhandled exceptions, raw domain responses.<br>**Enhancement Plan:** Migration to Spring Boot MVC architecture, separation into Controller/Service/Model layers, Jakarta Bean Validation (`@Valid`, `@Size`, `@Pattern`), centralized `@ControllerAdvice`, and Mockito unit testing. |
| **06:11 – 10:35** | **Algorithms & Data Structures** | **Baseline:** CS 300 C++ Course Advising System using `std::vector<Course>`.<br>**Code Analysis:** Linear search latency ($O(N)$), repeated prerequisite searches ($O(N \times k)$ to $O(N^2)$), vulnerability to circular prerequisite deadlocks.<br>**Enhancement Plan:** Implementation of a custom dynamic Hash Table using the `djb2` hash algorithm with separate chaining and dynamic resizing ($\alpha > 0.75$); implementation of an adjacency-list Directed Graph with Kahn's Topological Sort algorithm for $O(V+E)$ prerequisite sequencing and cycle detection; high-resolution `std::chrono` benchmarking. |
| **10:36 – 14:15** | **Databases & Security** | **Baseline:** CS 340 Python MongoDB Data Access Object (`crudmodule.py`).<br>**Code Analysis:** Hardcoded connection settings, unconstrained bulk mutation risks, unindexed collection scans ($O(N)$ COLLSCAN).<br>**Enhancement Plan:** Strict fail-fast initialization from environment variables; URL-encoded connection strings; recursive operator whitelisting (`_sanitize_query`) rejecting unauthorized operators ($gt, $ne, $where); compound index optimization (`idx_animal_type_breed`); multi-stage aggregation pipelines; automated test suite with `.explain("executionStats")`. |
| **14:16 – 15:02** | **Conclusion & Outcomes Alignment** | Final synthesis of planned enhancements, review of course outcome targets, and transition to milestone implementation. |

---

## 3. Instructor Feedback & Retrospective Remediation Matrix

Following the submission of the Milestone One code review (Score: **97.5 / 100**), the instructor provided specific technical feedback on areas requiring clarification or expanded implementation. Below is the structured remediation matrix detailing how every point was resolved during subsequent milestones:

| Rubric Category | Instructor Feedback & Observation | Milestone Remediation & Code Implementation |
| :--- | :--- | :--- |
| **Software Design: Existing Functionality** | Video explained `/read` method signature in `CRUDController.java`, but did not establish larger application purpose, data flow, or how `DocData` and `CRUD` use the request. | **Documented Full Data Flow:** Added detailed application context in [CS499_Software_Engineering_Narrative.md](file:///c:/Users/jacob/source/repos/cs499-eportfolio/artifacts/software-engineering/narrative/CS499_Software_Engineering_Narrative.md) tracing client requests through `business_name` parameter parsing, `DocData` report metadata generation, and `CRUD` transaction encapsulation in the CS 305 Artemis Financial system. |
| **Software Design: Enhancements** | The visible `EnhancedCRUDController.java` did not show claimed validation annotations on `@RequestBody Customer` or path variables; recording did not demonstrate exception handler or tests. | **Enforced Declarative Validation & Created Test Suite:** Added `@Valid`, `@NotBlank`, `@Size`, and `@Email` annotations to `Customer.java` and `EnhancedCRUDController.java`. Implemented `handleValidationExceptions` in `GlobalExceptionHandler.java` (HTTP 400). Built automated Mockito test suite [EnhancedCRUDControllerTest.java](file:///c:/Users/jacob/source/repos/cs499-eportfolio/artifacts/software-engineering/enhanced/rest-service-enhanced/src/test/java/com/twk/restservice/enhanced/controller/EnhancedCRUDControllerTest.java). |
| **Algorithms: Enhancements** | Review did not compare custom table with `std::unordered_map`, benchmark the change, or test collision, rehashing, missing-course, and cycle cases. Topological sorting detects cycles but does not eliminate them or guarantee a uniquely optimal schedule. | **Added 3-Way Benchmark & Edge-Case Suite:** Added `runBenchmarkSuite()` in `HashTable.cpp` testing 5,000 records across `std::vector` (0.13170 ms), `std::unordered_map` (0.00110 ms), and `EnhancedHashTable` (0.00030 ms). Added `runEdgeCaseTests()` testing rehashing, safe `nullptr` on missing keys, cycle reporting, and non-uniqueness flags (`isUniqueSchedule == false`). |
| **Databases: Existing Functionality & Analysis** | Video claimed baseline only supported create/read, but displayed `CRUD_Python_Module.py` visibly contained `update` and `delete`. Video claimed `read` returned raw cursor, but it converted cursor to list (`return list(cursor)`). | **Corrected Baseline Claims:** Formally acknowledged in [CS499_Databases_Narrative.md](file:///c:/Users/jacob/source/repos/cs499-eportfolio/artifacts/databases/narrative/CS499_Databases_Narrative.md) that full CRUD existed in baseline, pivoting to the true engineering problem: baseline update/delete lacked bulk operational guardrails, allowed empty query mass deletion, and accepted raw unvalidated query dictionaries. |
| **Databases: Enhancements** *(7.5 / 10)* | Initial initializer still had fallback passwords and attempted unauthenticated fallback connections. URL-encoding credentials does not sanitize MongoDB query documents. Plan needs safer failure behavior, validated query operators, and index tests. | **Engineered Defense-in-Depth:** Completely removed fallback passwords and alternate connection fallbacks; enforced strict fail-fast `ValueError` on missing environment variables. Implemented `_sanitize_query()` whitelisting `$eq`, `$in`, `$regex` and raising `SecurityError` against NoSQL injection. Built `test_database_enhancements.py` executing `.explain("executionStats")` proving `IXSCAN` over `COLLSCAN`. |

---

## 4. Course Outcomes Realization Through the Code Review

- **Outcome 1 (Collaborative Environments):** Modeled professional peer code review protocols, demonstrating how structured architectural evaluations facilitate organizational decision-making, and systematically incorporating peer feedback into subsequent milestones.
- **Outcome 2 (Professional Technical Communications):** Delivered a coherent, professional-quality visual and oral screencast walkthrough tailored for technical managers and engineering peers.
- **Outcome 3 (Algorithmic Principles & Trade-offs):** Articulated the mathematical justification for migrating from linear to hashed data structures and quadratic to linearithmic graph algorithms.
- **Outcome 4 (Innovative Tools & Techniques):** Demonstrated command of modern development tooling, including Spring Boot, C++ STL, PyMongo, OBS Studio, and VS Code.
- **Outcome 5 (Security Mindset):** Proactively diagnosed potential exploits—including NoSQL injection, unhandled cycle deadlocks, and credential exposure—and formulated robust defensive mitigations.
