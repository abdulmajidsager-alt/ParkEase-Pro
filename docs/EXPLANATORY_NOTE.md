# ParkEase Pro — Explanatory Note

**Course project:** Java Parking Management System  
**Version:** 2.0.0  
**Student:** [Write your name]  
**Instructor:** [Write instructor name]  
**Institution:** [Write institution]  
**Date:** [Submission date]

## Assignment for the course project
ParkEase Pro is a desktop application for managing a small parking facility. It records vehicle arrivals and departures, assigns spaces, calculates parking fees, stores parking-session history in SQLite and provides operational statistics.

## Table of contents
1. Introduction
2. Overview and description of the subject area; software requirements
3. Software design (class diagrams, application architecture, design patterns)
4. Software implementation
   - 4.1 Version control system and remote repository; development strategy
   - 4.2 OOP principles and design patterns
   - 4.3 Documentation tools
   - 4.4 Application resources
   - 4.5 User-defined libraries
   - 4.6 Logging
   - 4.7 JSON serialization and data interchange
   - 4.8 Localization and data internationalization
   - 4.9 Text processing and regular expressions
   - 4.10 Deployment, installation package and Docker
5. Unit testing of the software
6. Conclusion
7. List of references
8. Appendix A. Graphic materials
9. Appendix B. Program code

## Introduction
Parking facilities need reliable records of vehicles, occupied spaces, arrival/departure times and payments. Manual records can be difficult to search and may lead to inconsistent calculations. ParkEase Pro provides a graphical workflow for registering vehicles, checking them out, reviewing records and monitoring occupancy and revenue. The project demonstrates object-oriented programming, layered architecture, persistence, validation, logging, serialization, deployment and automated testing.

## 1. Overview and description of the subject area; software requirements

### 1.1 Subject area
A parking session contains a unique ID, vehicle plate, owner, space identifier, check-in timestamp, optional check-out timestamp, fee and status. `PARKED` represents an active session; `COMPLETED` represents a finished session.

### 1.2 Functional requirements
- Register a vehicle and assign it a parking space.
- Prevent two active vehicles from occupying the same space.
- Prevent check-in when the configured facility capacity is reached.
- Check out a vehicle and calculate the parking fee.
- Search parking history by plate, owner or space.
- Display occupancy, available spaces, daily revenue and a seven-day revenue chart.
- Configure parking capacity and hourly rate.
- Export records to JSON and CSV.

### 1.3 Non-functional requirements
The application should be usable on a desktop, preserve records between launches, validate user input, use parameterized SQL, separate the user interface from business logic, and record important operations in application logs.

### 1.4 Software requirements
- JDK 17 or newer.
- Apache Maven 3.9 or newer.
- Windows, macOS or Linux with a graphical desktop environment.
- SQLite JDBC driver; no separately managed database server is required.

### 1.5 Business rules
The initial capacity is 20 spaces and the initial hourly rate is USD 2.00. The fee is calculated as the ceiling of parked minutes divided by 60, multiplied by the hourly rate, with a one-hour minimum. License plates accept 3–16 letters, digits, spaces or hyphens and are normalized to uppercase. Space identifiers accept 1–10 letters, digits or hyphens. Capacity must be between 1 and 500; the rate must be positive and finite.

## 2. Software design (class diagrams, application architecture, design patterns)

### 2.1 Application architecture
The application uses a layered structure:
- **Presentation layer:** `ParkingFrame`, implemented with Java Swing.
- **Business layer:** `ParkingService`, which applies parking rules and calculates fees.
- **Persistence layer:** `ParkingRepository`, which executes parameterized SQL.
- **Database setup:** `Database`, which creates the SQLite schema and default settings.
- **Domain model:** `ParkingRecord`, which represents a parking session.
- **Utilities:** `Validation` and `AppLogger`.
- **Data export:** `ExportService`, which creates JSON and CSV files.

The UI calls the service; the service validates input and delegates persistence to the repository. The UI does not contain SQL statements.

### 2.2 Class diagram
The project includes `docs/diagrams/class-diagram.mmd`. The diagram describes the dependencies between `Main`, `ParkingFrame`, `ParkingService`, `ParkingRepository`, `Database`, `ParkingRecord`, `Validation`, `ExportService` and `AppLogger`. The architecture flow is also provided in `docs/diagrams/architecture.mmd`.

### 2.3 Design patterns
The **Repository pattern** isolates SQL operations from business logic. `Database` centralizes connection creation and schema initialization. **Constructor-based dependency injection** supplies a repository to `ParkingService`, which is then supplied to the UI. This reduces coupling and makes service behavior easier to test.

## 3. Software implementation
The implementation uses Java 17, Swing, JDBC, SQLite, Maven, Jackson and JUnit 5. The executable entry point is `com.parkease.Main`.

