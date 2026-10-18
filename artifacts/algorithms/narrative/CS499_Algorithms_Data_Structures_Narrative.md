# Artifact 2: Algorithms and Data Structures — C++ Course Advising System

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** High-Performance DJB2 Dynamic Hash Table & Kahn's Topological Sort Directed Graph  
**Original Course:** CS 300: Data Structures and Algorithms  
**Enhanced Stack:** C++17, STL, `std::chrono`, Visual Studio 2022  

---

## 1. Artifact Description

The artifact enhanced for this milestone is an academic Course Advising System originally developed in CS 300 (Data Structures and Algorithms). The original program ingested course catalog data from formatted CSV files, parsed course identifiers, titles, and prerequisite relationships, and presented a console menu enabling academic advisors to search course details and print catalog listings.

While functionally operable for tiny classroom datasets, the baseline implementation suffered from significant computational bottlenecks:
- **Linear Search Bottleneck ($O(N)$):** Course records were stored in a basic sequential container (`std::vector<Course>`). Each course search required linear scanning from the beginning of the vector, leading to severe latency degradation as catalog size grew.
- **Nested Iteration for Prerequisites ($O(N^2)$):** Prerequisite verification required repeatedly searching the entire vector for every prerequisite course ID, resulting in quadratic time complexity.
- **Vulnerability to Infinite Deadlocks:** The original system contained no mechanism to identify circular prerequisite dependencies (e.g., Course A requires Course B, which requires Course A), causing infinite loops or stack overflow errors during advising traversal.

---

## 2. Justification for Inclusion in ePortfolio

Including this artifact in my professional ePortfolio provides concrete, quantifiable evidence of my capability to evaluate computational trade-offs, refactor legacy linear data structures, and optimize runtime complexity using foundational computer science principles.

### Key Skills & Abilities Showcased:
- **Algorithmic Efficiency & Complexity Optimization:** Reduced course lookup latency from linear $O(N)$ to constant average-case time $O(1)$, and optimized prerequisite dependency resolution from nested searching $O(N^2)$ to linearithmic graph processing $O(V + E)$.
- **Empirical Validation & Benchmarking:** Designed and integrated an automated benchmark suite (`runBenchmarkSuite()`) that directly measures lookup latency across `std::vector`, my custom DJB2 `EnhancedHashTable`, and `std::unordered_map` using high-resolution timers (`std::chrono`).
- **Dynamic Data Structuring & Load Factor Control:** Replaced static array iteration with a custom separate-chaining Hash Table utilizing dynamic rehashing triggered when the load factor ($\alpha$) exceeds $0.70$.
- **Graph Theory & Cycle Detection:** Modeled prerequisite dependencies as a Directed Acyclic Graph (DAG) using an adjacency-list `CourseGraph` and implemented Kahn's Algorithm for Topological Sorting to detect circular dependencies and sequence academic completion pathways.

---

## 3. Technical Enhancements Executed

### A. Custom Dynamic Hash Table (`EnhancedHashTable.h`)
- **DJB2 Hashing Algorithm:** Replaced linear vector traversal with the `djb2` hash function, known for its excellent uniform bit dispersion and low collision rates on alphanumeric keys (e.g., `"CS300"`, `"MATH240"`):
  $$\text{hash} = ((\text{hash} \ll 5) + \text{hash}) + c$$
- **Separate Chaining Collision Resolution:** Bucket slots utilize linked node chains to gracefully resolve hash collisions without clustering.
- **Dynamic Resizing & Rehashing:** Monitored the load factor $\alpha = \frac{N}{\text{buckets}}$. When $\alpha > 0.70$, the hash table automatically doubles its bucket capacity ($2 \times \text{capacity}$) and rehashes all elements, preserving $O(1)$ average-case performance.

### B. Directed Graph & Kahn's Topological Sort (`CourseGraph.h`)
- **Adjacency-List Representation:** Modeled courses as graph vertices ($V$) and prerequisites as directed edges ($E$).
- **Kahn's Algorithm for Topological Sorting:** Computed vertex in-degrees (number of prerequisites required). Courses with in-degree $0$ are enqueued and processed iteratively, decrementing in-degrees of dependent courses.
- **Cycle Detection:** If the number of processed courses is less than $|V|$, a circular dependency exists. The system identifies deadlocked cycles without crashing, alerting advisors to invalid curriculum designs.
- **Schedule Non-Uniqueness Evaluation:** Explicitly determines whether parallel prerequisite branches yield multiple valid completion sequences (`isUniqueSchedule == false`) rather than falsely asserting a single deterministic pathway.

