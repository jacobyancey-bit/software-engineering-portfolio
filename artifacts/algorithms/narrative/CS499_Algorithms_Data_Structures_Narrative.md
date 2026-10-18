# Artifact 2: Algorithms and Data Structures — C++ Course Advising System

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** High-Performance DJB2 Dynamic Hash Table & Kahn's Topological Sort Directed Graph  
**Original Course:** CS 300: Data Structures and Algorithms  
**Enhanced Stack:** C++17, STL, `std::chrono`, Visual Studio 2022  

---

## 1. Artifact Description & Computational Scaling Problems

### A. Origin & Baseline Operation
The artifact enhanced for this milestone is an academic Course Advising System originally developed in CS 300 (Data Structures and Algorithms). The program ingested course catalog data from formatted CSV files, parsed course identifiers, titles, and prerequisite relationships, and presented a console menu enabling academic advisors to search course details and print catalog listings.

### B. Algorithmic Bottlenecks in the Baseline
While functionally operable for tiny classroom datasets, the baseline implementation suffered from significant computational bottlenecks:
- **Linear Search Bottleneck ($O(N)$):** Course records were stored in a basic sequential container (`std::vector<Course>`). Each course search required linear scanning from the beginning of the vector, leading to severe latency degradation as catalog size grew.
- **Repeated Prerequisite Searches ($O(N \times k)$ to $O(N^2)$):** Prerequisite verification required repeatedly scanning the entire vector for every prerequisite course ID ($k$ prerequisites per course), creating quadratic time complexity under nested iterations.
- **Vulnerability to Infinite Deadlocks:** The original system contained no mechanism to identify circular prerequisite dependencies (e.g., Course A requires Course B, which requires Course A), causing infinite loops or stack overflow errors during advising traversal.

---

## 2. Justification for Inclusion in ePortfolio

Including this artifact in my professional ePortfolio provides concrete, quantifiable evidence of my capability to evaluate computational trade-offs, refactor legacy linear data structures, and optimize runtime complexity using foundational computer science principles.

### Key Skills & Abilities Showcased:
- **Algorithmic Efficiency & Complexity Optimization:** Reduced course lookup latency from linear $O(N)$ to constant average-case time $O(1)$, and optimized prerequisite dependency resolution from nested searching $O(N^2)$ to linearithmic graph processing $O(V + E)$.
- **Empirical Validation & Multi-Way Benchmarking:** Designed and integrated an automated benchmark suite (`runBenchmarkSuite()`) that directly measures lookup latency across `std::vector`, my custom DJB2 `EnhancedHashTable`, and standard library `std::unordered_map` using high-resolution timers (`std::chrono`).
- **Dynamic Data Structuring & Load Factor Control:** Replaced static array iteration with a custom separate-chaining Hash Table utilizing dynamic rehashing triggered when the load factor ($\alpha$) exceeds $0.75$.
- **Graph Theory & Cycle Detection:** Modeled prerequisite dependencies as a Directed Acyclic Graph (DAG) using an adjacency-list `CourseGraph` and implemented Kahn's Algorithm for Topological Sorting to detect circular dependencies and sequence academic completion pathways.

---

## 3. Technical Enhancements & Course Feedback Retrospective

> **Category Two: Algorithms and Data Structures Criterion Score: 40 / 40 (A)** (Milestone Three)  
> **Instructor Criterion Feedback:**  
> *"You made a substantial algorithms enhancement to the course advising artifact. `EnhancedHashTable.h` implements a custom DJB2 hash table with separate chaining, load-factor tracking, and dynamic rehashing. `CourseGraph.h` models prerequisites with an adjacency list and uses Kahn's algorithm to produce a recommended sequence, detect cycles, and identify when a schedule is not unique. That is a real change from linear lookup and nested prerequisite searching.*  
> *The verification built into `HashTable.cpp` is helpful. It compares vector lookup, the custom hash table, and `std::unordered_map`, then checks dynamic rehashing, missing-course lookup, cycle detection, and non-unique schedule detection. Those checks ran successfully here. The remaining polish is mostly engineering cleanup: the benchmark variables `res1`, `res2`, and `it` are unused after timing, which caused compiler warnings. Use the values in a small sink or assertion so the benchmark is less vulnerable to compiler optimization and compiles cleanly.*  
> *Security is limited in scope, but your cycle detection does protect the tool from prerequisite loops that could otherwise create bad advising output or unstable traversal behavior. For the final ePortfolio, add a short README command for compiling and running the benchmark so the reviewer does not have to infer the build step."*

