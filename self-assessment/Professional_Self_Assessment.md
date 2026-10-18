# Professional Self-Assessment

**Author:** Jacob Allen Yancey  
**Program:** Bachelor of Science in Computer Science, Southern New Hampshire University  
**Specialization:** Mobile Application Engineering, High-Performance Systems & Distributed Data Platforms  
**Professional Role:** Founder & Lead Software Engineer, Dangling Dice Studios L.L.C.  

---

## 1. Executive Summary & Professional Identity

As the culminating milestone of my academic journey toward a Bachelor of Science in Computer Science at Southern New Hampshire University, this professional electronic portfolio (ePortfolio) synthesizes my technical growth, engineering discipline, and readiness for advanced software industry leadership. My academic and professional trajectory has transformed from writing functional code syntax to architecting resilient, decoupled, enterprise-grade software systems guided by rigorous algorithmic analysis and defensive engineering principles.

Throughout my coursework and simultaneous venture founding **Dangling Dice Studios L.L.C.**, I have specialized in **Mobile Application Engineering**, **Distributed Data Systems**, and **High-Performance Algorithm Design**. My industry work encompasses the end-to-end engineering and deployment of consumer-facing mobile applications—such as architecting an offline-first AI calculator application on the Google Play Store utilizing Flutter, Dart, Riverpod, SQLite, and the Google Gemini API—alongside high-throughput Data-as-a-Service (DaaS) web automation platforms leveraging Node.js, Playwright, Redis, BullMQ, and MongoDB.

This ePortfolio presents a unified showcase of my mastery across the three foundational pillars of computer science:
1. **Software Design and Engineering:** Transitioning legacy monolithic desktop software into a cloud-ready, interface-driven Spring Boot RESTful microservice with declarative boundary validation (`@Valid`, `@NotBlank`, `@Size`, `@Email`), centralized exception management (`GlobalExceptionHandler`), and automated Mockito unit testing.
2. **Algorithms and Data Structures:** Optimizing course advising catalog lookups from linear scan time ($O(N)$) to constant average-case time ($O(1)$) using a custom DJB2 dynamic hash table with load factor monitoring ($\alpha > 0.75$), empirically validated against `std::unordered_map` and `std::vector`, and resolving complex curriculum prerequisite chains via an adjacency-list Directed Graph utilizing Kahn's Algorithm for Topological Sorting ($O(V+E)$) with cycle deadlock detection.
3. **Databases:** Hardening a NoSQL Data Access Object (DAO) through strict fail-fast environment credentialing without fallback passwords, recursive query operator whitelisting (`_sanitize_query`) to eliminate NoSQL injection vulnerabilities, bulk mutation guardrails, multi-stage aggregation pipelines, and compound index optimization verified via `.explain("executionStats")` profiling ($O(\log N)$ IXSCAN vs. $O(N)$ COLLSCAN).

Following my graduation in January 2027, I will advance my academic specialization by pursuing a **Master of Science in Information Technology with a concentration in Data Analytics** at Southern New Hampshire University (commencing March 2027), while preparing for industry credentials including **AWS Certified Solutions Architect** and **Google Associate Android Developer**.

---

## 2. Mastery of Course Outcomes & Quantifiable Evidence

The artifacts enhanced throughout this capstone directly substantiate my comprehensive mastery of the five core SNHU Computer Science program outcomes.

```mermaid
graph TD
    subgraph "SNHU CS 499 Course Outcomes"
        O1["Outcome 1: Collaborative Environments"]
        O2["Outcome 2: Professional Communications"]
        O3["Outcome 3: Algorithmic Problem Solving"]
        O4["Outcome 4: Innovative Techniques & Tools"]
        O5["Outcome 5: Defensive Security Mindset"]
    end

    subgraph "Capstone Artifacts & Enhancements"
        CR["Milestone One: Code Review Walkthrough (OBS / Screencast)"]
        SE["Artifact 1: Spring Boot MVC Contact Service (Java)"]
        ALGO["Artifact 2: DJB2 Hash Table & Course Graph (C++)"]
        DB["Artifact 3: Hardened NoSQL DAO & Profiling Suite (Python / MongoDB)"]
    end

    CR --> O1
    CR --> O2
    SE --> O1
    SE --> O2
    SE --> O4
    SE --> O5
    ALGO --> O1
    ALGO --> O3
    ALGO --> O4
    ALGO --> O5
    DB --> O1
    DB --> O3
    DB --> O4
    DB --> O5
```