### C. Automated Unit Testing & Edge-Case Verification (`HashTable.cpp`)
Implemented `runEdgeCaseTests()` verifying four critical operational scenarios:
1. **Test A (Collision & Dynamic Rehashing):** Confirms bucket expansion (`bucketCount() > 3`) when crossing the $\alpha = 0.70$ threshold.
2. **Test B (Missing-Course Safety):** Confirms non-crashing, safe `nullptr` returns for invalid course queries (`search("NON_EXISTENT_999")`).
3. **Test C (Cycle Detection):** Confirms circular dependency loops (e.g., $CS100 \to CS200 \to CS300 \to CS100$) are caught and flagged via `hasCycle == true`.
4. **Test D (Schedule Uniqueness):** Confirms detection of multiple valid topological sorts when independent courses can be taken concurrently.

---

## 4. Empirical Performance Benchmarks

The automated benchmark suite (`runBenchmarkSuite()`) executed 1,000 lookup iterations on a synthetic dataset of 5,000 academic course records:

| Implementation | Lookup Complexity | Empirical Lookup Time | Final Load Factor ($\alpha$) | Verification Status |
| :--- | :---: | :---: | :---: | :--- |
| **`std::vector<Course>` (Baseline)** | $O(N)$ | **0.13170 ms** | N/A | Linear Degradation Baseline |
| **Custom `EnhancedHashTable`** | **$O(1)$ avg** | **0.00030 ms** | **0.38300** | **[PASS] 99.77% Latency Reduction** |
| **`std::unordered_map` (STL)** | $O(1)$ avg | 0.00110 ms | Standard STL | [PASS] Standard Library Comparison |
| **`CourseGraph` (Kahn's Sort)** | $O(V + E)$ | N/A | Adjacency List | [PASS] Cycle Deadlock Resilient |

> **Performance Impact:** The custom DJB2 hash table delivered a **99.77% reduction in query latency** compared to the baseline linear search, while outperforming `std::unordered_map` due to specialized bucket allocation and minimal template wrapper overhead.

---

## 5. Alignment with Course Outcomes

### Outcome 3: Algorithmic Principles & Complexity Trade-offs
> *Design and evaluate computing solutions that solve a given problem using algorithmic principles and computer science practices and standards appropriate to its solution, while managing the trade-offs involved in design choices.*

- **Realization:** Transitioned from linear searching ($O(N)$) to constant-time hashing ($O(1)$) and quadratic prerequisite loops ($O(N^2)$) to topological graph sorting ($O(V+E)$). Evaluated memory footprint trade-offs: separate chaining requires additional pointer storage, but prevents performance degradation under high loads.
- **Status:** **Met**.

### Outcome 4: Innovative Techniques, Skills, and Tools
> *Demonstrate an ability to use well-founded and innovative techniques, skills, and tools in computing practices for the purpose of implementing computer solutions that deliver value and accomplish industry-specific goals.*

- **Realization:** Implemented industry-standard bitwise hash distribution (`djb2`), dynamic memory management using C++ RAII principles, high-precision timing via `<chrono>`, and Kahn's graph algorithm within Visual Studio 2022.
- **Status:** **Met**.

### Outcome 5: Security Mindset & Defensive Coding
> *Develop a security mindset that anticipates adversarial exploits in software architecture and designs to expose potential vulnerabilities, mitigate design flaws, and ensure privacy and enhanced security of data and resources.*

- **Realization:** Addressed structural Denial-of-Service and stack exhaustion risks by implementing topological cycle detection. Unhandled circular dependencies create infinite recursion deadlocks; Kahn's algorithm isolates cycles defensively. Load factor thresholds prevent algorithmic complexity degradation attacks from hash collision clustering.
- **Status:** **Met**.

---

## 6. Reflection on the Enhancement Process

### Key Learnings
Enhancing this artifact demonstrated the dramatic real-world consequences of theoretical Big-O complexity. Measuring microsecond timings with `std::chrono` proved that algorithmic design choices directly determine system scalability. The benchmarking also provided valuable insight into C++ memory locality and STL container overhead: while `std::unordered_map` is robust and general-purpose, a specialized, lightweight hash table with inline node structures can achieve superior cache performance for specific domain keys.

### Challenges Encountered & Solutions
- **Challenge: Hash Collision Clustering & Resize Thrashing:**  
  *Issue:* Fixed bucket arrays quickly degenerate into linked list traversals ($O(N)$) as elements accumulate.  
  *Solution:* Implemented dynamic rehashing triggered at $\alpha > 0.70$. Doubling capacity and redistributing entries maintains short chain lengths (average chain length $< 1.5$), preserving true $O(1)$ lookup speeds.
- **Challenge: Distinguishing Cycle Detection from Arbitrary Pruning:**  
  *Issue:* In academic curriculum modeling, circular prerequisites represent logical scheduling deadlocks. An advising system must never silently drop courses to force a topological order.  
  *Solution:* Structured Kahn's algorithm to report cycles explicitly (`hasCycle = true` and `cyclicCourses`), preserving data integrity and empowering human academic advisors to resolve curriculum errors without software crashes.
