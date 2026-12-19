# ParkEase Pro

A Java 17 desktop parking-management application built with Swing, SQLite, JDBC and Maven.

## Features
- Vehicle check-in and check-out with validation.
- Prevention of duplicate active use of a parking space.
- Facility-capacity checks and configurable hourly rate.
- Automatic fee calculation (rounded up to whole hours, one-hour minimum).
- Searchable parking history and active-session view.
- Live parking-space map, occupancy dashboard and seven-day revenue chart.
- JSON and CSV export.
- SQLite persistence, rotating application logs and JUnit 5 tests.

## Requirements
- JDK 17 or newer.
- Apache Maven 3.9 or newer.
- A desktop environment capable of displaying Java Swing windows.

## Build, test and run

Windows PowerShell:
```powershell
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```

macOS/Linux:
```bash
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```

The database is created at `~/.parkease/parkease.db`; rotating logs are stored in `~/.parkease/logs/`.
The default capacity is 20 spaces and the default rate is USD 2.00/hour.

## Project structure
```text
src/main/java/com/parkease/
  Main.java
  db/                 SQLite connection and schema initialization
  model/              ParkingRecord domain model
  repository/         SQL persistence operations
  service/            Parking rules and fee calculation
  ui/                 Swing user interface
  util/               Validation and logging
src/main/resources/   English and Arabic resource bundles
src/test/java/        JUnit 5 unit tests
docs/                 Explanatory note, coverage matrix and UML diagrams
```

## Course-assignment documentation
- `Explanatory-Note-ParkEase-Pro.docx` and `.pdf`: report suitable for completing and submitting after replacing student/instructor/institution/date placeholders.
- `docs/EXPLANATORY_NOTE.md`: editable Markdown source of the report.
- `docs/REQUIREMENTS-COVERAGE.md`: criterion-by-criterion status and evidence.
- `docs/diagrams/`: Mermaid class and architecture diagrams.

## Localization note
English and Arabic Java resource bundles are included under `src/main/resources/com/parkease/i18n`. In this version, the bundles demonstrate localized application messages, while most Swing screen labels and dialogs remain English. Do not describe the entire graphical interface as fully translated unless you complete and test that work.

## GitHub / GitLab
A ZIP archive does not contain the remote repository or its commit history. Create an empty repository under your own account, then run:
```bash
git init
git add .
git commit -m "Initial ParkEase Pro course project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the URL with your actual repository URL. Never upload personal database files, credentials or logs.

## Docker
A Dockerfile is provided for packaging. Since the application is a Swing desktop GUI, a container needs access to a graphical display server; the ordinary executable JAR is the recommended way to run it on a student's desktop.

## Javadoc
Generate API documentation with:
```bash
mvn javadoc:javadoc
```
Output is placed under `target/site/apidocs/`.