### Outcome 1: Collaborative Environments & Organizational Decision-Making
> *Employ strategies for building collaborative environments that enable diverse audiences to support organizational decision making in the field of computer science.*

- **Strategic Implementation & Receptive Peer Review:** Software engineering is an intrinsically collaborative enterprise requiring transparent documentation, standardized interfaces, and structured peer review frameworks. During Milestone One, I conducted a formal 15-minute video walkthrough review designed for technical management and cross-functional engineering peers. The instructor's evaluation (Score: 97.5/100) provided critical feedback identifying gaps in baseline functional descriptions, claimed validation annotations, benchmark baselines, and NoSQL injection defenses.
- **Constructive Iteration & Organizational Execution:** Rather than treating code review as an isolated assessment, I used this feedback to drive every subsequent enhancement milestone:
  - In Software Design (Milestone Two), I augmented `EnhancedCRUDController.java` with explicit `@Valid` Bean Validation constraints and constructed an automated Mockito unit testing suite (`EnhancedCRUDControllerTest.java`).
  - In Algorithms (Milestone Three), I expanded the C++ suite to empirically benchmark the custom table against `std::unordered_map` and clarified graph theory semantics (cycle detection vs. elimination).
  - In Databases (Milestone Four), I formally corrected initial baseline claims, eliminated fallback passwords, separated connection URI encoding from query document sanitization, and built an automated profiling test suite with `.explain("executionStats")`.
- **Architectural Decoupling:** In Artifact 1, I established an interface-driven contract (`EnhancedCRUDService`) decoupling client controllers from underlying data storage mechanisms. This architectural isolation empowers multi-disciplinary teams—such as frontend mobile developers, QA engineers, and backend database administrators—to work asynchronously against well-defined contracts without blocking dependencies.

### Outcome 2: Professional Written, Oral, and Visual Communication
> *Design, develop, and deliver professional-quality oral, written, and visual communications that are coherent, technically sound, and appropriately adapted to specific audiences and contexts.*

- **Oral Communication:** Executed a structured, professional-grade screencast walkthrough using OBS Studio and VS Code for Milestone One. The walkthrough articulated complex computer science topics—such as hash collision resolution, topological sorting deadlocks, and NoSQL operator injection—using precise industry terminology tailored to an engineering audience while maintaining conceptual accessibility for management.
- **Written & Visual Communication:** Authored exhaustive technical narratives for each milestone detailing baseline code defects, mathematical Big-O complexity analyses, architectural trade-offs, and empirical testing methodologies. Developed visual execution diagrams, system dependency graphs, and quantitative benchmark matrices comparing latency and resource consumption across implementations. This web-hosted ePortfolio synthesizes these communications into an accessible, responsive, and aesthetically modern interface compliant with modern UI/UX principles.

### Outcome 3: Algorithmic Problem Solving & Trade-off Evaluation
> *Design and evaluate computing solutions that solve a given problem using algorithmic principles and computer science practices and standards appropriate to its solution, while managing the trade-offs involved in design choices.*

- **Algorithmic Refactoring (C++ Advising System):** Refactored a legacy sequential search algorithm (`std::vector<Course>`) exhibiting $O(N)$ lookup latency into a custom hash table utilizing the `djb2` bitwise hash algorithm:
  $$\text{hash} = ((\text{hash} \ll 5) + \text{hash}) + c$$
  Implemented separate chaining with dynamic load factor monitoring ($\alpha = \frac{N}{\text{buckets}}$). When $\alpha > 0.75$, the hash table dynamically rehashes entries into a doubled bucket array, maintaining constant-time lookup ($O(1)$) as elements scale.
