# DEMEUS — Digital Museum & Artifact Management System

DEMEUS is a Java 17 / JavaFX desktop application for a small museum or cultural organization. It manages artifact records, historical details, collection search, exhibitions, preservation-priority recommendations and collection summaries. The existing visual identity and local-first desktop experience are retained.

## Requirements
- JDK 17 or later
- Apache Maven 3.9+
- IntelliJ IDEA (recommended)
- Docker (optional, for the container build)

## Build, test and run
```bash
mvn clean test                 # JUnit 5 tests
mvn verify                     # tests + Checkstyle + PMD + JaCoCo gate + package
mvn javafx:run                 # launch JavaFX desktop UI
java -jar target/demeus-museum-1.0.0.jar  # executable packaged application
```
Open the project folder containing `pom.xml` in IntelliJ and select JDK 17. The first Maven build needs internet access to download dependencies.

## Features mapped to the proposal
- Artifact create/read/update/delete, required-field validation and unique IDs.
- Artifact categories: paintings, sculptures, coins, pottery and manuscripts.
- Search by ID/name; filters by category, era and condition.
- Exhibition creation, artifact assignment and removal.
- Preservation priorities: Good/Stable → Low; Minor Damage → Medium; Damaged → High; Critical → Urgent.
- Collection totals, category/condition/priority summaries and preservation watch.
- Settings/About and local JSON storage; no database or cloud service.

## Architecture and patterns
- `model`: artifact hierarchy, exhibition and enums (domain layer).
- `ui`: JavaFX presentation; service classes own business operations.
- `service`: artifact, exhibition, search, report and preservation use cases.
- `repository`: repository interfaces and JSON implementations.
- `factory`: category-to-model construction (Factory).
- `strategy`: independently replaceable preservation policies (Strategy/OCP).
- `observer`: collection change notifications (Observer).
- `repository/JsonFileAdapter`: isolates JSON serialization and file access (Adapter).
- `config/AppSettings`: one shared local configuration object (Singleton, justified for app-wide path).

The class diagram source is `docs/class-diagram.puml`.

## Data storage
Runtime data is stored in `data/artifacts.json` and `data/exhibitions.json`. Back up the `data` directory before replacing the project. The JSON adapter creates missing parent directories and reports read/write failures through `DataStorageException`.

## Automated quality checks
- JUnit 5: unit, parameterized, Mockito-based service tests and JSON repository integration tests.
- JaCoCo: HTML/XML report at `target/site/jacoco/`; `mvn verify` enforces a 70% combined service/repository line-coverage threshold.
- Checkstyle: project rules in `config/checkstyle.xml`, enforced during `verify`.
- PMD/CPD: static analysis and duplicate-code reports during `verify` (findings are reported without failing the build).
- SonarQube/SonarCloud: configuration in `sonar-project.properties`; add `SONAR_TOKEN` as a GitHub Actions secret and configure the project key/organization before enabling hosted analysis.

Reports are generated locally under `target/` and uploaded by GitHub Actions. Do not claim a coverage percentage or clean Sonar result until the command/workflow has actually completed successfully.

## Docker
```bash
docker build -t demeus:1.0.0 .
```
DEMEUS is a desktop JavaFX application, not a headless web service. To display the GUI from a container, provide a compatible desktop display server and pass the appropriate `DISPLAY` and X11 socket permissions. Docker build validates the Java 17 build/package in a container; headless environments cannot interact with the GUI.

## Git and Agile submission evidence
Use feature branches and small, focused commits. Open pull requests against `main`, request a teammate review, link each PR to a GitHub issue, and merge only after CI passes. Protect `main` in GitHub repository settings (require PR review and status checks); this cannot be enabled from a ZIP archive. Use GitHub Projects with the columns **Backlog → Ready → In Progress → Review → Done**. Suggested issue/PR templates are in `.github/`.

Suggested release process: after the real PR/CI evidence is complete, create annotated tag `v1.0.0`. The supplied ZIP does not contain Git history, GitHub PR reviews, board history or a published release; these must be created in the team's GitHub repository and must not be fabricated.

## Submission evidence checklist
See `docs/ASSESSMENT_EVIDENCE.md` for the R1–R8 evidence matrix, demo sequence and remaining manual GitHub actions. `docs/FINAL_PROJECT_REPORT.md` is a concise report template based on the implemented structure; replace the marked evidence placeholders with actual measured results and team retrospective before submission.
