# Software Engineering Portfolio

Static portfolio site and source code covering three backend and systems engineering projects across **Java 17 / Spring Boot 3**, **C++17**, and **Python / MongoDB**.

- Live site: [https://jacobyancey-bit.github.io/software-engineering-portfolio/](https://jacobyancey-bit.github.io/software-engineering-portfolio/)
- Author: Jacob, [Dangling Dice Studios](https://dangling-dice-studios.com)

---

## Included Projects

### 1. Java 17 & Spring Boot 3 REST Service (`artifacts/software-engineering/`)
Refactored a standalone Java contact service into a layered Spring Boot 3 REST API with interface abstractions, DTO validation (`jakarta.validation`), and JUnit/Mockito test coverage.

```bash
cd artifacts/software-engineering/enhanced/rest-service-enhanced
./mvnw clean test
./mvnw spring-boot:run
```

### 2. C++17 Hash Table & Topological Course Graph (`artifacts/algorithms/`)
Replaced linear vector lookups with a custom DJB2 hash table (load factor <= 0.70) and Kahn's topological sort (`O(V + E)`) with cycle detection and `std::chrono` benchmarks.

```bash
cd artifacts/algorithms/enhanced
g++ -std=c++17 HashTable.cpp -o AdvisingSystem
./AdvisingSystem
```

### 3. Hardened Python / MongoDB Data Access Layer (`artifacts/databases/`)
Added recursive NoSQL operator whitelisting (`_sanitize_query`), fail-fast environment configuration, compound B-Tree indexing, and automated profiling tests via `unittest`.

```bash
cd artifacts/databases/enhanced
python -m unittest test_database_enhancements.py
```

---

## Repository Layout

```
software-engineering-portfolio/
├── index.html                           # Static portfolio web page
├── css/ & js/                           # Styles and client interactivity
├── artifacts/
│   ├── software-engineering/            # Java 17 / Spring Boot 3 REST service
│   ├── algorithms/                      # C++17 hash table, graph & benchmarks
│   └── databases/                       # Python / MongoDB DAO & security tests
├── code-review/                         # Code review walkthrough notes and media
└── README.md
```