- **Graph Theory & Dependency Chains:** Solved course prerequisite sequencing by modeling the curriculum as a Directed Acyclic Graph (DAG) with an adjacency list (`CourseGraph.h`). Employed Kahn's Algorithm for Topological Sorting to resolve prerequisite chains in $O(V + E)$ linearithmic time, replacing a legacy nested loop search exhibiting quadratic $O(N^2)$ complexity. Incorporating feedback, the implementation explicitly acknowledges that topological sorting detects and flags cycles (`hasCycle == true`) without arbitrarily pruning curriculum requirements, and tracks schedule non-uniqueness (`isUniqueSchedule == false`) when parallel branches exist.
- **Empirical Validation:** Automated high-resolution `std::chrono` benchmarks across 1,000 queries on a 5,000-course catalog demonstrated a **99.77% reduction in query latency** (from **0.13170 ms** down to **0.00030 ms**), decisively outperforming both linear scans and standard library containers (`std::unordered_map` at 0.00110 ms).
- **Trade-off Analysis:** Balanced computational speed against memory consumption: separate chaining introduces pointer overhead for bucket linked lists, but eliminates primary clustering and avoids catastrophic performance cliff edges. In database querying (Artifact 3), compound B-tree indexing (`idx_animal_type_breed`) increased disk storage and write latency slightly, but reduced query latency by 95.28% (**18.42 ms** down to **0.87 ms**) and slashed examined documents by 99.52% (from 10,000 down to 48), transforming an $O(N)$ collection scan (`COLLSCAN`) into an $O(\log N)$ index scan (`IXSCAN`).

### Outcome 4: Innovative Techniques, Skills, and Modern Tools
> *Demonstrate an ability to use well-founded and innovative techniques, skills, and tools in computing practices for the purpose of implementing computer solutions that deliver value and accomplish industry-specific goals.*

