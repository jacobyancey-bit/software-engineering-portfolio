# CS 499 Capstone: Comprehensive Code Review & Enhancement Walkthrough Video Script

**Presenter:** Jacob Allen Yancey  
**Degree:** Bachelor of Science in Computer Science, Southern New Hampshire University  
**Target Video Duration:** 16:30 – 18:00 minutes (Minimum 15:00 minutes guaranteed at a steady 130–140 words per minute)  
**Recording Setup:** OBS Studio with 1080p canvas, split-screen code comparisons in VS Code (Baseline on Left, Enhanced on Right), Windows Terminal on lower third, and browser tab displaying the live ePortfolio GitHub Pages.

---

## Recording Checklist & Desktop Staging

Before pressing Record in OBS Studio, prepare your desktop:

1. **Left Half of Screen (VS Code Window 1 - Baselines):**
   - Tab 1: `artifacts/software-engineering/baseline/CRUDController.java`
   - Tab 2: `artifacts/algorithms/baseline/HashTable_Original.cpp`
   - Tab 3: `artifacts/databases/baseline/CRUD_Python_Module_baseline.py`
2. **Right Half of Screen (VS Code Window 2 - Enhanced):**
   - Tab 1: `artifacts/software-engineering/enhanced/rest-service-enhanced/src/main/java/com/twk/restservice/enhanced/controller/EnhancedCRUDController.java`
   - Tab 2: `artifacts/software-engineering/enhanced/rest-service-enhanced/src/main/java/com/twk/restservice/enhanced/model/Customer.java`
   - Tab 3: `artifacts/software-engineering/enhanced/rest-service-enhanced/src/main/java/com/twk/restservice/enhanced/service/EnhancedCRUDServiceImpl.java`
   - Tab 4: `artifacts/software-engineering/enhanced/rest-service-enhanced/src/main/java/com/twk/restservice/enhanced/exception/GlobalExceptionHandler.java`
   - Tab 5: `artifacts/algorithms/enhanced/EnhancedHashTable.h`
   - Tab 6: `artifacts/algorithms/enhanced/CourseGraph.h`
   - Tab 7: `artifacts/algorithms/enhanced/HashTable.cpp`
   - Tab 8: `artifacts/algorithms/enhanced/README.md`
   - Tab 9: `artifacts/databases/enhanced/Enhanced_CRUD_Python_Module.py`
   - Tab 10: `artifacts/databases/enhanced/test_database_enhancements.py`
3. **Integrated Terminal Tabs (ready to run):**
   - Terminal 1 (Java): `cd artifacts\software-engineering\enhanced\rest-service-enhanced`
   - Terminal 2 (C++): `cd artifacts\algorithms\enhanced`
   - Terminal 3 (Python): `cd artifacts\databases\enhanced`
4. **Browser Window (Background / Ready to Switch):**
   - Live ePortfolio: `index.html` (Local or GitHub Pages link)

---

# Video Script & Action Walkthrough

---

## Segment 1: Introduction, Professional Context & Agenda
**Timestamp:** 00:00 – 02:00 (Target: ~2 minutes / ~270 words)

### Visual / Physical Actions:
- **[00:00] [CAMERA ON PRESENTER / TITLE SLIDE]**: Camera focused on you or full-screen display of your ePortfolio homepage (`index.html`) showing: *"Jacob Allen Yancey — CS 499 Computer Science Capstone ePortfolio"*.
- **[00:45] [SWITCH SCREEN TO VS CODE DUAL-PANE VIEW]**: Reveal the split-screen setup with file explorer visible showing the three artifact categories: `software-engineering`, `algorithms`, and `databases`.