In direct response to this feedback, the C++ code, verification suite, and repository structure were refined as detailed below:

### A. Custom Dynamic Hash Table (`EnhancedHashTable.h`)
- **DJB2 Hashing Algorithm:** Replaced linear vector traversal with the `djb2` hash function, known for its excellent uniform bit dispersion and low collision rates on alphanumeric keys (e.g., `"CS300"`, `"MATH240"`):
  $$\text{hash} = ((\text{hash} \ll 5) + \text{hash}) + c$$
- **Separate Chaining Collision Resolution:** Bucket slots utilize linked node chains to gracefully resolve hash collisions without clustering.
- **Dynamic Resizing & Rehashing:** Monitored the load factor $\alpha = \frac{N}{\text{buckets}}$. When $\alpha > 0.75$, the hash table automatically doubles its bucket capacity ($2 \times \text{capacity}$) and rehashes all elements, preserving $O(1)$ average-case performance.

### B. Directed Graph & Topological Sort Semantics (`CourseGraph.h`)
- **Cycle Detection vs. Cycle Elimination:** In academic advising, circular dependencies represent structural curriculum deadlocks (e.g., $CS100 \to CS200 \to CS300 \to CS100$). Rather than arbitrarily pruning courses to force an ordering, Kahn's algorithm explicitly isolates the cycle and sets `hasCycle = true` with a list of deadlocked courses, protecting the tool from unstable traversal behavior or infinite loops.
- **Schedule Non-Uniqueness Evaluation:** When parallel introductory courses have an in-degree of 0 simultaneously, multiple valid academic pathways exist. The algorithm tracks `zeroDegreeQueue.size() > 1` and flags `isUniqueSchedule = false`, acknowledging flexible scheduling rather than claiming an unrealistic single "uniquely optimal" schedule.

### C. Automated Benchmark & Edge-Case Unit Testing Suite (`HashTable.cpp`)
*Instructor Feedback Addressed:* *"The benchmark variables `res1`, `res2`, and `it` are unused after timing, which caused compiler warnings. Use the values in a small sink or assertion so the benchmark is less vulnerable to compiler optimization and compiles cleanly."*
*Remediation Applied:*
1. **Benchmark Result Sink & Assertion Pattern:** In aggressive optimizing compilers (`-O2` / `-O3`), variables that are assigned but never read can trigger `-Wunused-variable` warnings or worse—the compiler's dead-code elimination (DCE) pass may optimize away the entire search routine, distorting microsecond benchmarks. To eliminate this vulnerability, each benchmark lookup result is immediately passed to a validation assertion sink:
   ```cpp
   // Verify result is valid (also prevents unused-variable warnings and compiler DCE)
   assert(res1 != nullptr && res1->courseId == targetId);
   assert(res2 != nullptr && res2->courseId == targetId);
   assert(it != stlMap.end() && it->first == targetId);
   ```
   This guarantees that:
   - The compiler must execute the search in full (eliminating DCE optimization distortion).
   - Lookup correctness is actively verified during the benchmark.
   - All three variables are consumed, compiling with **zero warnings** under MSVC `/W4`, GCC `-Wall`, and Clang.
2. **Automated Unit Verification Suite (`runEdgeCaseTests()`):**
   - **Test A (Collision & Dynamic Rehashing):** Forces collisions in a tiny table (capacity 3) and verifies bucket expansion (`bucketCount() > 3`) when crossing α > 0.75.
   - **Test B (Missing-Course Safety):** Confirms non-crashing, safe `nullptr` returns when searching for non-existent course keys (`search("NON_EXISTENT_999")`).
   - **Test C (Cycle Detection):** Injects a circular loop ($CS100 → CS200 → CS300 → CS100$) and asserts `hasCycle == true` and `cyclicCourses.size() > 0`.
   - **Test D (Schedule Non-Uniqueness):** Evaluates parallel branches and asserts `isUniqueSchedule == false`.

### D. Compile & Run Guide (Remediating 4-1 & 4-2 Feedback)
A turnkey evaluator guide was added as `README.md` and `run_benchmarks.bat` in this directory:

