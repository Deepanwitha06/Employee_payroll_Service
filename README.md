# Employee Payroll Service (`EmployeePayrollApp`)

A Spring Boot RESTful web service for managing employee payroll records through a clean, layered backend architecture. Built with Java 21 and Spring Boot 4.1.2, the application exposes HTTP endpoints for creating, retrieving, updating, and deleting employee payroll entries while separating transport contracts (`DTO`), domain state (`Model`), business logic (`Service`), and HTTP routing (`Controller`).

> **Branch Structure Notice:** In accordance with this repository's Git workflow, the `main` branch contains **only** this `README.md` documentation file. All application source code, configuration files, tests, and migration notes reside on the `develop` branch and its integrated `feature/*` branches. Switch to `develop` after cloning to build, test, and run the service.

---

## Table of Contents

- [1. Project Introduction](#1-project-introduction)
- [2. Problem Statement](#2-problem-statement)
- [3. Project Objectives](#3-project-objectives)
- [4. Key Features](#4-key-features)
- [5. Technology Stack](#5-technology-stack)
- [6. System Architecture](#6-system-architecture)
- [7. Complete Folder Structure](#7-complete-folder-structure)
- [8. Implementation Details](#8-implementation-details)
- [9. Application Workflow](#9-application-workflow)
- [10. Installation and Setup](#10-installation-and-setup)
- [11. Running the Application](#11-running-the-application)
- [12. API Documentation](#12-api-documentation)
- [13. Testing](#13-testing)
- [14. Git Branching and Integration Workflow](#14-git-branching-and-integration-workflow)
- [15. Future Enhancements](#15-future-enhancements)
- [16. Author and Acknowledgements](#16-author-and-acknowledgements)

---

## 1. Project Introduction

**Employee Payroll Service** (`EmployeePayrollApp`) is a backend REST API service designed to standardize how employee payroll information—such as employee names and salary figures—is submitted, validated, processed, and retrieved over HTTP.

### What the Application Does

The service provides a centralized set of REST endpoints under `/employeepayrollservice` that accept JSON payloads, convert them into structured domain models via a dedicated service layer, maintain payroll records in an in-memory collection, and return standardized HTTP status codes and JSON responses.

### Real-World Relevance

In modern organizations, payroll modules rarely live inside monolithic spreadsheets or tightly coupled desktop scripts. Instead, payroll capabilities are exposed as modular backend services consumed by HR portals, accounting dashboards, and internal tools. Even at a foundational stage, establishing clean boundaries between API request payloads, business operations, and storage mechanisms prevents technical debt and prepares the codebase for relational persistence, validation rules, and authentication.

---

## 2. Problem Statement

### Why Traditional or Unstructured Approaches Fall Short

1. **Manual and Scattered Record Handling:** Managing employee salary details manually across local files or ad-hoc scripts leads to inconsistent data formats, accidental overwrites, and no auditability.
2. **Tightly Coupled Request and Business Logic:** When web controllers directly manipulate raw JSON maps or embed storage logic inside HTTP route handlers, any change to the data format or storage engine forces rewrites across the API layer.
3. **Hardcoded Environment Credentials:** Embedding database passwords directly into application property files creates security risks when code is shared on version control platforms and causes startup failures across different developer environments.
4. **Lack of Automated Verification:** Without unit and controller-level tests, refactoring internal logic risks silently breaking API contracts.

### How This Project Addresses the Problem

`EmployeePayrollApp` resolves these limitations by introducing a strict three-tier backend structure (`Controller` → `Service` → `DTO` / `Model`), externalizing database credentials via environment variable placeholders (`.env.example`), and backing every layer with automated JUnit 5 and Spring `MockMvc` tests.

---

## 3. Project Objectives

- **Establish a Production-Style Spring Boot Foundation:** Configure a Maven-managed Java 21 / Spring Boot 4.1.2 project with Spring WebMVC, Spring Data JPA, Validation, and MySQL driver dependencies.
- **Implement Clean Layered Architecture:** Separate HTTP transport (`EmployeePayrollController`), request contracts (`EmployeePayrollDTO`), domain representation (`EmployeePayrollModel`), and business operations (`EmployeePayrollService`).
- **Deliver Full In-Memory CRUD Operations:** Support creating, listing, looking up by 1-based ID, updating, and deleting payroll records using an in-memory `ArrayList`.
- **Protect Sensitive Configuration:** Remove hardcoded database secrets from tracked configuration files and document environment variables cleanly in `.env.example`.
- **Ensure Reliability Through Automated Testing:** Verify DTOs, models, service operations, controller endpoints, and application context loading with JUnit 5 and `MockMvc`.
- **Follow Disciplined Feature-Branch Git Practices:** Isolate each use case (`UC`) in a dedicated `feature/*` branch and integrate cleanly into `develop` via `--no-ff` merges.

---

## 4. Key Features

### 4.1 RESTful Payroll API Endpoints
- **What it does:** Exposes five HTTP endpoints (`GET /`, `GET /get/{id}`, `POST /create`, `PUT /update`, `DELETE /delete/{id}`) under `/employeepayrollservice`.
- **How it works:** `EmployeePayrollController` maps incoming HTTP requests to dedicated Java handler methods using Spring Web annotations (`@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`) and returns `ResponseEntity` wrappers with explicit status codes (`200 OK`, `201 Created`, `404 Not Found`).
- **Why it is important:** Provides a predictable, standard JSON interface for web clients, Postman collections, and downstream integrations.

### 4.2 DTO and Model Separation
- **What it does:** Decouples external JSON input (`EmployeePayrollDTO`) from internal payroll domain representation (`EmployeePayrollModel`).
- **How it works:** Client request bodies are deserialized into `EmployeePayrollDTO`, and `EmployeePayrollService.mapRequestToModel(...)` maps those fields into a newly constructed `EmployeePayrollModel` instance before storing or returning it.
- **Why it is important:** Allows incoming API payload validation or schema evolution to change independently of internal domain models.

### 4.3 Dedicated Service Layer with Constructor Dependency Injection
- **What it does:** Encapsulates all payroll storage and lookup logic inside `EmployeePayrollService`.
- **How it works:** Spring injects `EmployeePayrollService` into `EmployeePayrollController` via constructor injection, ensuring immutability (`private final`) and straightforward unit testing without reflection hacks.
- **Why it is important:** Keeps the controller thin and focused exclusively on HTTP status mapping and request/response translation.

### 4.4 In-Memory Payroll Record Management
- **What it does:** Stores, retrieves, updates, and deletes employee payroll entries at runtime using an in-memory `List<EmployeePayrollModel>` (`payrollRecords`).
- **How it works:** New records are appended to `payrollRecords`. Lookups and deletions accept a 1-based `employeeId` and convert it to a 0-based index through `resolveRecordIndex(int employeeId)`, gracefully returning `null` or a `404 Not Found` payload when an ID is out of bounds. Updates replace the primary entry (index `0`) when the list is non-empty, matching the `PUT /employeepayrollservice/update` contract.
- **Why it is important:** Demonstrates complete CRUD behavior and edge-case handling without requiring an external database server during early development stages.

### 4.5 Externalized MySQL Configuration
- **What it does:** Configures JDBC and Hibernate properties using environment-variable placeholders (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) with sensible defaults and zero committed secrets.
- **How it works:** `src/main/resources/application.properties` resolves `${DB_URL:...}`, `${DB_USERNAME:...}`, and `${DB_PASSWORD:}`, while `.env.example` documents the expected variables.
- **Why it is important:** Protects credentials in source control while keeping the application ready for Spring Data JPA / MySQL persistence.

### 4.6 Comprehensive Automated Test Suite
- **What it does:** Tests DTOs, Models, Service logic, Controller routes (including full end-to-end CRUD flows), and Spring application context initialization.
- **How it works:** Combines fast unit tests (`EmployeePayrollDTOTest`, `EmployeePayrollModelTest`, `EmployeePayrollServiceTest`), standalone `MockMvc` HTTP tests (`EmployeePayrollControllerTest`), and a context-load smoke test (`EmployeePayrollAppApplicationTests`).
- **Why it is important:** Gives immediate regression feedback during refactoring and feature additions.

---

## 5. Technology Stack

| Category | Technology | Version / Artifact | Purpose in Project |
|---|---|---|---|
| **Programming Language** | Java | JDK 21 | Core language providing strong typing, text blocks in tests, and modern standard library features |
| **Application Framework** | Spring Boot | `4.1.2` (`spring-boot-starter-parent`) | Auto-configuration, embedded servlet container, dependency management, and production-ready bootstrapping |
| **Web / REST Layer** | Spring WebMVC | `spring-boot-starter-webmvc` | Annotation-driven REST controllers, JSON serialization/deserialization, and HTTP status handling |
| **Data & ORM Readiness** | Spring Data JPA | `spring-boot-starter-data-jpa` | JPA / Hibernate integration prepared for database entity persistence |
| **Validation Support** | Spring Validation | `spring-boot-starter-validation` | Bean validation infrastructure available for request DTO constraints |
| **Database & Driver** | MySQL / Connector/J | `com.mysql:mysql-connector-j` | Relational database connectivity configured for `employeepayroll_service` |
| **Developer Productivity** | Spring Boot DevTools | `spring-boot-devtools` | Optional runtime automatic restarts during local development |
| **Testing Frameworks** | JUnit Jupiter & Spring Test | `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-validation-test` | Unit assertions, standalone `MockMvc` HTTP request simulation, and Spring test context support |
| **Build & Dependency Tool** | Apache Maven & Wrapper | Maven Wrapper (`mvnw` / `mvnw.cmd`, wrapper `3.3.4`) | Reproducible compilation, dependency resolution, packaging, and test execution without global Maven installation |
| **Version Control** | Git & GitHub | Feature-branch workflow | Structured incremental feature delivery (`feature/*` → `develop`, documentation on `main`) |

---

## 6. System Architecture

The application follows a **Layered (N-Tier) Architecture** where each package owns a single responsibility and dependencies flow strictly downward from HTTP handling to business logic and data representation.

```mermaid
flowchart LR
    Client["HTTP Client / Postman / curl"]
    Controller["EmployeePayrollController\n(@RestController)"]
    DTO["EmployeePayrollDTO\n(Request Payload)"]
    Service["EmployeePayrollService\n(@Service)"]
    Model["EmployeePayrollModel\n(Domain Record)"]
    Store[("In-Memory List\npayrollRecords")]
    Config["application.properties\n& .env.example (MySQL Ready)"]

    Client -- "JSON Request" --> Controller
    Controller -- "Deserializes" --> DTO
    Controller -- "Delegates CRUD" --> Service
    Service -- "Maps DTO -> Model" --> Model
    Service -- "Reads / Mutates" --> Store
    Service -- "Returns Model / Status Map" --> Controller
    Controller -- "ResponseEntity (JSON)" --> Client
    Config -. "Datasource Config" .-> Service
```

### Component Responsibilities

| Component | Package / Location | Responsibility |
|---|---|---|
| `EmployeePayrollAppApplication` | `com.bridgelabz.employeepayrollapp` | Spring Boot entry point (`@SpringBootApplication`) bootstrapping component scan and embedded web server |
| `EmployeePayrollController` | `com.bridgelabz.employeepayrollapp.controller` | Maps `/employeepayrollservice` HTTP endpoints, translates service outputs into `ResponseEntity` HTTP codes (`200`, `201`, `404`) |
| `EmployeePayrollService` | `com.bridgelabz.employeepayrollapp.service` | Owns in-memory `payrollRecords` storage, 1-based ID index resolution, DTO-to-Model mapping, and CRUD operations |
| `EmployeePayrollDTO` | `com.bridgelabz.employeepayrollapp.dto` | Represents incoming JSON payload (`name`, `salary`) |
| `EmployeePayrollModel` | `com.bridgelabz.employeepayrollapp.model` | Represents stored/returned employee payroll state (`name`, `salary`) |
| `application.properties` | `src/main/resources` | Externalized datasource URL, credentials placeholders, JDBC driver, and Hibernate settings |

### Key Architectural Decisions

1. **Constructor Injection:** `EmployeePayrollController` accepts `EmployeePayrollService` via constructor injection, enabling clean standalone instantiation in `MockMvcBuilders.standaloneSetup(...)` tests without booting the full application context.
2. **Helper Extraction in Service Layer:** Index boundary checks (`resolveRecordIndex`) and object conversion (`mapRequestToModel`) are extracted into private helpers inside `EmployeePayrollService` to avoid duplicated logic.
3. **Shared Response Constants:** Message keys and status strings (`MESSAGE_KEY`, `ID_KEY`, `EMPLOYEE_NOT_FOUND_MESSAGE`, `EMPLOYEE_DELETED_MESSAGE`) are centralized as constants on `EmployeePayrollService` so controller and service stay synchronized without duplicated string literals.
4. **Isolated Context Smoke Test:** `EmployeePayrollAppApplicationTests` excludes `DataSourceAutoConfiguration`, `DataSourceTransactionManagerAutoConfiguration`, and `HibernateJpaAutoConfiguration` during context verification so `./mvnw test` succeeds reliably even when a local MySQL instance is not running.

---

## 7. Complete Folder Structure

> **Note:** The application directory tree below reflects the `develop` branch (where the migrated and refactored codebase resides). The `main` branch intentionally contains only `README.md`.

```text
Employee_payroll_Service/
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties              # Maven Wrapper distribution URL & version metadata
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bridgelabz/
│   │   │           └── employeepayrollapp/
│   │   │               ├── EmployeePayrollAppApplication.java   # Spring Boot entry point
│   │   │               ├── controller/
│   │   │               │   └── EmployeePayrollController.java   # REST endpoints under /employeepayrollservice
│   │   │               ├── dto/
│   │   │               │   └── EmployeePayrollDTO.java          # Request payload DTO (name, salary)
│   │   │               ├── model/
│   │   │               │   └── EmployeePayrollModel.java        # Domain model (name, salary)
│   │   │               └── service/
│   │   │                   └── EmployeePayrollService.java      # In-memory CRUD business logic
│   │   └── resources/
│   │       └── application.properties                           # Externalized MySQL & JPA properties
│   └── test/
│       └── java/
│           └── com/
│               └── bridgelabz/
│                   └── employeepayrollapp/
│                       ├── EmployeePayrollAppApplicationTests.java  # Spring context smoke test
│                       ├── controller/
│                       │   └── EmployeePayrollControllerTest.java   # MockMvc endpoint & CRUD flow tests
│                       ├── dto/
│                       │   └── EmployeePayrollDTOTest.java          # DTO unit tests
│                       ├── model/
│                       │   └── EmployeePayrollModelTest.java        # Model unit tests
│                       └── service/
│                           └── EmployeePayrollServiceTest.java      # Service layer unit & edge-case tests
├── .env.example                                  # Template documenting DB_URL, DB_USERNAME, DB_PASSWORD
├── .gitattributes                                # Line-ending normalization rules for mvnw / *.cmd
├── .gitignore                                    # Ignores build artifacts, IDE metadata, and wrapper jar
├── MIGRATION_NOTES.md                            # Detailed log of migration, refactoring, and verification
├── mvnw                                          # Unix/macOS Maven Wrapper script
├── mvnw.cmd                                      # Windows Maven Wrapper script
├── pom.xml                                       # Maven project descriptor, Spring Boot 4.1.2 & dependencies
└── README.md                                     # Comprehensive project documentation
```

---

## 8. Implementation Details

### 8.1 `EmployeePayrollDTO` & `EmployeePayrollModel`

Both classes encapsulate:
- `private String name;`
- `private double salary;`
- Default no-argument constructor (required by Jackson for JSON deserialization).
- Parameterized constructor `(String employeeName, double employeeSalary)`.
- Standard getters and setters (`getName()`, `setName(String employeeName)`, `getSalary()`, `setSalary(double employeeSalary)`), preserving exact JSON property names `"name"` and `"salary"`.

### 8.2 `EmployeePayrollService`

Maintains `private final List<EmployeePayrollModel> payrollRecords = new ArrayList<>();` and implements:

- `fetchAllPayrollRecords()` — Returns all stored `EmployeePayrollModel` records.
- `findPayrollRecordById(int employeeId)` — Resolves the 1-based ID via `resolveRecordIndex(employeeId)` and returns the record or `null` if invalid/out of range.
- `createPayrollRecord(EmployeePayrollDTO payrollRequest)` — Maps the DTO into a new `EmployeePayrollModel` via `mapRequestToModel(...)`, appends it to `payrollRecords`, and returns it.
- `updatePrimaryPayrollRecord(EmployeePayrollDTO payrollRequest)` — Returns `null` if `payrollRecords` is empty; otherwise replaces index `0` with the mapped `EmployeePayrollModel` (aligned with the ID-less `PUT /update` endpoint specification).
- `removePayrollRecordById(int employeeId)` — Validates the resolved index; if invalid, returns a map with `message: "Employee not found"` and `id`; otherwise removes the entry from `payrollRecords` and returns `message: "Employee deleted successfully"` with `id`.

### 8.3 `EmployeePayrollController`

Injects `EmployeePayrollService` (`payrollService`) and maps HTTP routes to service calls:
- `fetchAllEmployeePayrollRecords()` → `200 OK` with JSON array.
- `fetchEmployeePayrollById(int employeeId)` → `200 OK` with JSON object, or `404 Not Found` if `null`.
- `registerEmployeePayroll(EmployeePayrollDTO payrollRequest)` → `201 Created` with created JSON object.
- `updateEmployeePayroll(EmployeePayrollDTO payrollRequest)` → `200 OK` with updated JSON object, or `404 Not Found` if empty.
- `deleteEmployeePayroll(int employeeId)` → `200 OK` on deletion, or `404 Not Found` with error payload when `EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE` is returned.

---

## 9. Application Workflow

```mermaid
flowchart TD
    Start(["Start Application\nEmployeePayrollAppApplication.main()"]) --> Init["Initialize Spring Boot Context\n& Embedded Web Server (Port 8080)"]
    Init --> Listen["Listen on /employeepayrollservice"]
    Listen --> Req{"Incoming HTTP Request"}

    Req -- "GET /" --> GetAll["fetchAllEmployeePayrollRecords()"]
    GetAll --> Resp200List["200 OK: JSON Array"]

    Req -- "GET /get/{id}" --> GetById["findPayrollRecordById(id)"]
    GetById --> FoundCheck{"Record Exists?"}
    FoundCheck -- "Yes" --> Resp200Obj["200 OK: Employee JSON"]
    FoundCheck -- "No" --> Resp404["404 Not Found"]

    Req -- "POST /create" --> Create["createPayrollRecord(DTO)\nMap & Append to payrollRecords"]
    Create --> Resp201["201 Created: Employee JSON"]

    Req -- "PUT /update" --> Update["updatePrimaryPayrollRecord(DTO)\nUpdate Index 0 if Non-Empty"]
    Update --> EmptyCheck{"List Non-Empty?"}
    EmptyCheck -- "Yes" --> Resp200Obj
    EmptyCheck -- "No" --> Resp404

    Req -- "DELETE /delete/{id}" --> Delete["removePayrollRecordById(id)"]
    Delete --> DelCheck{"Valid 1-based Index?"}
    DelCheck -- "Yes" --> Resp200Del["200 OK: Deleted Message + ID"]
    DelCheck -- "No" --> Resp404Del["404 Not Found: Not Found Message + ID"]
```

---

## 10. Installation and Setup

### Prerequisites

- **Java Development Kit (JDK):** Java 21 (LTS)
- **Git:** For cloning and branch switching
- **MySQL Server 8.x:** Required when starting the full Spring Boot runtime with default JPA datasource auto-configuration (not required for running the automated test suite)
- **API Client (Optional):** Postman, `curl`, or browser/HTTP client

### Step 1: Clone the Repository and Switch to `develop`

Because `main` contains only documentation, switch to `develop` to work with the codebase:

```bash
git clone https://github.com/Deepanwitha06/Employee_payroll_Service.git
cd Employee_payroll_Service
git switch develop
```

### Step 2: Configure Environment Variables

Copy `.env.example` or export the datasource environment variables in your shell before running the application:

```properties
DB_URL=jdbc:mysql://localhost:3306/employeepayroll_service
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

In Windows PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/employeepayroll_service"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your_mysql_password"
```

### Step 3: Create the MySQL Database (For Full Runtime)

```sql
CREATE DATABASE IF NOT EXISTS employeepayroll_service;
USE employeepayroll_service;
```

### Step 4: Compile and Resolve Dependencies

On Windows:

```powershell
.\mvnw.cmd clean compile
```

On macOS/Linux:

```bash
./mvnw clean compile
```

---

## 11. Running the Application

### Standard Startup (with MySQL Running and `DB_PASSWORD` Set)

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

### Running in In-Memory Mode Without a Local MySQL Instance

Because UC5 stores records in memory and `spring-boot-starter-data-jpa` is already declared on the classpath, you can boot the application without a MySQL server by excluding datasource/Hibernate auto-configuration at startup:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,org.springframework.boot.jdbc.autoconfigure.DataSourceTransactionManagerAutoConfiguration,org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration"
```

Once started, the service listens on `http://localhost:8080`.

---

## 12. API Documentation

**Base URL:** `http://localhost:8080/employeepayrollservice`  
**Authentication:** None (open local/development endpoints)  
**Content-Type:** `application/json`

### Endpoint Summary

| Method | Endpoint | Path Params | Request Body | Success Status | Error Status |
|---|---|---|---|---|---|
| `GET` | `/employeepayrollservice/` | — | — | `200 OK` | — |
| `GET` | `/employeepayrollservice/get/{id}` | `id` (`int`, 1-based) | — | `200 OK` | `404 Not Found` |
| `POST` | `/employeepayrollservice/create` | — | `EmployeePayrollDTO` | `201 Created` | — |
| `PUT` | `/employeepayrollservice/update` | — | `EmployeePayrollDTO` | `200 OK` | `404 Not Found` |
| `DELETE` | `/employeepayrollservice/delete/{id}` | `id` (`int`, 1-based) | — | `200 OK` | `404 Not Found` |

### 1. List All Employees
```http
GET /employeepayrollservice/
```
**Response (`200 OK`):**
```json
[
  {
    "name": "Lisa",
    "salary": 2000.0
  }
]
```

### 2. Get Employee by ID (1-Based Position)
```http
GET /employeepayrollservice/get/1
```
**Response (`200 OK`):**
```json
{
  "name": "Lisa",
  "salary": 2000.0
}
```
**Response (`404 Not Found`):** Empty body when `id < 1` or `id > size`.

### 3. Create Employee Payroll Record
```http
POST /employeepayrollservice/create
Content-Type: application/json

{
  "name": "Lisa",
  "salary": 2000
}
```
**Response (`201 Created`):**
```json
{
  "name": "Lisa",
  "salary": 2000.0
}
```

### 4. Update Primary Employee Payroll Record
```http
PUT /employeepayrollservice/update
Content-Type: application/json

{
  "name": "Lisa",
  "salary": 2500
}
```
**Response (`200 OK`):**
```json
{
  "name": "Lisa",
  "salary": 2500.0
}
```
**Response (`404 Not Found`):** Empty body when no employee records exist in memory.

### 5. Delete Employee by ID (1-Based Position)
```http
DELETE /employeepayrollservice/delete/1
```
**Response (`200 OK`):**
```json
{
  "message": "Employee deleted successfully",
  "id": 1
}
```
**Response (`404 Not Found`):**
```json
{
  "message": "Employee not found",
  "id": 1
}
```

---

## 13. Testing

### Testing Frameworks

- **JUnit 5 (Jupiter):** Unit testing for DTO, Model, and Service layers.
- **Spring Test / `MockMvc`:** Standalone controller integration testing simulating real HTTP requests and JSON assertions without starting a servlet port.
- **`@SpringBootTest`:** Application context loading verification.

### Test Classes Overview

| Test Class | Scope | Key Scenarios Verified |
|---|---|---|
| `EmployeePayrollDTOTest` | `dto` | Parameterized constructor, default constructor, getters and setters |
| `EmployeePayrollModelTest` | `model` | Parameterized constructor, default constructor, getters and setters |
| `EmployeePayrollServiceTest` | `service` | Empty list initialization, adding records, 1-based lookup, out-of-bounds/non-positive ID handling, updating primary record, empty update handling, deletion, invalid deletion |
| `EmployeePayrollControllerTest` | `controller` | `GET /`, `GET /get/{id}` (200 & 404), `POST /create` (201), `PUT /update` (200 & 404), `DELETE /delete/{id}` (200 & 404), and full end-to-end CRUD lifecycle |
| `EmployeePayrollAppApplicationTests` | root | Spring application context startup verification |

### Execute the Test Suite

On Windows:

```powershell
.\mvnw.cmd test
```

On macOS/Linux:

```bash
./mvnw test
```

---

## 14. Git Branching and Integration Workflow

This repository enforces a strict branch separation model:

- **`main`**: Contains **only** `README.md` with complete project documentation.
- **`develop`**: Base integration branch containing the project structure and merged features.
- **`feature/*`**: Individual Use Case (`UC`) branches created from `develop` and integrated using `--no-ff` merges:
  - `feature/Section1-UC1-Setup`
  - `feature/Section1-UC2-RestController`
  - `feature/Section2-UC1-DTO`
  - `feature/Section2-UC2-ServiceLayer`
  - `feature/Section2-UC3-MemoryInList`

Standard feature workflow used in this repository:

```bash
git switch develop
git switch -c feature/<feature-name>
# implement and verify changes
git add .
git commit -m "[Deepanwitha]: <Comment about the feature>"
git push -u origin feature/<feature-name>
git switch develop
git merge --no-ff feature/<feature-name> -m "[Deepanwitha]: Merging the feature/<feature-name> to the develop"
git push -u origin develop
```

---

## 15. Future Enhancements

- **Relational Persistence with Spring Data JPA:** Introduce `@Entity` mapping on `EmployeePayrollModel` with a persistent `id` primary key and an `EmployeePayrollRepository` interface backed by MySQL.
- **Input Validation:** Annotate `EmployeePayrollDTO` fields with `@NotBlank` / `@Min` constraints and enable `@Valid` in `EmployeePayrollController` to reject invalid payloads with `400 Bad Request`.
- **ID-Targeted Updates (`PUT /update/{id}`):** Extend the update API to target specific employee IDs rather than updating only the first entry.
- **Global Exception Handling:** Add a `@RestControllerAdvice` handler for consistent JSON error responses across validation and not-found cases.
- **OpenAPI / Swagger Documentation:** Integrate `springdoc-openapi` for interactive browser-based API exploration.

---

## 16. Author and Acknowledgements

**Author & Maintainer:** Deepanwitha  
**Target Repository:** [Deepanwitha06/Employee_payroll_Service](https://github.com/Deepanwitha06/Employee_payroll_Service)

### Attribution & Inherited Foundation

This repository was migrated, refactored, documented, and verified by **Deepanwitha** from the original Spring Boot BridgeLabz training project created by **Utakarsh Jain** ([Utakarsh-Jain/EmployeePayrollService](https://github.com/Utakarsh-Jain/EmployeePayrollService)).  
The underlying BridgeLabz Employee Payroll App use-case progression and functional API design are preserved while refactoring internal naming, helper abstractions, comments, environment credential handling, tests, and documentation. See `MIGRATION_NOTES.md` on the `develop` branch for a complete file-by-file breakdown.