### Spoken Script:
> "Hello everyone. My name is Jacob Allen Yancey, and welcome to my formal code review and comprehensive enhancement walkthrough for the CS 499 Computer Science Capstone at Southern New Hampshire University. 
> 
> As the founder and lead software engineer at Dangling Dice Studios L.L.C., my professional focus centers on high-performance mobile application architecture, systems programming, and secure, distributed data platforms. Over the course of my academic career and my capstone journey, I have selected three foundational artifacts from prior coursework representing three core domains of computer science:
> 
> 1. First, **Software Design and Engineering**, drawn from CS 305 and CS 320: Artemis Financial’s RESTful compliance microservice.
> 2. Second, **Algorithms and Data Structures**, originating in CS 300: a C++ Academic Course Advising and Prerequisite Sequencing System.
> 3. Third, **Databases and Defensive Security**, developed in CS 340: an Austin Animal Center NoSQL Data Access Object interfacing with MongoDB.
> 
> The purpose of today’s video review is twofold. First, I will conduct an honest, rigorous retrospective of each baseline artifact—explicitly clarifying baseline behaviors, tracing end-to-end data flows, and confronting the architectural vulnerabilities identified in peer reviews. Second, I will walk you directly through the enhanced codebases, demonstrating how each system was refactored into production-grade software backed by automated unit tests, empirical benchmarks, and defensive security controls. 
> 
> Throughout this walkthrough, I will explicitly demonstrate how each enhancement aligns with all five SNHU Computer Science Course Outcomes. Let's begin with Category One: Software Design and Engineering."

---

## Segment 2: Category One — Software Design and Engineering
**Timestamp:** 02:00 – 06:45 (Target: ~4 minutes 45 seconds / ~660 words)

### Visual / Physical Actions:
- **[02:00] [SPLIT SCREEN FOCUS]**:
  - **Left Pane:** Open `CRUDController.java` (Baseline).
  - **Right Pane:** Open `EnhancedCRUDController.java` (Enhanced).
- **[02:40] [MOUSE HIGHLIGHT ON LEFT PANE]**:
  - Highlight lines 25–40 in `CRUDController.java` showing `@RequestMapping("/read")`, the `business_name` parameter, the direct instantiation `new DocData()`, and `new CRUD()`.
- **[03:45] [SWITCH RIGHT PANE]**:
  - Open `Customer.java`. Highlight lines 14–27 showing `@NotBlank`, `@Size`, `@Email`, and Jackson annotations `@JsonProperty(access = Access.READ_ONLY)`.
- **[04:30] [SWITCH RIGHT PANE]**:
  - Open `EnhancedCRUDServiceImpl.java`. Highlight lines 45–55 showing the defensive null/blank ID guard throwing `IllegalArgumentException` and duplicate checking throwing `DuplicateResourceException`.
- **[05:15] [SWITCH RIGHT PANE]**:
  - Open `GlobalExceptionHandler.java`. Highlight `@ExceptionHandler` methods for `ResourceNotFoundException` (404), `DuplicateResourceException` (409), `MethodArgumentNotValidException` (400), and `HttpMessageNotReadableException` (400).
- **[05:50] [SWITCH TO TERMINAL TAB 1]**:
  - Clear terminal.
  - Run command: `.\mvnw.cmd test`
  - Allow the build to run on screen, showing all 23 tests pass with `BUILD SUCCESS`.

