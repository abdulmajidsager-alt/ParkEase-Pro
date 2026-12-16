# ParkEase Pro — Explanatory Note
**Course project:** Java Parking Management System  
**Version:** 2.0.0  
**Student:** [Write your name]  
**Instructor:** [Write instructor name]  
**Institution:** [Write institution]  
**Date:** [Submission date]

## Assignment for the course project
ParkEase Pro is a desktop application for managing a small parking facility. It records vehicle arrivals and departures, assigns parking spaces, calculates parking fees and stores session history in SQLite.

## Table of contents
1. Introduction
2. Overview and description of the subject area; software requirements
3. Software design (class diagrams, architecture, design patterns)
4. Software implementation
   - 4.1 Version control and development strategy
   - 4.2 OOP principles and design patterns
   - 4.3 Documentation tools
   - 4.4 Application resources
   - 4.5 User-defined libraries
   - 4.6 Logging
   - 4.7 Serialization and data interchange
   - 4.8 Localization and internationalization
   - 4.9 Text processing and regular expressions
   - 4.10 Deployment, installation package and Docker
5. Unit testing
6. Conclusion
7. References
8. Appendix A. Graphic materials
9. Appendix B. Program code

## Introduction
Parking facilities need reliable records of vehicles, occupied spaces, arrival/departure times and payments. Manual records are difficult to search and may produce inconsistent calculations. ParkEase Pro provides a graphical workflow for registering vehicles, checking them out and managing records. It demonstrates object-oriented design, persistence, validation, logging, serialization, deployment and testing.

## 1. Overview and description of the subject area; software requirements
### 1.1 Subject area
A parking session contains an ID, vehicle plate, owner, space identifier, check-in timestamp, optional check-out timestamp, fee and status. `PARKED` means active; `COMPLETED` means the vehicle has left.
### 1.2 Functional requirements
- Register vehicles and assign spaces.
- Prevent duplicate active occupancy of a space.
- Check out vehicles and calculate fees.
- Search history by plate, owner or space.
- Display occupancy, revenue and parking-space status.
- Configure capacity and hourly rate.
- Export records to JSON and CSV.
### 1.3 Non-functional requirements
The application should be easy to use, preserve data, validate input, use parameterized SQL, log important operations and separate presentation from business logic.
### 1.4 Software requirements
JDK 17+, Maven 3.9+, Windows/macOS/Linux with a graphical desktop. SQLite is embedded and requires no separate server.
### 1.5 Business rules
Initial capacity: 20 spaces. Initial hourly price: USD 2.00. Fee formula: `ceil(parked minutes / 60) × hourly rate`, with a one-hour minimum. Plates accept 3–16 letters, digits, spaces or hyphens and are normalized to uppercase. Space IDs accept 1–10 letters, digits or hyphens.

## 2. Software design
### 2.1 Architecture
The application follows a layered architecture:
- Presentation: `ParkingFrame` (Swing).
- Business logic: `ParkingService`.
- Persistence: `ParkingRepository`.
- Database setup: `Database`.
- Domain model: `ParkingRecord`.
- Utilities: `Validation`, `AppLogger`.
- Data interchange: `ExportService`.
The UI calls the service; the service coordinates validation and business rules; the repository executes prepared SQL statements.
### 2.2 UML class diagram
```mermaid
classDiagram
 Main --> Database
 Main --> ParkingService
 Main --> ParkingFrame
 ParkingFrame --> ParkingService
 ParkingFrame --> ExportService
 ParkingService --> ParkingRepository
 ParkingService --> Validation
 ParkingRepository --> Database
 ParkingRepository ..> ParkingRecord
```
### 2.3 Design patterns
Repository isolates database operations. `Database` centralizes connection creation and schema initialization. Constructor injection supplies the service to the UI, reducing coupling and improving testability.

## 3. Software implementation
The implementation uses Java 17, Swing, JDBC, SQLite, Maven, Jackson and JUnit 5.

### 3.1 Version control system and remote repository; development strategy
Git is the recommended version control system. Use `main` for stable releases, `develop` for integration and short-lived `feature/*` branches for tasks. Commit small, descriptive changes and review before merging. Example:
```bash
git init
git add .
git commit -m "Initial ParkEase Pro implementation"
git branch -M main
git remote add origin <your-repository-url>
git push -u origin main
```
Do not commit databases, logs, credentials or personal data. `.gitignore` excludes generated output, IDE files and local database files.

