# Artifact 1: Software Design and Engineering — Spring Boot REST Microservice

**Course:** CS 499 Computer Science Capstone  
**Author:** Jacob Allen Yancey  
**Artifact Title:** Enterprise RESTful Service & Decoupled Domain Architecture  
**Original Course:** CS 320 / CS 305: Software Test, Automation, and Quality Assurance / Artemis Financial Security  
**Enhanced Stack:** Java 17, Spring Boot 3, Jakarta Validation, Maven, JUnit 5, Mockito  

---

## 1. Artifact Description, System Context & Business Data Flow

### A. Origin & Application Purpose
The baseline software originates from CS 305 (Software Security / Artemis Financial REST Service) and CS 320 (Software Test and Quality Assurance). In the baseline system, Artemis Financial required a RESTful web service to generate and retrieve compliance and financial reporting records for client businesses. 

### B. Baseline Architecture & Data Flow Analysis
In the legacy baseline (`CRUDController.java`):
1. **Client Request:** An external client issues an HTTP `GET` request to the `/read` endpoint passing a `business_name` query parameter (e.g., `/read?business_name=GlobalTech`).
2. **Parameter Parsing & Data Coupling:** The controller directly receives the raw string parameter without perimeter validation or type safety.
3. **Model Instantiation:** Inside the controller method, the controller directly instantiates a `DocData` object (which generates an arbitrary transaction sequence number and timestamp) and passes `business_name` into a concrete `CRUD` object.
4. **Execution & Response:** The `CRUD` model acts simultaneously as data storage, query processor, and HTTP response entity, serializing directly to the client.

### C. Architectural Deficiencies in Baseline
While functional for single-method demonstrations, code review analysis revealed severe architectural limitations:
- **Tight Coupling & Mixed Responsibilities:** `CRUDController.java` mixed transport mapping, object creation, and data handling in a single method without a distinct service or repository boundary.
- **Absence of Perimeter Input Validation:** Parameter strings were accepted raw, exposing the system to injection and parameter tampering.
- **Generic / Unhandled Exceptions:** The baseline lacked exception-handling strategies, leaving unhandled errors to expose default servlet stack traces that disclose internal server structures.
- **Untestable Monolith:** Because dependencies were instantiated directly with `new` rather than injected through interfaces, components could not be mocked or tested in isolation.

---

## 2. Justification for Inclusion in ePortfolio

I selected this artifact for my ePortfolio because it represents a quintessential real-world enterprise modernization task: refactoring a legacy, tightly coupled prototype into a scalable, production-grade microservice architecture. 

Modern enterprise software engineering requires far more than basic algorithmic correctness; it requires modular service boundaries, strict separation of concerns, defensive input validation at API perimeters, and robust, automated test suites. Enhancing this artifact demonstrates my ability to:
- **Architect Decoupled Enterprise Systems:** Refactor monolithic procedural code into an industry-standard Model-View-Controller (MVC) and Service-Repository design pattern.
- **Enforce Strict API Boundary Contracts:** Isolate internal domain entities from external clients using Data Transfer Objects (DTOs) and declarative Bean Validation annotations (`@Valid`, `@NotBlank`, `@Size`, `@Email`).
- **Implement Centralized Fault Management:** Replace fragile inline exception handling with a global `@ControllerAdvice` architecture that returns standardized HTTP status codes (e.g., `400 Bad Request`, `404 Not Found`, `409 Conflict`) with structured JSON error responses.
- **Apply Inversion of Control (IoC) & Dependency Injection:** Decouple components using Spring interfaces to enable unit test isolation with Mockito.

---

## 3. Technical Enhancements & Course Feedback Retrospective

> **Milestone Two Score: 100 / 100** — Instructor praised the controller-service-model decoupled architecture and confirmed the enhanced app builds and the Spring context test passes. Remaining requirements called for full CRUD behavioral tests (not just context load) and defensive input validation (null/blank IDs, email shape, duplicate IDs with HTTP 400/409 responses). All items were addressed iteratively through the 3-1 Journal and subsequent milestone feedback cycles.

In direct response to Milestone One code review feedback, **Milestone Two Instructor Feedback** (*"add controller or service tests for create, read, update, delete, missing ID handling, and invalid customer data; add validation for null/duplicate IDs and email shape returning 400/409"*), and **3-1 Journal Feedback** (*"add validation and tests for create, read, update, delete, missing IDs, duplicate IDs, and invalid customer data"*), the enhancement was systematically deepened across the model, service, controller, and automated test layers.