- **Modern Enterprise Frameworks & Stacks:** Integrated Java 17 and Spring Boot 3 to engineer a RESTful microservice with Inversion of Control (IoC), constructor dependency injection, declarative Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Size`, `@Email`), and centralized `@ControllerAdvice` exception handling.
- **Modern C++ & RAII Memory Discipline:** Leveraged modern C++17 standards within Visual Studio 2022, enforcing Resource Acquisition Is Initialization (RAII) memory management protocols to guarantee leak-free pointer allocation across linked hash buckets and graph adjacency lists.
- **Automated Testing & Profiling:** Constructed automated test suites utilizing JUnit 5, Mockito mock frameworks, Python `unittest`, and MongoDB `.explain("executionStats")` profiling.
- **Tooling Fluency:** Demonstrated fluency with industry-standard development ecosystems including Git, GitHub, Maven, PyMongo, OBS Studio, and Visual Studio Code.

### Outcome 5: Defensive Security Mindset & Vulnerability Mitigation
> *Develop a security mindset that anticipates adversarial exploits in software architecture and designs to expose potential vulnerabilities, mitigate design flaws, and ensure privacy and enhanced security of data and resources.*

- **NoSQL Operator Injection Mitigation:** In Artifact 3, addressed severe query document vulnerabilities where malicious inputs containing MongoDB operator keys (e.g., `{"$where": "..."}`, `{"$gt": ""}`) could bypass authentication or access restricted records. Engineered `_sanitize_query()`, a recursive query sanitization filter that inspects incoming dictionaries and enforces a strict whitelist of approved operators (`$eq`, `$in`, `$regex`), halting unauthorized requests with a custom `SecurityError` before they reach the database engine. This resolved the crucial code review observation that URI credential encoding alone does not sanitize MongoDB query documents.
- **Fail-Fast Credential Isolation:** Eliminated hardcoded fallback passwords and silent local unauthenticated connection fallbacks. Extracted all credentials into mandatory system environment variables (`AAC_MONGO_USER`, `AAC_MONGO_PASS`), implementing strict fail-fast validation in class constructors that halts execution immediately upon missing configuration. Connection strings were sanitized using `urllib.parse.quote_plus()` to prevent URI parsing truncation exploits.
- **Bulk Modification Operational Guardrails:** Enforced single-document mutation defaults with explicit `multi=True` requirements and empty-query rejection to prevent catastrophic collection-wide data loss.
- **Algorithmic Denial-of-Service (DoS) Mitigation:** In Artifact 2, mitigated infinite recursion crashes and stack overflow vulnerabilities caused by circular prerequisite loops ($CS100 \to CS200 \to CS300 \to CS100$) by embedding cycle detection within Kahn's topological sort. Rather than crashing, the algorithm isolates deadlocked cycles defensively, alerting users to corrupted dependencies.
- **API Boundary Protection:** In Artifact 1, fortified controller endpoints against parameter tampering and malformed payloads through strict Bean Validation, while replacing verbose stack traces with a centralized `@ControllerAdvice` handler returning sanitized error objects that eliminate information disclosure vulnerabilities.

---

## 3. Reflection on the Capstone Experience & Artifact Enhancements

The capstone experience challenged me to synthesize theoretical principles from algorithms, software architecture, and database theory into cohesive, enterprise-ready systems. 

### Artifact 1 (Software Design): Spring Boot REST Service
Modernizing the legacy monolithic Contact Service demonstrated the immense value of clean architecture. Decoupling the controller, service interface, and data access layers transformed a rigid script into an extensible microservice capable of scaling horizontally. Responding to code review feedback by introducing declarative Bean Validation annotations and Mockito test suites highlighted that enterprise software quality requires verified boundaries and test automation.

### Artifact 2 (Algorithms): C++ Course Advising System
Developing the custom DJB2 hash table and Directed Graph provided profound insight into data structure design. Empirical benchmarking using `std::chrono` bridged theoretical Big-O notation with concrete hardware reality, proving that algorithmic optimizations produce orders-of-magnitude improvements in real-world throughput. Implementing Kahn's algorithm and refining its semantics to distinguish cycle detection from elimination reinforced the necessity of rigorous theoretical precision when modeling complex real-world dependencies.

### Artifact 3 (Databases): Hardened MongoDB DAO
Refactoring the database access layer reinforced the necessity of defense-in-depth engineering. Conceding baseline capabilities while systematically eliminating fallback passwords, unauthenticated connections, and unvalidated query operators demonstrated how security audits elevate code reliability. The pivotal architectural insight was distinguishing connection-string URI encoding from query-document sanitization: true database security requires recursive operator whitelisting at the DAO perimeter.

---

## 4. Computer Science Trends & Emerging Technologies

> *This section addresses the 5-1 Journal requirement: research two computer science trends and explain their significance, effects on the field and people, and relevance to career.*

The computer science field is evolving at an accelerating pace driven by hardware democratization and software portability breakthroughs. Two trends stand out as transformative forces with direct relevance to my professional trajectory and the work demonstrated in this portfolio.

---

### Trend 1: Local Edge AI Inference & Small Language Models (SLMs)

#### Technical Significance
The dominant paradigm for AI deployment — routing every inference request through a remote cloud API — is being supplanted by a new model: running quantized neural networks directly on consumer devices. Advances in model compression techniques such as **GGUF 4-bit and 8-bit quantization** (used by the llama.cpp runtime), **Activation-aware Weight Quantization (AWQ)**, and **GPTQ** now compress large transformer architectures (originally requiring 32-bit float weights on multi-GPU clusters) into 3–8 GB model files that execute within 8–16 GB of consumer RAM. Hardware manufacturers have responded by embedding dedicated **Neural Processing Units (NPUs)** into mobile SoCs (Qualcomm Snapdragon 8 Gen 3, Apple Neural Engine, MediaTek Dimensity) and desktop CPUs (Intel Meteor Lake, AMD Ryzen AI), delivering sustained AI inference at 30–80 tokens-per-second without a network connection.

Leading Small Language Models — including Meta's **LLaMA 3.1 8B**, Google's **Gemma 2 9B**, Microsoft's **Phi-3**, and Apple Intelligence's on-device models — demonstrate that capable, context-aware language reasoning no longer requires cloud infrastructure.

#### Effects on the Field and People
- **Privacy Revolution:** When AI computations execute locally, no prompt, document, query, or user behavior telemetry leaves the device. This eliminates the foundational privacy risk of cloud AI services — that sensitive medical, financial, or personal data must be transmitted to remote servers. For healthcare, legal, and enterprise sectors operating under HIPAA, GDPR, or CCPA constraints, local inference transforms AI from a compliance liability to a deployable capability.
- **Democratization of Access:** Cloud AI pricing models (per-token API costs) create access barriers in low-income regions, offline environments, and developing nations with unreliable internet infrastructure. Local inference dissolves these economic and connectivity prerequisites, enabling equal AI access on commodity hardware. A student in a rural area with a mid-range Android device and no broadband connection can run the same language model as a developer in a metropolitan data center.
- **Software Architecture Disruption:** Developers must now design for on-device inference pipelines — managing model loading, context window limitations, VRAM constraints, thermal throttling, and hardware-specific acceleration backends (Vulkan, Metal, CUDA, DirectML) — rather than simple REST API calls. This demands new expertise in model serving, quantization trade-offs, and edge runtime optimization.

#### Relevance to My Career
This trend is directly embodied in my commercial work at **Dangling Dice Studios L.L.C.**, where I engineered an AI calculator application deployed on the Google Play Store using **Flutter, Dart, SQLite, and the Google Gemini API**. The next evolutionary step — currently in active development — is migrating inference to an on-device model (via the `llama.cpp` C++ runtime exposed through Dart FFI bindings) to eliminate API subscription costs and enable full offline functionality. My C++ enhancement work in this portfolio — engineering cache-efficient data structures using RAII memory management and custom hash algorithms — directly translates to the performance-critical inference engine optimization skills required for on-device AI deployment.

---

### Trend 2: WebAssembly (Wasm) & Cross-Platform High-Performance Computing

#### Technical Significance
**WebAssembly (Wasm)** is a binary instruction format originally designed as a compilation target for web browsers. Its design goals — portable, sandboxed, near-native execution speed — have outgrown its original web context, evolving into a universal runtime for edge computing, serverless functions, plugin systems, and mobile platforms via the **WebAssembly System Interface (WASI)**.

Modern toolchains allow C, C++, and Rust programs to be compiled directly to `.wasm` binaries using **Emscripten** (for web targets) or **wasi-sdk** (for WASI edge targets). The resulting binary executes at 80–95% of native C++ speed across any runtime host — browser JavaScript engines (V8, SpiderMonkey, JavaScriptCore), server-side runtimes (Wasmtime, WasmEdge, WAMR), mobile hosts (via Flutter Wasm plugins), and edge IoT deployments — without modification or recompilation.

**Component Model (WASI Preview 2)** extends this further: it defines a capability-based interface system enabling Wasm modules compiled from different source languages (C++, Rust, Go, Python) to interoperate without a shared address space, creating secure, language-agnostic plugin architectures.

#### Effects on the Field and People
- **Dissolving Platform Fragmentation:** Historically, high-performance computation required native code: a physics simulation engine written in C++ had to be ported and compiled separately for Windows, macOS, Linux, iOS, and Android. WebAssembly fundamentally dissolves this fragmentation — a single `.wasm` binary runs identically across every platform. This enables software teams to maintain a single authoritative C++ or Rust implementation, dramatically reducing the maintenance burden and cross-platform testing matrix.
- **Browser-Based Professional Tools:** Complex domain software — CAD applications (Autodesk's web tools), video editors (Adobe Premiere Web Beta), audio digital workstations, and scientific simulation environments — can now run inside standard web browsers without plugins, native installs, or cloud streaming. This brings professional-grade computational software to users in locked-down enterprise environments (Chromebooks, thin clients) and emerging markets where software licensing and hardware costs are prohibitive.
- **Edge Computing Security:** The capability-based WASI security model — where a Wasm module can only access filesystem paths, network sockets, and system resources explicitly granted to it at launch — provides a hardware-enforced isolation model far stronger than traditional process permissions. This eliminates entire categories of container escape vulnerabilities and supply-chain attack surfaces, making Wasm a compelling candidate for hosting untrusted code in multi-tenant edge infrastructure.

#### Relevance to My Career
My C++ algorithms enhancement in this portfolio — the custom DJB2 hash table and Kahn's topological sort graph — is directly compilable to WebAssembly using `em++ -std=c++17 -O3 HashTable.cpp -o HashTable.wasm`. This means the same data structures powering the CS 300 course advising system could be embedded directly inside a Flutter web application, a Node.js backend, or a mobile plugin via Dart's FFI-to-Wasm bridge. As I scale **Dangling Dice Studios L.L.C.** and transition into graduate studies focusing on data analytics, WebAssembly provides the cross-platform computation layer enabling me to write algorithmic engines once in C++ and deploy them across mobile, desktop, and web targets simultaneously — a critical competitive advantage in cross-platform product development.

---

## 5. Career Vision, Industry Realities & Future Trajectory

Founding **Dangling Dice Studios L.L.C.** and releasing production software to the market underscored that real-world software engineering is governed by performance, security, and user experience.

### Academic & Professional Next Steps
Following the completion of my Bachelor of Science in Computer Science in January 2027:
- **Graduate Education:** I will begin my **Master of Science in Information Technology with a concentration in Data Analytics** at Southern New Hampshire University in March 2027 to deepen my expertise in enterprise predictive modeling, big data pipelines, and machine learning infrastructure.
- **Industry Certifications:** I will pursue **AWS Certified Solutions Architect – Associate** to validate my distributed cloud architecture capabilities, alongside **Google Associate Android Developer** to certify my mobile engineering standards.
- **Venture Expansion:** I will continue scaling Dangling Dice Studios L.L.C., expanding our suite of intelligent mobile applications and high-throughput data platforms.

---

## 6. Summary Alignment Matrix

| Course Outcome | Artifact / Deliverable | Concrete Technical Evidence | Empirical / Security Impact |
| :--- | :--- | :--- | :--- |
| **Outcome 1: Collaborative Environments** | All Artifacts & Code Review Feedback | Interface abstraction (`EnhancedCRUDService`), systematic remediation of all Milestone One peer review findings, modular MVC tiers. | Demonstrates professional feedback receptivity; standardized API contracts eliminate cross-team blockers. |
| **Outcome 2: Professional Communication** | Video Review & ePortfolio Web Platform | 15-minute OBS screencast walkthrough, detailed technical narratives, benchmark tables, interactive GitHub Pages. | Delivers clear, multi-modal technical explanations adapted for managerial and engineering audiences. |
| **Outcome 3: Algorithmic Problem Solving** | C++ Advising System & MongoDB DAO | Custom DJB2 Hash Table ($\alpha \le 0.75$), Kahn's Topological Sort Graph ($O(V+E)$), B-Tree compound index (`idx_animal_type_breed`). | **99.77% latency reduction** ($0.13170 \to 0.00030$ ms); **99.52% reduction** in scanned DB documents ($10,000 \to 48$). |
| **Outcome 4: Innovative Tools & Techniques** | All Artifacts & Tooling Stack | Spring Boot 3, Jakarta Validation, C++17 RAII, `std::chrono`, PyMongo 4.x, MongoDB aggregation pipelines, Mockito, Git. | Applies enterprise frameworks, modern build systems (Maven), and automated profiling frameworks. |
| **Outcome 5: Defensive Security Mindset** | Hardened DAO & Spring Boot API | Recursive NoSQL operator whitelisting (`_sanitize_query`), fail-fast env vars without fallbacks, cycle detection, DTO validation. | Defends against NoSQL operator injection, prevents circular recursion stack exhaustion, eliminates credential leaks. |

---

*This electronic portfolio stands as concrete evidence of my dedication to professional excellence, rigorous technical execution, and continuous learning across the discipline of Computer Science.*