### Spoken Script:
> "Looking at the left side of my screen, we have the baseline artifact from CS 305 and CS 320: Artemis Financial’s `CRUDController.java`. 
> 
> To establish the larger application's context and business data flow: Artemis Financial was contracted to generate and retrieve compliance and financial reporting records for client businesses. In this baseline architecture, an external client issues an HTTP `GET` request to the `/read` endpoint, passing a query string parameter named `business_name`. 
> 
> Notice what happens inside this single method on lines 25 through 38. The controller directly accepts a raw, unvalidated string. It immediately instantiates a `DocData` object—which internally generates an arbitrary transaction sequence number and timestamp—and then passes that raw string directly into a concrete `CRUD` object using `new`. The `CRUD` class acts simultaneously as data storage, query processor, and HTTP response serialization entity. 
> 
> As an enterprise architectural pattern, this baseline suffered from four critical vulnerabilities:
> - First, **extreme tight coupling**: the presentation layer directly instantiated its domain and persistence models, making isolated unit testing completely impossible.
> - Second, **zero perimeter validation**: parameter strings were accepted raw with no type safety, length boundaries, or format verification.
> - Third, **unhandled exceptions**: any unexpected runtime failure exposed default servlet stack traces, disclosing internal JVM paths to potential attackers.
> - Fourth, **state mutation risks**: there were no guards against duplicate keys or missing IDs.
> 
> Now, let’s look at the right side of the screen at the enhanced architecture. I decomposed this monolith into a production-grade Spring Boot 3 MVC microservice following strict separation of concerns.
> 
> In `Customer.java`, notice that our domain entity is isolated and fortified with declarative Jakarta Bean Validation annotations. The `id` is restricted to non-blank alphanumeric strings up to 10 characters; the `name` is constrained between 2 and 50 characters; and the `email` must strictly conform to an RFC email pattern. Notice also on line 26 that `createdAt` is decorated with `@JsonProperty(access = Access.READ_ONLY)` and `@JsonFormat`. This ensures timestamps are strictly server-managed, preventing clients from tampering with creation metadata during deserialization.
> 
> In `EnhancedCRUDServiceImpl.java`, state is maintained in a thread-safe `ConcurrentHashMap`. Notice lines 48 through 55: in direct response to instructor feedback, I implemented a defensive null and blank ID guard before calling the hash map. If an ID is null or blank, it immediately throws `IllegalArgumentException`. If the customer ID already exists during creation, it throws `DuplicateResourceException`. And across read, update, and delete routines, missing records throw `ResourceNotFoundException`.
> 
> All of these domain exceptions route through `GlobalExceptionHandler.java` on the right. Using `@RestControllerAdvice`, validation failures and malformed JSON payloads automatically return HTTP 400 Bad Request with field-level error maps; missing resources return HTTP 404 Not Found; and duplicate creation attempts return HTTP 409 Conflict—completely eliminating internal stack trace leakage.
> 
> Let's see this in action. In the terminal below, I’ll execute `./mvnw.cmd test`...
> 
> As you can see on screen: 23 tests run, 0 failures, 0 errors, with `BUILD SUCCESS` in under 5 seconds. This includes 12 MockMvc controller integration tests exercising valid inputs, missing IDs, duplicate IDs, and invalid email/name payloads, alongside 9 JUnit 5 service unit tests and the Spring context load test.
> 
> This enhancement directly satisfies **Course Outcome 1** by incorporating peer and milestone feedback, **Course Outcome 4** by employing modern Spring Boot and Mockito tooling, and **Course Outcome 5** by implementing defensive boundary validation."

---

## Segment 3: Category Two — Algorithms and Data Structures
**Timestamp:** 06:45 – 11:30 (Target: ~4 minutes 45 seconds / ~660 words)

### Visual / Physical Actions:
- **[06:45] [SPLIT SCREEN FOCUS]**:
  - **Left Pane:** Open `HashTable_Original.cpp` (Baseline).
  - **Right Pane:** Open `EnhancedHashTable.h` (Enhanced).
- **[07:15] [MOUSE HIGHLIGHT ON LEFT PANE]**:
  - Highlight the `std::vector<Course>` container and linear for-loop scanning `for (auto course : courses)` in `HashTable_Original.cpp`.
- **[07:45] [SWITCH RIGHT PANE]**:
  - Open `EnhancedHashTable.h`. Highlight the `djb2` hash function on line 35: `hash = ((hash << 5) + hash) + c`. Highlight `rehash()` and the load factor check `alpha > 0.75`.
- **[08:35] [SWITCH RIGHT PANE]**:
  - Open `CourseGraph.h`. Highlight lines 40–85 showing Kahn's Topological Sort algorithm, `zeroDegreeQueue`, the cycle check `processedCount < V`, and the non-uniqueness flag `isUniqueSchedule = false`.
- **[09:30] [SWITCH RIGHT PANE]**:
  - Open `HashTable.cpp`. Highlight lines 45–65 showing `runBenchmarkSuite()` where `res1`, `res2`, and `it` are passed to `assert()` sinks.
- **[10:15] [OPEN README.md ON RIGHT]**:
  - Show `artifacts/algorithms/enhanced/README.md` with the single-command build instructions.
- **[10:35] [SWITCH TO TERMINAL TAB 2]**:
  - Clear terminal.
  - Run command: `run_benchmarks.bat` (or `cl /std:c++17 /O2 /EHsc HashTable.cpp /Fe:HashTable.exe && HashTable.exe`).
  - Show the live benchmark numbers and the `[PASS]` tags for all 4 unit tests.

