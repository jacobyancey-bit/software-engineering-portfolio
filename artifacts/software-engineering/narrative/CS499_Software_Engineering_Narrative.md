# Artifact 1: Software Design and Engineering — Spring Boot REST Microservice

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** Enterprise RESTful Service & Decoupled Domain Architecture  
**Original Course:** CS 320 / CS 305: Software Test, Automation, and Quality Assurance  
**Enhanced Stack:** Java 17, Spring Boot 3, Jakarta Validation, Maven, JUnit 5, Mockito  

---

## 1. Artifact Description

The original artifact was a Java-based Contact Service application originally developed in CS 320 / CS 305. The baseline application maintained in-memory collections of contact objects (storing unique contact IDs, first/last names, ten-digit phone numbers, and physical addresses) and performed elementary Create, Read, Update, and Delete (CRUD) operations. Validation was performed using inline conditional checks, and verification relied on standard JUnit unit test cases.

While functional for standalone, single-threaded desktop execution, the baseline codebase suffered from critical enterprise limitations:
- **Monolithic Tight Coupling:** Domain logic, state management, and validation were tightly bound in single classes without abstraction interfaces.
- **In-Memory Volatility & Scalability Limits:** In-memory `ArrayList` / `HashMap` collections lacked thread-safety and enterprise persistence mechanisms.
- **Generic Error Handling:** Exceptions were handled via ad-hoc inline `try-catch` blocks or console print statements rather than standardized error representations.
- **Lack of Modern API Protocols:** The system had no networking layer, HTTP endpoints, or standardized serialization protocols (JSON/REST) for modern distributed client-server communication.

---

## 2. Justification for Inclusion in ePortfolio

I selected this artifact for my ePortfolio because it represents a quintessential real-world enterprise modernization task: refactoring a legacy, monolithic desktop prototype into a scalable, production-grade microservice architecture. 

Modern enterprise software engineering requires far more than basic algorithmic correctness; it requires modular service boundaries, strict separation of concerns, defensive input validation at API perimeters, and robust, automated test suites. Enhancing this artifact demonstrates my ability to:
- **Architect Decoupled Enterprise Systems:** Refactor monolithic procedural code into an industry-standard Model-View-Controller (MVC) and Service-Repository design pattern.
- **Enforce Strict API Boundary Contracts:** Isolate internal domain entities from external clients using Data Transfer Objects (DTOs) and declarative Jakarta Bean Validation annotations (`@NotNull`, `@Size`, `@Pattern`).
- **Implement Centralized Fault Management:** Replace fragile inline exception handling with a global `@ControllerAdvice` architecture that returns standardized HTTP status codes (e.g., `400 Bad Request`, `404 Not Found`, `409 Conflict`) with structured JSON error responses.
- **Apply Inversion of Control (IoC) & Dependency Injection:** Decouple components using Spring interfaces to enable unit test isolation with Mockito.

---

## 3. Technical Enhancements Executed

### A. Layered Architecture & Separation of Concerns
The monolithic classes were refactored into distinct architectural tiers:
1. **Controller Layer (`EnhancedCRUDController.java`):** Exposes RESTful endpoints mapped under `/api/v2/customers` handling standard HTTP methods (`GET`, `POST`, `PUT`, `DELETE`). The controller delegates all business logic directly to interface abstractions.
2. **Service Abstraction (`EnhancedCRUDService.java` & `EnhancedCRUDServiceImpl.java`):** Formal interface defining the business contract, decoupled from the underlying storage mechanism. State is managed via a thread-safe `ConcurrentHashMap` designed for concurrent access.
3. **Domain Model (`Customer.java`):** Encapsulates customer attributes (`id`, `name`, `email`, `createdAt`), enforcing immutability patterns and timestamp initialization upon creation.

### B. Declarative Validation & DTO Pattern
External payloads are validated at the perimeter before invoking service logic. By applying declarative validation annotations, improper inputs are rejected before contaminating application memory:
- Identity keys and customer names are constrained with mandatory size limits.
- Email formats and phone number inputs are validated against strict regex patterns.

### C. Centralized Exception Handling (`GlobalExceptionHandler.java`)
Legacy console error output was replaced with an enterprise-grade exception advice layer:
- `ResourceNotFoundException`: Mapped automatically to HTTP `404 Not Found`.
- Malformed inputs and validation failures: Mapped to HTTP `400 Bad Request`.
- Structured error payloads are returned in JSON format containing timestamp, HTTP status code, error classification, and detailed diagnostic messages.

### D. Automated Unit & Integration Testing Pipeline
The service layer was tested using JUnit 5 and Mockito, verifying:
- Happy-path creation, retrieval, updates, and deletion.
- Proper throwing of `ResourceNotFoundException` when querying non-existent entities.
- Thread-safe mutation verification under concurrent test scenarios.

---

## 4. Alignment with Course Outcomes

### Outcome 3: Algorithmic Principles & Design Trade-offs
> *Design and evaluate computing solutions that solve a given problem using algorithmic principles and computer science practices and standards appropriate to its solution, while managing the trade-offs involved in design choices.*

- **Realization:** Evaluated the performance and architectural trade-offs between simple in-memory linear structures versus decoupled layered microservices. Replaced non-thread-safe collections with thread-safe concurrent storage (`ConcurrentHashMap`), balancing lookup efficiency ($O(1)$) against synchronization overhead.
- **Status:** **Met**.

### Outcome 4: Innovative Techniques, Skills, and Tools
> *Demonstrate an ability to use well-founded and innovative techniques, skills, and tools in computing practices for the purpose of implementing computer solutions that deliver value and accomplish industry-specific goals.*

- **Realization:** Employed modern Java 17 and Spring Boot 3 enterprise frameworks, Maven dependency management, RESTful API conventions, and automated JUnit 5 / Mockito test suites to deliver a production-ready web service.
- **Status:** **Met**.

### Outcome 5: Security Mindset & Defensive Architecture
> *Develop a security mindset that anticipates adversarial exploits in software architecture and designs to expose potential vulnerabilities, mitigate design flaws, and ensure privacy and enhanced security of data and resources.*

- **Realization:** Fortified the application boundary against malicious or malformed payloads by enforcing strict input validation on all controller entry points. Standardized exception handling prevents stack trace leakage to external consumers, mitigating information disclosure vulnerabilities.
- **Status:** **Met**.

---

## 5. Reflection on the Refactoring Process

### Key Takeaways
Refactoring this artifact provided deep practical insight into enterprise modernization workflows. Transitioning from tightly coupled procedural code to an interface-driven Spring Boot service demonstrated how Inversion of Control (IoC) fundamentally enhances testability and maintainability. Writing isolated unit tests using mocks underscored the value of clean architecture: when components depend on interfaces rather than concrete implementations, each layer can be tested and verified in total isolation.

### Challenges Encountered & Solutions
- **Challenge: Balancing Business Validation vs. API Serialization Constraints:**  
  *Issue:* In monolithic systems, validation often becomes tangled with data storage logic, leading to duplicated checks or inconsistent error messages.  
  *Solution:* Established clear architectural boundaries where incoming request objects are validated declaratively at the controller boundary, while domain services enforce business logic invariants and throw dedicated domain exceptions.
- **Challenge: Preventing Information Leakage via Stack Traces:**  
  *Issue:* Default Spring Boot error responses can expose internal class paths and stack traces to external callers, posing a security risk.  
  *Solution:* Implemented `@RestControllerAdvice` with custom error response structures that sanitize error outputs, delivering actionable feedback to legitimate API clients while concealing internal infrastructure details.
