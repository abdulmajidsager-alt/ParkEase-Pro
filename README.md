# ParkEase Pro — Java Parking Management System

A desktop parking-management application built with Java 17, Swing, Maven and SQLite. It extends the uploaded ParkEase starter (SQLite `parking_records`, Java 17 Maven build) with a layered design, configurable capacity/rates, validation, logging, JSON export, tests and deployment guidance.

## Requirements
- JDK 17+
- Maven 3.9+
- Windows, macOS or Linux with a graphical desktop

## Run
```bash
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```
The shaded JAR includes SQLite JDBC and Jackson. The application creates its database automatically at `~/.parkease/parkease.db`; logs are written to `~/.parkease/`.

## Main features
- Vehicle check-in with plate, owner and parking-space validation.
- Vehicle check-out and automatic fee calculation (started hours are rounded up; minimum charge is one hour).
- Live search by plate, owner or space; session history; deletion with confirmation.
- Dashboard with occupancy, today's revenue and current hourly rate.
- Configurable capacity and hourly rate.
- JSON export of parking records.
- SQLite persistence, indexes, active-space uniqueness constraint and prepared SQL statements.
- Application logging and automated unit tests.

## Default business rules
- Initial capacity: 20 spaces.
- Initial hourly rate: USD 2.00 (configurable in Settings).
- Fees: `ceil(parked minutes / 60) × hourly rate`, minimum one billable hour.
- Plate format: 3–16 characters from A–Z, 0–9, spaces and hyphens; normalized to uppercase.
- Parking-space IDs: 1–10 letters, digits or hyphens.

## Project structure
```text
src/main/java/com/parkease/
  Main.java                 application entry point
  db/Database.java          SQLite setup and connection factory
  model/ParkingRecord.java  domain entity
  repository/               persistence layer
  service/                  business rules and JSON interchange
  ui/ParkingFrame.java      Swing desktop interface
  util/                     validation and logging
src/main/resources/          localization resource bundles
src/test/java/               JUnit tests
docs/                        course explanatory note
```

## Importing the supplied starter database
Back up your existing `parkease.db` first. ParkEase Pro uses the same core `parking_records` table columns as the supplied starter. Copy the database to `~/.parkease/parkease.db` before first launch. The application adds missing settings/indexes and uses `PARKED` / `COMPLETED` status values. If your old database uses different status labels, make a backup and normalize them before launch.

## Docker
Build with `docker build -t parkease-pro .`. This is a Swing desktop app, so a graphical display must be forwarded to the container; see `docs/EXPLANATORY_NOTE.md`. For ordinary desktop use, run the JAR directly instead.

## Version-control workflow
Use Git branches (`main`, `develop`, `feature/<name>`), small commits, pull requests, and tags such as `v2.0.0`. Never commit database files, credentials or logs. Back up the SQLite database separately.

## Known boundaries
This is a local single-workstation desktop application, not a multi-user network service. It does not include payment-gateway integration, cloud synchronization, user accounts/roles or remote administration. Those require infrastructure and security decisions and should not be represented as already implemented.