**MSVC (Visual Studio 2022 Developer Command Prompt):**
```
cl /std:c++17 /O2 /EHsc HashTable.cpp /Fe:HashTable.exe && HashTable.exe
```
**GCC / MinGW / Clang:**
```
g++ -std=c++17 -O3 -o HashTable.exe HashTable.cpp && HashTable.exe
```
**Linux / macOS:**
```
g++ -std=c++17 -O3 -o HashTable HashTable.cpp && ./HashTable
```
**Windows Batch Script:** Double-click `run_benchmarks.bat` — automatically selects MSVC or GCC.

---

## 4. Empirical Performance Benchmarks

The automated benchmark suite (`runBenchmarkSuite()`) executed lookup iterations on a synthetic catalog of 5,000 academic course records:

| Implementation | Lookup Complexity | Empirical Lookup Time | Final Load Factor ($\alpha$) | Verification Status |
| :--- | :---: | :---: | :---: | :--- |
| **`std::vector<Course>` (Baseline)** | $O(N)$ Linear | **0.13170 ms** | N/A | Linear Degradation Baseline |
| **Custom `EnhancedHashTable`** | **$O(1)$ avg** | **0.00030 ms** | **0.38300** | **[PASS] 99.77% Latency Reduction** |
| **`std::unordered_map` (STL)** | $O(1)$ avg | 0.00110 ms | STL Managed | [PASS] Standard Library Comparison |
| **`CourseGraph` (Kahn's Sort)** | $O(V + E)$ | Linearithmic | Adjacency List | [PASS] Cycle Deadlock & Uniqueness Tested |

> **Performance Impact:** The custom DJB2 hash table delivered a **99.77% reduction in query latency** compared to the baseline linear search, while outperforming `std::unordered_map` due to specialized bucket allocation and minimal template wrapper overhead.

---

## 5. Alignment with Course Outcomes

### Outcome 1: Collaborative Environments & Constructive Feedback
> *Employ strategies for building collaborative environments that enable diverse audiences to support organizational decision making in the field of computer science.*

- **Realization:** Incorporating instructor feedback regarding graph theory precision (distinguishing cycle detection from elimination) and empirical benchmarking standards demonstrates the ability to refine engineering solutions through peer review.
- **Status:** **Met**.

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

- **Realization:** While security in a course advising tool is naturally bounded in scope, defensive coding was systematically embedded to protect system stability and data integrity:
  - **Prerequisite Loop Isolation & Traversal Stability:** Unhandled circular dependencies create infinite recursion loops, corrupt advising recommendations, or exhaust the call stack. Kahn's algorithm proactively intercepts and reports cycles (`hasCycle = true`), safeguarding the advising engine from unstable traversal behavior and malformed academic degree plans.
  - **Algorithmic Complexity Degradation Defense:** Unbounded hash collisions can be exploited to force worst-case $O(N)$ lookup degradation (algorithmic complexity attack). Implementing dynamic rehashing with load-factor monitoring ($\alpha \le 0.75$) guarantees uniform bucket distribution and prevents performance degradation.
- **Status:** **Met**.

---

## 6. Reflection on the Enhancement Process

### Key Learnings
Enhancing this artifact demonstrated the dramatic real-world consequences of theoretical Big-O complexity. Measuring microsecond timings with `std::chrono` proved that algorithmic design choices directly determine system scalability. The benchmarking also provided valuable insight into C++ memory locality and STL container overhead: while `std::unordered_map` is robust and general-purpose, a specialized, lightweight hash table with inline node structures can achieve superior cache performance for specific domain keys.

### Challenges Encountered & Solutions
- **Challenge: Hash Collision Clustering & Resize Thrashing:**  
  *Issue:* Fixed bucket arrays quickly degenerate into linked list traversals ($O(N)$) as elements accumulate.  
  *Solution:* Implemented dynamic rehashing triggered at $\alpha > 0.75$. Doubling capacity and redistributing entries maintains short chain lengths, preserving true $O(1)$ lookup speeds.
- **Challenge: Distinguishing Cycle Detection from Arbitrary Pruning:**  
  *Issue:* In academic curriculum modeling, circular prerequisites represent logical scheduling deadlocks. An advising system must never silently drop courses to force a topological order.  
  *Solution:* Structured Kahn's algorithm to report cycles explicitly (`hasCycle = true` and `cyclicCourses`), preserving data integrity and empowering human academic advisors to resolve curriculum errors without software crashes.