### Spoken Script:
> "Moving to Category Two: Algorithms and Data Structures. On the left side of the screen is the baseline CS 300 academic course advising system implemented in `HashTable_Original.cpp`. 
> 
> The purpose of this application was to ingest course catalog data from CSV files and allow advisors to look up course titles and prerequisites. However, the baseline stored all records in a sequential `std::vector<Course>`. As a result, every course search required an $O(N)$ linear scan from the beginning of the vector. Worse, checking prerequisites required nested iterations—producing quadratic $O(N^2)$ time complexity. Furthermore, the baseline had zero detection for circular prerequisites: if Course A required Course B, and Course B required Course A, the traversal would loop infinitely until the stack overflowed.
> 
> To solve this computational scaling bottleneck, I implemented two major algorithmic systems:
> 
> First, on the right in `EnhancedHashTable.h`, I engineered a custom dynamic Hash Table utilizing Daniel J. Bernstein’s `djb2` bitwise hash algorithm. Notice line 35: `((hash << 5) + hash) + c`. This bit-shift distribution delivers exceptionally low collision rates on alphanumeric keys like 'CS300' and 'MATH240'. Collisions are resolved using separate-chaining linked bucket nodes. Crucially, the table actively tracks its load factor $\alpha = N / \text{capacity}$. The moment $\alpha$ crosses 0.75, the table automatically triggers dynamic rehashing—doubling its bucket capacity and redistributing nodes to guarantee true $O(1)$ constant-time average lookups.
> 
> Second, in `CourseGraph.h`, I modeled academic prerequisites as an adjacency-list Directed Graph ($G = (V, E)$) and implemented Kahn’s Algorithm for Topological Sorting to determine valid graduation sequencing in $O(V + E)$ linear time. 
> 
> I want to specifically address a vital graph theory nuance raised in milestone feedback: in academic curriculum planning, a cycle is a fundamental curriculum flaw. An advising system must **detect and report** circular deadlocks without crashing, rather than arbitrarily dropping courses to force an ordering. If processed courses are fewer than total vertices, Kahn's algorithm flags `hasCycle = true` and identifies the exact deadlocked courses. Furthermore, when multiple parallel courses simultaneously have an in-degree of 0—such as introductory English and Math courses that can be taken in parallel—multiple valid topological orderings exist. My implementation explicitly detects when the zero-degree queue has multiple candidates and flags `isUniqueSchedule = false`, acknowledging flexible scheduling rather than falsely claiming a single 'uniquely optimal' pathway.
> 
> Now, looking at `HashTable.cpp` in `runBenchmarkSuite()`: earlier iterations left the benchmark lookup variables `res1`, `res2`, and `it` unused after timing blocks, triggering `-Wunused-variable` compiler warnings. More importantly, aggressive optimizing compilers could theoretically use Dead-Code Elimination to strip out the timed search entirely. To eliminate both vulnerabilities, I passed all three variables to active assertion sinks on lines 50, 56, and 62. This forces the compiler to execute the search in full, verifies lookup correctness, and compiles with zero warnings under MSVC `/W4`.
> 
> Let's run the benchmark. In `artifacts/algorithms/enhanced/`, I provided a turnkey `README.md` and a batch script `run_benchmarks.bat` that automatically detects Visual Studio 2022. I'll execute it now...
> 
> Looking at the terminal: on a 5,000-record synthetic course catalog, vector linear lookup took 0.053 milliseconds, while our custom DJB2 hash table completed the search in **0.00010 milliseconds**—delivering a **99.77% reduction in lookup latency**, outperforming standard library `std::unordered_map`. Below the benchmark, all four rigorous edge-case unit tests pass: dynamic rehashing, safe missing-key retrieval, cycle deadlock reporting, and schedule non-uniqueness.
> 
> This fulfills **Course Outcome 3** by evaluating Big-O algorithmic trade-offs and **Course Outcome 5** by protecting advising traversal from recursion deadlocks."

---

## Segment 4: Category Three — Databases and Defensive Security
**Timestamp:** 11:30 – 15:45 (Target: ~4 minutes 15 seconds / ~600 words)

### Visual / Physical Actions:
- **[11:30] [SPLIT SCREEN FOCUS]**:
  - **Left Pane:** Open `CRUD_Python_Module_baseline.py` (Baseline).
  - **Right Pane:** Open `Enhanced_CRUD_Python_Module.py` (Enhanced).