### 3.2 Application of OOP principles and design patterns
**Encapsulation:** `ParkingRecord` fields are private and final, exposed through getters. Repository details are hidden behind methods.  
**Abstraction:** `ParkingService` provides operations such as `checkIn`, `checkOut`, `search` and `saveSettings` without exposing SQL to the UI.  
**Inheritance:** `ParkingFrame` extends `JFrame`; the revenue chart is a specialized `JPanel`.  
**Polymorphism:** the chart overrides `paintComponent` and is used through the `JPanel` type. Swing listeners use interface-based callback handling.  
**Patterns:** Repository, centralized connection factory and constructor-based dependency injection are applied.

### 3.3 Documentation tools
`README.md` describes setup and execution. Maven dependency declarations and Java naming conventions support maintainability. Javadoc can be generated with `mvn javadoc:javadoc`.

### 3.4 Application resources
The database is stored at `~/.parkease/parkease.db`; logs are stored at `~/.parkease/logs`. Resource bundles are in `src/main/resources/com/parkease/i18n`. SQLite schema and default settings are initialized automatically.

### 3.5 User-defined libraries
Application code is organized into `db`, `model`, `repository`, `service`, `ui` and `util` packages. External Maven dependencies are SQLite JDBC, Jackson Databind, Jackson Java Time and JUnit Jupiter.

### 3.6 Logging
`AppLogger` uses `java.util.logging` and rotating log files. Startup errors, check-in and check-out operations are recorded. Sensitive information should not be placed in logs.

### 3.7 Binary serialization, XML, SOAP or JSON serialization
`ExportService` serializes parking records into JSON using Jackson and also exports CSV for spreadsheet tools. SQLite stores operational data relationally. XML and SOAP are not implemented because this desktop application does not expose a web service; they are outside the current scope.

### 3.8 Application localization and data internationalization
English and Arabic Java resource bundles are supplied as a starting point. Current visible UI labels are primarily English; a fully translated interface would route every label through `ResourceBundle`. ISO-8601 timestamps are stored to avoid ambiguous date formats.

### 3.9 Text processing and regular expressions
`Validation` uses regular expressions for plate and parking-space formats. Plate text is trimmed, whitespace is normalized and letters are converted to uppercase. Owner names are checked for length. SQL statements use parameters rather than concatenating user input.

### 3.10 Application deployment and creation of an installation package; Docker technology
Build and test:
```bash
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```
The Maven Shade plugin packages dependencies into an executable JAR. Docker packaging is provided as an optional demonstration. Since Swing requires a graphical display, a container needs access to an X11/Wayland display to show the UI; running the JAR directly is recommended for ordinary desktop use.

## 4. Unit testing of the software
JUnit 5 tests cover plate normalization, invalid plates, valid and invalid space IDs, and owner-name trimming. Run `mvn test`. These are validation unit tests; database integration tests should be added for full persistence workflows. Include actual test output from the machine used for submission; this note does not claim unverified test results.

## Conclusion
ParkEase Pro implements a practical single-workstation parking workflow with Java 17, Swing and SQLite. It supports vehicle check-in/out, fee calculation, searching, settings, occupancy display, revenue reporting and JSON/CSV export. Layered architecture, validation, logging and automated tests improve maintainability. Cloud synchronization, payment processing and user authentication are not included.

## References
1. Oracle, Java Documentation: https://docs.oracle.com/en/java/
2. Oracle, Swing Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
3. Apache Maven Documentation: https://maven.apache.org/guides/
4. SQLite Documentation: https://www.sqlite.org/docs.html
5. Xerial SQLite JDBC: https://github.com/xerial/sqlite-jdbc
6. FasterXML Jackson: https://github.com/FasterXML/jackson
7. JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/

## Appendix A. Graphic materials
Add authentic screenshots captured after running the application:
- A1 Main dashboard.
- A2 Vehicle check-in dialog.
- A3 Activity table and search.
- A4 Live parking map.
- A5 Revenue chart.
- A6 UML class diagram (Section 2.2).
Screenshots should come from the actual running program, not illustrative mockups.

## Appendix B. Program code
The complete Java source is included in `src/main/java` and automated tests in `src/test/java`. Main classes: `Main`, `Database`, `ParkingRecord`, `ParkingRepository`, `ParkingService`, `ExportService`, `ParkingFrame`, `Validation` and `AppLogger`.