### A. Layered Architecture & Separation of Concerns
The monolithic classes were refactored into distinct architectural tiers:
1. **Controller Layer (`EnhancedCRUDController.java`):** Exposes RESTful endpoints mapped under `/api/v2/customers` handling standard HTTP methods (`GET`, `POST`, `PUT`, `DELETE`). The controller delegates all business logic directly to interface abstractions via constructor injection.
2. **Service Abstraction (`EnhancedCRUDService.java` & `EnhancedCRUDServiceImpl.java`):** Formal interface defining the business contract, decoupled from the underlying storage mechanism. State is managed via a thread-safe `ConcurrentHashMap` designed for high-concurrency access.
3. **Domain Model (`Customer.java`):** Encapsulates customer attributes (`id`, `name`, `email`, `createdAt`), enforcing immutability patterns and timestamp initialization upon creation.

### B. Declarative Validation & DTO Pattern (Remediating Feedback on Invalid Data)
*Instructor Feedback Addressed:* Explicitly validate invalid customer data and boundary parameters.
*Remediation Applied:*
- **Payload Constraints in `Customer.java`:** Added explicit boundary validation annotations:
  - `@NotBlank` and `@Size(min = 1, max = 10, message = "ID must not exceed 10 characters")` on `id`
  - `@NotBlank` and `@Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")` on `name`
  - `@NotBlank` and `@Email(message = "Customer email must be a valid email format")` on `email`
- **Controller Boundary Enforcement:** Added `@Valid` to `@RequestBody @Valid Customer customer` in both `createCustomer` and `updateCustomer` endpoints, alongside `@Validated` and `@Size(max = 10)` on ID path variables.

### C. Centralized Exception Handling & Null/Blank/Duplicate ID Protection
*Instructor Feedback Addressed:* Add handling and testing for null IDs, missing IDs, and duplicate IDs with clear HTTP 400/409 responses.
*Remediation Applied:*
- **Null & Blank ID Defensive Guard:** Added defensive null/blank check in `EnhancedCRUDServiceImpl.createCustomer()` before the `ConcurrentHashMap.containsKey()` call (which throws `NullPointerException` on null keys). When ID is null or blank, throws `IllegalArgumentException("Customer ID must not be null or blank")`, preventing the map operation entirely.
- **Duplicate Resource Protection:** Implemented `DuplicateResourceException` thrown by `EnhancedCRUDServiceImpl.createCustomer()` when attempting to insert a customer ID that already exists. Mapped to **HTTP 409 Conflict** in `GlobalExceptionHandler.java`.
- **Missing ID Handling:** Implemented `ResourceNotFoundException` thrown on read, update, or delete when the target customer ID is not present. Mapped to **HTTP 404 Not Found** in `GlobalExceptionHandler.java`.
- **Validation Failure Mapping:** Handled `MethodArgumentNotValidException` to intercept validation rejections (blank name, blank id, invalid email, oversized fields), returning **HTTP 400 Bad Request** with a detailed `fieldErrors` map.

### D. Deep Automated Test Coverage (Addressing 3-1 Feedback Across All 7 Scenarios)
*Instructor Feedback Addressed:* Deepen verification with tests for create, read, update, delete, missing IDs, duplicate IDs, and invalid customer data.
*Remediation Applied:*
Constructed two automated test suites:
1. **Service Unit Test Suite (`EnhancedCRUDServiceTest.java`) — 9 Tests:**
   - `testGetAllCustomers`: Verifies reading all customers.
   - `testGetCustomerByIdSuccess`: Verifies reading a single customer by ID.
   - `testGetCustomerByIdMissingIdThrowsException`: Verifies `ResourceNotFoundException` on missing read ID.
   - `testCreateCustomerSuccess`: Verifies creating a unique customer.
   - `testCreateCustomerDuplicateIdThrowsException`: Verifies `DuplicateResourceException` on duplicate ID creation.
   - `testCreateCustomerNullIdThrowsException`: Verifies `IllegalArgumentException` when creating with null ID. *(Added: Milestone Two Feedback)*
   - `testUpdateCustomerSuccess`: Verifies updating customer details.
   - `testUpdateCustomerMissingIdThrowsException`: Verifies `ResourceNotFoundException` on missing update ID.
   - `testDeleteCustomerSuccess`: Verifies deleting an existing customer.
   - `testDeleteCustomerMissingIdThrowsException`: Verifies `ResourceNotFoundException` on missing delete ID.
