# ParkEase Pro — Explanatory Note

## Assignment for the course project
**Project:** ParkEase Pro — Parking Management System  
**Technology:** Java 17, Swing, Maven, SQLite, Jackson, JUnit 5  
**Purpose:** Digitize vehicle entry/exit, parking-space allocation, fee calculation and operational monitoring for a small parking facility.

## Table of contents
- Introduction
- 1. Overview and description of the subject area; software requirements
- 2. Software design (class diagrams, application architecture, design patterns)
- 3. Software implementation
  - 3.1 Version control system and remote repository
  - 3.2 Application of OOP principles and design patterns
  - 3.3 Documentation tools
  - 3.4 Application resources
  - 3.5 User-defined libraries
  - 3.6 Logging
  - 3.7 JSON serialization
  - 3.8 Localization and internationalization
  - 3.9 Text processing and regular expressions
  - 3.10 Deployment, installation package and Docker
- 4. Unit testing
- Conclusion
- List of references
- Appendix A. Graphic materials
- Appendix B. Program code

## Introduction
Manual parking operations can lead to duplicate space allocation, inaccurate duration calculations and incomplete records. ParkEase Pro provides a desktop interface backed by a relational database. An operator registers a vehicle, assigns a space, checks it out later and receives a calculated fee. The application retains completed sessions for search and review.

## 1. Overview and description of the subject area; software requirements
### Subject area
A parking facility has a finite number of spaces. Each active parking session is associated with one vehicle and one space. A completed session stores its entry time, exit time and fee. The system must prevent the same active space or vehicle from being registered twice.

### Functional requirements
1. Register a vehicle using its plate, owner and parking-space identifier.
2. Reject invalid input, duplicate active plates, occupied spaces and check-in when capacity is reached.
3. Complete an active session and calculate its fee using the configured hourly rate.
4. Search records by plate, owner or space.
5. Display occupied spaces, capacity, today's revenue and hourly rate.
6. Configure capacity and hourly rate.
7. Delete a selected record only after operator confirmation.
8. Export records to JSON.

### Non-functional requirements
- Java 17 or later; desktop operating system with graphical environment.
- Persistent SQLite storage and parameterized SQL statements.
- Layered code, readable naming, logging and automated tests.
- Local operation without a mandatory network connection.

### Business rules
Default capacity is 20 and default rate is USD 2.00/hour. Billable hours are rounded upward, with a one-hour minimum. Capacity cannot be reduced below current occupancy.

## 2. Software design (class diagrams, application architecture, design patterns)
### Architecture
The application follows a layered architecture:
- **UI:** `ParkingFrame` collects operator input and renders records.
- **Service:** `ParkingService` enforces business rules and calculates fees.
- **Repository:** `ParkingRepository` executes parameterized SQLite queries.
- **Database:** `Database` creates the schema, indexes and connection configuration.
- **Domain:** `ParkingRecord` represents a parking session.
- **Utilities:** `Validation` and `AppLogger` provide shared cross-cutting functions.

### Class relationships
`Main` creates `Database`, `ParkingRepository`, `ParkingService` and `ParkingFrame`. The UI depends on the service, the service depends on the repository, and the repository depends on the database connection factory. The domain object is passed between the repository, service and UI.

### Design patterns
- **Repository pattern:** isolates SQL and persistence from business logic.
- **Service layer:** centralizes use cases and business rules.
- **Dependency injection (constructor injection):** dependencies are supplied to service/UI constructors.
- **Factory-like connection provider:** `Database` centralizes connection creation.

## 3. Software implementation
### 3.1 Version control system and remote repository. Development strategy
Git is recommended for source history. Keep `main` deployable, integrate work through `develop`, and isolate tasks in `feature/*` branches. Use descriptive commits, review changes before merging, tag releases and keep secrets/database files out of Git. A remote repository can be hosted on GitHub, GitLab or Bitbucket; no remote repository is created automatically by this source archive.

### 3.2 Application of OOP principles. Design patterns
- **Encapsulation:** fields in `ParkingRecord` are private and accessed through methods; SQL is hidden inside the repository.
- **Abstraction:** UI code uses `ParkingService` rather than SQL statements.
- **Inheritance:** Swing components extend framework classes (`ParkingFrame extends JFrame`); the table model specializes `DefaultTableModel` to make cells read-only.
- **Polymorphism:** the table model overrides `isCellEditable`; UI components are handled through Swing's common component types.
- **Patterns:** Repository, Service Layer and constructor-based dependency injection as described in Section 2.