### 3.1 Version control system and remote repository; development strategy
Git is used for local version control. A suitable workflow is to keep `main` stable, use short-lived feature branches for individual changes, commit small logical units and merge tested work. Example commands:
```bash
git init
git add .
git commit -m "Initial ParkEase Pro implementation"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
The remote URL must be replaced with the student's actual repository. A source ZIP does not contain remote Git history and cannot prove that a remote repository has been created. A GitHub Actions workflow is included at `.github/workflows/maven.yml` to run tests and package the application after a push or pull request.

### 3.2 Application of OOP principles and design patterns
- **Encapsulation:** `ParkingRecord` keeps its fields private and exposes read-only getters. Database access is hidden behind repository methods.
- **Abstraction:** `ParkingService` exposes business operations such as `checkIn`, `checkOut`, `search` and `saveSettings` without exposing SQL to the UI.
- **Inheritance:** `ParkingFrame` extends `JFrame`; the chart is a specialized `JPanel`.
- **Polymorphism:** the chart overrides `paintComponent(Graphics)` and is used through Swing's component hierarchy. Event handlers use listener interfaces.
- **Design patterns:** Repository, centralized database connection creation and constructor-based dependency injection are used.

### 3.3 Documentation tools
The project contains a README, this explanatory note, a requirements-coverage matrix and Mermaid diagrams. Maven can generate Java API documentation:
```bash
mvn javadoc:javadoc
```
The generated HTML files are placed in `target/site/apidocs/`.

### 3.4 Application resources
The SQLite database is stored at `~/.parkease/parkease.db`. Rotating log files are stored under `~/.parkease/logs/`. The schema and default settings are initialized automatically by `Database.initialize()`. English and Arabic resource-bundle files are stored in `src/main/resources/com/parkease/i18n`.

### 3.5 User-defined libraries
The reusable internal modules are organized into packages: `db`, `model`, `repository`, `service`, `ui` and `util`. `ExportService` is a reusable service for data export. External libraries are declared in `pom.xml`: SQLite JDBC, Jackson Databind, Jackson Java Time and JUnit Jupiter. Internal application packages should not be described as separately published third-party libraries.

### 3.6 Logging
`AppLogger` uses `java.util.logging` and a rotating `FileHandler`. Startup failures and check-in/check-out operations are recorded. Logs are stored outside the source repository in the user's application-data directory. Sensitive information should not be written to logs.

### 3.7 Binary serialization, XML, SOAP or JSON serialization
`ExportService` serializes parking records into JSON using Jackson and the Java Time module, so `LocalDateTime` values can be represented. It also exports CSV for spreadsheet applications. JSON is the selected serialization format from the alternatives listed in the assignment; XML and SOAP are not implemented because the project is a local desktop application and does not expose a SOAP service.

### 3.8 Application localization and data internationalization
The project includes English (`Messages.properties`) and Arabic (`Messages_ar.properties`) resource bundles as a localization foundation. The stored timestamps use ISO-8601 date-time strings, avoiding ambiguous locale-specific storage formats. **Current limitation:** most visible Swing labels and dialogs are still hard-coded in English; therefore, this version does not claim that the entire graphical interface is fully localized or switchable. If full UI localization is required for grading, all labels, buttons, messages and dialogs must be routed through the resource bundle and language switching must be tested.

### 3.9 Text processing and regular expressions
`Validation` uses regular expressions to validate license plates and space identifiers. Plate input is trimmed, repeated whitespace is collapsed and letters are converted to uppercase. Owner names are trimmed and checked for length. Prepared SQL statements are used for database operations, so user-entered search text is passed as a parameter rather than concatenated into SQL.

### 3.10 Application deployment and creation of an installation package; Docker technology
The Maven Shade plugin packages application dependencies into an executable JAR. Build and test:
```bash
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```
A Dockerfile is supplied as an optional packaging example. Since Swing requires a graphical display, a container must be configured to access an X11/Wayland display to show the application. Running the JAR directly on a desktop is the intended deployment for this project.

## 4. Unit testing of the software
JUnit 5 tests cover plate normalization and invalid input, space identifier validation, owner-name validation, JSON export, CSV escaping, service-level check-in normalization, rejection of occupied spaces, capacity enforcement and invalid settings. Run:
```bash
mvn clean test
```
The Maven Surefire reports are generated under `target/surefire-reports/`. The test suite must be run on the submission computer; this report does not claim a successful test execution unless the command completes with `BUILD SUCCESS`.

## Conclusion
ParkEase Pro implements a desktop parking workflow using Java, Swing and SQLite. It supports check-in/check-out, fee calculation, record search, capacity and rate settings, occupancy visualization, revenue reporting and JSON/CSV export. Layered architecture, validation, logging, version-control guidance and automated tests support maintainability. Cloud synchronization, authentication, payment processing and a fully localized graphical interface are outside the current implemented scope.

## List of references
1. Oracle. Java Documentation. https://docs.oracle.com/en/java/
2. Oracle. Swing Tutorial. https://docs.oracle.com/javase/tutorial/uiswing/
3. Apache Maven. Maven Guides. https://maven.apache.org/guides/
4. SQLite. SQLite Documentation. https://www.sqlite.org/docs.html
5. Xerial. SQLite JDBC. https://github.com/xerial/sqlite-jdbc
6. FasterXML. Jackson. https://github.com/FasterXML/jackson
7. JUnit. JUnit 5 User Guide. https://junit.org/junit5/docs/current/user-guide/

## Appendix A. Graphic materials
Insert authentic screenshots captured from the running application:
- A1. Main dashboard with KPI cards.
- A2. Vehicle check-in dialog.
- A3. Parking records table and search.
- A4. Live parking map showing available and occupied spaces.
- A5. Seven-day revenue chart.
- A6. UML class diagram from `docs/diagrams/class-diagram.mmd`.

Do not insert invented screenshots or claim that screenshots were captured if they were not. The student should run the application and add the actual screenshots before final submission.

## Appendix B. Program code
The complete program source is included in `src/main/java`. Automated tests are included in `src/test/java`. Main classes are `Main`, `Database`, `ParkingRecord`, `ParkingRepository`, `ParkingService`, `ExportService`, `ParkingFrame`, `Validation` and `AppLogger`. The complete project is supplied as a Maven project, including `pom.xml`, resources and Dockerfile.