2. **Controller Integration & Mock Test Suite (`EnhancedCRUDControllerTest.java`) — 12 Tests:**
   - Read All (HTTP 200 OK)
   - Read by ID (HTTP 200 OK)
   - Missing ID on Read (HTTP 404 Not Found via `GlobalExceptionHandler`)
   - Create Success (HTTP 201 Created)
   - Duplicate ID Rejection (HTTP 409 Conflict)
   - Invalid Customer Data - Malformed Email (HTTP 400 Bad Request)
   - Invalid Customer Data - Blank Name (HTTP 400 Bad Request)
   - Invalid Customer Data - Blank ID (HTTP 400 Bad Request) *(Added: Milestone Two Feedback)*
   - Update Success (HTTP 200 OK)
   - Update Missing ID (HTTP 404 Not Found)
   - Delete Success (HTTP 204 No Content)
   - Delete Missing ID (HTTP 404 Not Found)

---

## 4. Alignment with Course Outcomes

### Outcome 1: Collaborative Environments & Organizational Decision-Making
> *Employ strategies for building collaborative environments that enable diverse audiences to support organizational decision making in the field of computer science.*

- **Realization:** By establishing formal interface boundaries (`EnhancedCRUDService`), frontend mobile developers and backend engineers can work concurrently against standardized API contracts. Receiving constructive code review feedback and systematically refactoring controller validation, duplicate ID handling, and exception models demonstrates professional responsiveness to team quality standards.
- **Status:** **Met**.

### Outcome 3: Algorithmic Principles & Design Trade-offs
> *Design and evaluate computing solutions that solve a given problem using algorithmic principles and computer science practices and standards appropriate to its solution, while managing the trade-offs involved in design choices.*

- **Realization:** Evaluated the performance and architectural trade-offs between simple in-memory linear structures versus decoupled layered microservices. Replaced non-thread-safe collections with thread-safe concurrent storage (`ConcurrentHashMap`), balancing lookup efficiency ($O(1)$) against synchronization overhead.
- **Status:** **Met**.

### Outcome 4: Innovative Techniques, Skills, and Tools
> *Demonstrate an ability to use well-founded and innovative techniques, skills, and tools in computing practices for the purpose of implementing computer solutions that deliver value and accomplish industry-specific goals.*

- **Realization:** Employed modern Java enterprise standards, Spring Boot 3 framework, Maven build management, RESTful API conventions, and automated Mockito/MockMvc test suites to deliver a production-ready web service.
- **Status:** **Met**.

### Outcome 5: Security Mindset & Defensive Architecture
> *Develop a security mindset that anticipates adversarial exploits in software architecture and designs to expose potential vulnerabilities, mitigate design flaws, and ensure privacy and enhanced security of data and resources.*

- **Realization:** Fortified the application boundary against malicious or malformed payloads by enforcing strict input validation on all controller entry points. Standardized exception handling prevents stack trace leakage to external consumers, mitigating information disclosure vulnerabilities. Enforced duplicate ID rejection to protect data integrity against state overwrite exploits.
- **Status:** **Met**.

---

## 5. Reflection on the Refactoring Process

### Key Takeaways
Refactoring this artifact provided deep practical insight into enterprise modernization workflows. Transitioning from tightly coupled procedural code to an interface-driven Spring Boot service demonstrated how Inversion of Control (IoC) fundamentally enhances testability and maintainability. Writing isolated unit tests using mocks underscored the value of clean architecture: when components depend on interfaces rather than concrete implementations, each layer can be tested and verified in total isolation.

### Challenges Encountered & Solutions
- **Challenge: Decoupling API Validation from Business State Logic:**  
  *Issue:* In monolithic systems, validation often becomes tangled with data storage logic, leading to duplicated checks or inconsistent error messages.  
  *Solution:* Established clear architectural boundaries where incoming request objects are validated declaratively at the controller boundary using Bean Validation, while service interfaces enforce domain-level business constraints (such as duplicate ID detection).
- **Challenge: Preventing Information Leakage via Stack Traces:**  
  *Issue:* Default Spring Boot error responses can expose internal class paths and stack traces to external callers, posing a security risk.  
  *Solution:* Implemented `@RestControllerAdvice` with custom error response structures that sanitize error outputs, delivering actionable feedback to legitimate API clients while concealing internal infrastructure details.