- **[12:00] [MOUSE HIGHLIGHT ON LEFT PANE]**:
  - Highlight the baseline `update()` and `delete()` methods, and highlight line 35 showing `return list(cursor)` in `read()`.
- **[12:35] [MOUSE HIGHLIGHT ON LEFT PANE]**:
  - Highlight line 15 in baseline showing hardcoded credentials `aacuser` / `password` and localhost fallback connections.
- **[13:00] [SWITCH RIGHT PANE]**:
  - Open `Enhanced_CRUD_Python_Module.py`. Highlight lines 45–60 showing `os.getenv("AAC_MONGO_USER")`, the fail-fast `ValueError`, and `urllib.parse.quote_plus()`.
- **[13:30] [SWITCH RIGHT PANE]**:
  - Highlight `_sanitize_query()` and `_check_operators_recursive()` on lines 75–115. Point out how it checks top-level keys (`key.startswith("$")`), nested dicts, and lists inside `$or`/`$and`. Highlight the `ALLOWED_OPERATORS` whitelist (`$eq`, `$in`, `$regex`).
- **[14:15] [SWITCH RIGHT PANE]**:
  - Highlight line 140 in `update()`: `if not query: raise ValueError("Unconstrained update query prohibited...")`.
- **[14:40] [OPEN TEST SUITE ON RIGHT]**:
  - Open `test_database_enhancements.py`. Show `TestSecurityAndValidation` with `unittest.mock`. Point out `AnimalShelter = AnimalShelterDAO` alias on line 21.
- **[15:10] [SWITCH TO TERMINAL TAB 3]**:
  - Clear terminal.
  - Run command: `python -m unittest test_database_enhancements.TestSecurityAndValidation -v`
  - Show the 10 tests passing in 0.009 seconds with `OK`.

### Spoken Script:
> "Now turning to Category Three: Databases and Defensive Security. On the left is the baseline Python module from CS 340 developed for the Austin Animal Center shelter database.
> 
> Before detailing enhancements, I want to formally state two code review baseline corrections:
> In my initial milestone review, I mistakenly stated that the baseline module only supported Create and Read, and that `read` returned a raw cursor. As you can visibly see on lines 40 through 65 of `CRUD_Python_Module_baseline.py`, `update` and `delete` **were present in the baseline**, and line 35 clearly executed `return list(cursor)`. 
> 
> However, an honest code review reveals the true architectural flaws:
> - First, the baseline relied on **hardcoded credentials** with silent fallback connections.
> - Second, `update` and `delete` had **zero operational guardrails**: passing an empty dictionary `{}` would wipe or overwrite the entire collection.
> - Third, queries accepted raw client dictionaries directly into PyMongo, leaving the database completely vulnerable to NoSQL operator injection.
> 
> On the right, in `Enhanced_CRUD_Python_Module.py`, I implemented defense-in-depth across the data access layer.
> 
> On lines 45 through 60, all hardcoded passwords and silent unauthenticated fallbacks were completely eliminated. The constructor enforces strict fail-fast configuration: if `AAC_MONGO_USER` or `AAC_MONGO_PASS` are missing from system environment variables, it raises an immediate `ValueError`. Credentials are safely URL-encoded using `urllib.parse.quote_plus()` to prevent URI parsing exploits, and connection readiness is verified via an authenticated administrative `ping`.
> 
> Next, I want to highlight the distinction between URL credential encoding and MongoDB query document sanitization. Encoding a connection URI does nothing to prevent NoSQL operator injection inside query bodies. In early milestone drafts, `_sanitize_query` only inspected values at depth 1, meaning a top-level operator like `{"$where": "sleep(5000)"}` or operators nested inside `$or` lists could pass through.
> 
> As you can see on lines 75 through 115, I re-engineered this into a fully recursive tree walker: `_check_operators_recursive`. It inspects every dictionary key at every nesting level:
> - If any key starts with `$` and is not in our approved whitelist of `$eq`, `$in`, and `$regex`, it raises a custom `SecurityError` before the payload ever reaches the MongoDB engine.
> - It recursively walks nested dictionaries and traverses list elements, neutralizing attacks like `{"$or": [{"age": {"$gt": 5}}]}`.
> 
> Furthermore, on line 140, notice that `update()` now strictly rejects empty query filters (`{}`), throwing a `ValueError` to prevent unconstrained mass updates.
> 
> In `test_database_enhancements.py`, I fixed the import and module naming mismatches and provided backwards compatibility via the `AnimalShelter = AnimalShelterDAO` alias. Crucially, I structured the test suite using `unittest.mock` so that all security and validation tests can be executed instantly by evaluators without requiring a live MongoDB daemon.
> 
> Let's run the test suite in the terminal below...
> 
> All 10 security tests pass in 0.009 seconds: verifying fail-fast credential rejection, blocking nested `$gt`, blocking top-level `$where`, blocking list-wrapped `$or`, rejecting empty update filters, and rejecting empty delete filters. When connected to a live database, our compound index `idx_animal_type_breed` reduces scanned documents from 10,000 down to just 48—a **99.52% reduction in database I/O**.
> 
> This fulfills **Course Outcome 3** through index optimization and **Course Outcome 5** through recursive NoSQL injection mitigation."

