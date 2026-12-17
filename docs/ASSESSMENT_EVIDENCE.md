# Assessment rubric evidence and submission checklist

This checklist distinguishes files supplied in this project from activities that require the team's real GitHub account, execution environment or instructor review.

| Rubric | What the project contains | Evidence still to capture / complete |
|---|---|---|
| R1 Git & Agile (2) | Branch/PR templates and documented workflow | Create issues and GitHub Project board; make atomic commits on feature branches; obtain 3+ genuine reviewed PRs; protect `main`; link PRs to issues; create annotated `v1.0.0` tag. A ZIP cannot contain authentic hosted review evidence. |
| R2 Setup, GUI & layers (3) | JavaFX app, model/service/repository/UI separation, Maven, Checkstyle, executable-JAR configuration, UML source | Run `mvn clean verify`, `java -jar target/demeus-museum-1.0.0.jar`; compare rendered UML to final code; capture UI screenshots. |
| R3 SOLID & patterns (3) | Factory, Strategy, Observer, Adapter, Singleton; SRP/OCP separation | In viva, explain the problem each pattern solves and show the related classes; record any final SOLID refactor. |
| R4 Refactoring & analysis (3) | Separated responsibilities, defensive service validation, custom exceptions, PMD configuration | Record 10+ actual before/after code-smell examples in a green test-driven sequence; attach measured PMD/Sonar metrics. Do not invent metrics. |
| R5 Defensive coding (2) | Required-field/year/duplicate-ID checks; custom validation/storage exceptions; safe JSON writes; UI error dialogs | Test malformed files, invalid form values and storage permission/path failures; capture logs/dialogs. |
| R6 Testing (3) | JUnit 5, parameterized preservation tests, Mockito service tests, JSON persistence integration tests, JaCoCo 70% gate | Run tests and confirm actual JaCoCo report reaches 70% line coverage. Add regression tests for any newly fixed defects. Keep red/green/refactor history in commits/PRs. |
| R7 CI/CD & Docker (2) | GitHub Actions workflow runs Maven verification and Docker build; Dockerfile builds Java 17 app | Push workflow to GitHub and capture successful Actions run and successful `docker build`; GUI runtime needs a display server. Configure Sonar secret for hosted analysis. |
| R8 Demo, review & viva (2) | Demo sequence and pattern notes in this document/report | Both members must rehearse and explain their own code; conduct review and record retrospective actions/contributions. |

## Recommended demo sequence
1. Launch the JavaFX application and show the dashboard metrics.
2. Add an artifact; demonstrate required-field and duplicate-ID validation.
3. Search by ID/name and combine category, era and condition filters.
4. Edit and delete an artifact (show the confirmation dialog).
5. Create an exhibition; assign and remove an artifact.
6. Change/view preservation condition outcomes and show the preservation watch.
7. Open collection reports and Settings/About; close and reopen to demonstrate JSON persistence.
8. Show the class diagram, pattern implementations, tests, JaCoCo report, Checkstyle/PMD output, GitHub Actions and Docker build.

## Required final evidence folder
- Screenshots: dashboard, collection, add/edit dialog, exhibitions, reports, settings/about.
- `mvn clean verify` console output and `target/site/jacoco/index.html` / `jacoco.xml`.
- Checkstyle and PMD reports; SonarQube/SonarCloud report if configured.
- GitHub Project board screenshot, issue list, 3+ merged reviewed PR links, protected-main settings, Actions run and `v1.0.0` release/tag.
- Docker build output.
- Final four-page maximum report with measured before/after metrics, test counts/coverage, retrospective and member contributions.