### 3.3 Documentation tools
The project uses Markdown for `README.md` and this explanatory note. Javadoc comments document public service responsibilities. Maven's POM records dependencies, Java release and build plugins. Recommended generated API documentation command: `mvn javadoc:javadoc` (add the Javadoc plugin if formal HTML output is required by the course).

### 3.4 Application resources
The app uses SQLite database files under `~/.parkease`, log files in the same directory, Maven dependencies, and Java resource bundles `messages_en.properties` and `messages_ar.properties`. Database files are runtime data and are not packaged into the JAR.

### 3.5 User-defined libraries
The application defines reusable project modules/classes: `ParkingService`, `ParkingRepository`, `Database`, `Validation`, `AppLogger` and `ExportService`. Third-party libraries are SQLite JDBC for persistence, Jackson Databind for JSON, and JUnit Jupiter for tests.

### 3.6 Logging
`AppLogger` uses `java.util.logging`. Startup, database initialization, check-in, check-out, deletion and failures are logged. Rotating log files are stored in the user's `.parkease` directory. Do not log payment-card data, passwords or other secrets.

### 3.7 JSON serialization
`ExportService` uses Jackson to serialize `ParkingRecord` objects into readable JSON and deserialize a JSON list. JSON provides a portable data-exchange format. Import parsing is provided as a service method; the current desktop interface exposes export only, to avoid silently overwriting live records.

### 3.8 Application localization and data internationalization
English and Arabic resource-bundle files are included as localization foundations. Dates use ISO local date-time values in the database and a readable UI format. Currency/rate is configurable, but the current interface displays USD; a production localization pass should route every visible UI string through `ResourceBundle`, set locale-specific number/date formatting and verify right-to-left layout before claiming full Arabic UI support.

### 3.9 Text processing and regular expressions
`Validation` trims input and normalizes vehicle plates to uppercase. Plate validation uses `[A-Z0-9][A-Z0-9 -]{1,14}[A-Z0-9]`; space identifiers use `[A-Z0-9-]{1,10}`. Prepared SQL statements keep user text as parameters rather than executable SQL.

### 3.10 Application deployment and creation of an installation package. Docker technology
Build a self-contained executable JAR with `mvn clean package`; run it using `java -jar target/parkease-pro-2.0.0.jar`. Maven Shade bundles runtime dependencies. A Dockerfile builds the same JAR and provides a persistent `/data` volume. Because Swing requires a graphical display, Docker execution also requires host X11/Wayland display forwarding and suitable permissions; the Dockerfile is a packaging baseline, not a headless web service. For a standard desktop installation, distribute the JAR with a Java 17 runtime or create OS-specific installers using `jpackage`.

## 4. Unit testing of the software
JUnit 5 tests cover plate normalization, invalid plate rejection, parking-space validation and fee rounding/invalid time intervals. Run `mvn test`. Additional recommended integration tests include SQLite check-in uniqueness, capacity limits, checkout fee rounding, JSON export/import and settings persistence. Those are not claimed as covered by the current automated test suite.

## Conclusion
ParkEase Pro provides a structured Java desktop application for core parking operations. It improves the starter project through a layered architecture, configurable business rules, stronger validation, database constraints, logging, JSON export, tests and packaging documentation. It is intended for a local parking desk; production deployment with multiple operators would require authentication, transaction/concurrency review, backups, audit controls and a network-capable architecture.

## List of references
1. Oracle. *Java Platform, Standard Edition 17 Documentation*. https://docs.oracle.com/en/java/javase/17/
2. Apache Maven Project. *Maven Documentation*. https://maven.apache.org/guides/
3. Xerial. *SQLite JDBC*. https://github.com/xerial/sqlite-jdbc
4. FasterXML. *Jackson Documentation*. https://github.com/FasterXML/jackson
5. JUnit Team. *JUnit 5 User Guide*. https://junit.org/junit5/docs/current/user-guide/
6. SQLite. *SQLite Documentation*. https://www.sqlite.org/docs.html

## Appendix A. Graphic materials
Use the architecture diagram in `docs/architecture.mmd` and the database relationship diagram in `docs/database.mmd`.

## Appendix B. Program code
The complete source code is in `src/main/java/com/parkease/`; tests are in `src/test/java/com/parkease/`.
