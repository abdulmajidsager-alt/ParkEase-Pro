# ParkEase Pro
Java 17 / Swing / SQLite / Maven parking management desktop application with a refreshed modern dashboard, dark navigation sidebar, KPI cards, quick actions, live parking map, activity table and revenue chart.

## Requirements
JDK 17+, Maven 3.9+, desktop OS with graphical environment.

## Build and run
```bash
mvn clean test
mvn package
java -jar target/parkease-pro-2.0.0.jar
```
Database: `~/.parkease/parkease.db`. Logs: `~/.parkease/logs/`.

## Features
Vehicle check-in/out, validation, automatic hourly fee calculation, occupancy dashboard, searchable history, capacity/rate settings, live parking-space map, seven-day revenue chart, JSON/CSV export, SQLite persistence and JUnit tests.

Default capacity is 20 and default hourly price is USD 2. Fees are `ceil(parked minutes / 60) × hourly rate`, minimum one hour. This is a single-workstation application; cloud sync, authentication and payment gateway integration are not included.

Open the folder as a Maven project in IntelliJ IDEA, or run the commands above.