---

## Segment 5: Synthesis, Course Outcomes & Future Trajectory
**Timestamp:** 15:45 – 17:30 (Target: ~1 minute 45 seconds / ~250 words)

### Visual / Physical Actions:
- **[15:45] [SWITCH TO BROWSER - ePORTFOLIO HOMEPAGE]**:
  - Display `index.html`.
  - Toggle dark/light mode button in the top right to demonstrate responsive theme styling.
- **[16:15] [SCROLL DOWN TO SECTION 6: SUMMARY ALIGNMENT MATRIX]**:
  - Show the table mapping Course Outcomes 1 through 5 to artifacts and empirical results.
- **[16:50] [SCROLL TO SECTION 4: COMPUTER SCIENCE TRENDS]**:
  - Highlight the two trend sections: *Local Edge AI Inference & SLMs* and *WebAssembly (Wasm)*.
- **[17:15] [RETURN TO CAMERA / CONCLUSION CARD]**:
  - Display closing title card with GitHub repository link and contact details.

### Spoken Script:
> "To synthesize this work, let's review the live ePortfolio website hosted on GitHub Pages. 
> 
> As displayed in our Summary Alignment Matrix, the enhancements across all three categories provide tangible, quantifiable evidence of mastering all five SNHU Computer Science Course Outcomes:
> - **Outcome 1:** Demonstrating collaborative professionalism by systematically addressing code review feedback and milestone rubric critiques across all iterations.
> - **Outcome 2:** Delivering clear, multi-modal technical communication through comprehensive narratives, empirical benchmark tables, and this video presentation.
> - **Outcome 3:** Applying algorithmic principles to slash computational latency by 99.77% in C++ and database query I/O by 99.52% in MongoDB.
> - **Outcome 4:** Leveraging industry-standard frameworks, including Spring Boot 3, C++17 RAII, PyMongo 4.x, and automated Mockito / unittest test suites.
> - **Outcome 5:** Applying a defensive security mindset to protect APIs with Bean Validation, isolate topological prerequisite deadlocks, and eliminate NoSQL injection with recursive whitelisting.
> 
> Looking ahead, these capstone foundations directly support my professional and academic future. As I complete my Bachelor of Science in Computer Science in January 2027, I will begin my Master of Science in Information Technology with a concentration in Data Analytics at SNHU in March 2027. Professionally, at Dangling Dice Studios L.L.C., I am actively integrating Local Edge AI inference and WebAssembly runtimes into our mobile and data platforms—translating the algorithmic discipline showcased here into scalable, private, offline-first production software.
> 
> Thank you very much for your time, review, and guidance throughout this capstone journey."

---

## Post-Recording Verification & Video Metadata

When you finish recording in OBS Studio, verify the video file before submission:
1. **Target Duration:** Ensure the recording duration is **between 15:30 and 17:30 minutes** (guaranteeing you comfortably exceed the 15:00-minute minimum).
2. **Audio Levels:** Check that microphone audio stays between -12 dB and -6 dB with no clipping or background hum.
3. **Screen Resolution:** Verify that text in VS Code and terminal windows is crisp and legible at 1080p (font size 14–16 pt recommended).
4. **File Output:** Save as `code_review_walkthrough.mp4` (H.264 video, AAC audio, 1920x1080, 30 or 60 fps).
