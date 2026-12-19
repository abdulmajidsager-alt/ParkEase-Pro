# Requirements Coverage Review — ParkEase Pro

This matrix compares the supplied course checklist with the contents of this project. “Implemented” means there is corresponding source code; “Partial / student action” identifies work that cannot be completed from a source archive alone or is not fully implemented.

| Checklist item | Status | Evidence / action |
|---|---|---|
| Assignment for the course project | Present | Explanatory note identifies ParkEase Pro as the course project. Replace the personal-information placeholders. |
| Table of contents | Present | Included in DOCX, PDF and Markdown report. |
| Introduction | Present | Explains the parking-management problem and application purpose. |
| 1. Subject area and software requirements | Implemented / documented | Parking-session model, functional/non-functional requirements, business rules and JDK/Maven/desktop requirements are described. |
| 2. Software design: class diagrams, architecture, patterns | Implemented / documented | Layered architecture and Mermaid UML class diagram; Repository pattern, centralized database setup and constructor injection. |
| 3. Software implementation | Present | Java source, resources, Maven build and tests. |
| 3.1 Version control and remote repository; development strategy | Local workflow documented; remote is student action | Git commands and branching/commit strategy are documented. Create the GitHub repository and push the project; this archive cannot create or prove a remote repository. |
| 3.2 OOP principles and design patterns | Implemented / documented | Encapsulation in `ParkingRecord`; abstraction in `ParkingService`; inheritance through Swing classes; polymorphic `paintComponent`; Repository pattern and constructor injection. |
| 3.3 Documentation tools | Present / can be generated | README, explanatory note, Mermaid diagrams and Maven Javadoc goal. Generate Javadoc with `mvn javadoc:javadoc`. |
| 3.4 Application resources | Implemented | SQLite database and rotating logs are created in the user's home directory; English and Arabic resource bundles are included. |
| 3.5 User-defined libraries | Implemented as reusable internal modules | Packages `db`, `model`, `repository`, `service`, `ui` and `util` organize reusable project code. These are internal modules, not a separately published external library. |
| 3.6 Logging | Implemented | `java.util.logging` with rotating file output; startup and parking operations are logged. |
| 3.7 Binary serialization, XML, SOAP or JSON | Implemented via JSON | Jackson JSON export with Java Time support; CSV export is also available. The assignment uses “or”, so JSON is the selected serialization format; XML/SOAP are not claimed. |
| 3.8 Localization and data internationalization | Partial | English and Arabic resource bundles exist, but most Swing labels and dialogs are currently hard-coded in English. The UI is not yet fully switchable/bilingual. |
| 3.9 Text processing and regular expressions | Implemented | `Validation` uses regex for plate and space IDs, trims and normalizes input, and validates owner-name length. |
| 3.10 Deployment, installation package, Docker | Implemented with GUI caveat | Maven Shade builds an executable JAR; Dockerfile is included. Swing requires display forwarding inside a container; desktop JAR is the intended deployment. |
| 4. Unit testing | Implemented | JUnit 5 tests cover validation, JSON/CSV export, check-in normalization, occupied-space rejection, capacity rejection and settings validation. |

## Verification status

Maven is not installed in the preparation environment used for this archive, so a fresh `mvn clean test` and `mvn package` run could not be completed here. Run these commands locally before submission. Do not report a passing build unless Maven prints `BUILD SUCCESS`.

## Student submission actions

1. Replace `[Write your name]`, `[Write instructor name]`, `[Write institution]` and `[Submission date]` in the report.
2. Run `mvn clean test` and `mvn package` using JDK 17+ and Maven 3.9+.
3. Launch the generated JAR and capture authentic screenshots of the dashboard, check-in, records/search, live map and analytics. Add them to Appendix A.
4. Create your GitHub repository, push the project, and add the actual repository URL to the report/README if your instructor requires it.
5. If criterion 3.8 is graded as full graphical-interface localization, translate every visible label/dialog and implement/test language switching. Current resource bundles alone do not prove a fully localized UI.
