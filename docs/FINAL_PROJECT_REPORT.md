# Digital Museum & Artifact Management System (DEMEUS)
## Software Construction Lab — Final Project Report

**Team:** Urooj Fatima and Sumeet Kumar  
**Application:** Java 17, JavaFX, Maven, local JSON persistence

### 1. Overview and implemented scope
DEMEUS is a local-first desktop application for maintaining a small museum's artifact collection. It supports artifact registration and maintenance, category/era/condition filtering, exhibition curation, preservation-priority recommendations, collection summaries and local persistence. The application remains within the proposal's scope: no database, cloud synchronization, web/mobile client or AI identification is introduced.

### 2. Architecture and design decisions
The application separates JavaFX presentation (`ui`), domain objects (`model`), use-case/business logic (`service`), and persistence contracts/implementations (`repository`). Artifact and exhibition repositories isolate storage from services. JSON is the selected local format. Required values, unique artifact IDs and acquisition years are validated in the service layer; storage failures are represented by a dedicated runtime exception and surfaced to the UI.

**SOLID and patterns:** SRP is applied by separating search, reporting, preservation and persistence responsibilities. OCP is demonstrated by preservation strategy implementations behind `PreservationStrategy`. Strategy selects Low/Medium/High/Urgent recommendations from recorded condition. Factory creates the appropriate artifact subtype. Observer exposes collection-change events to presentation subscribers. Adapter encapsulates Gson/file operations behind a reusable JSON API. Singleton is limited to shared application settings and the common local data directory.

### 3. Refactoring and static analysis
The project separates business rules from JavaFX controls and isolates JSON access. The `ArtifactService` validation/update flow and JSON adapter have explicit failure paths. Run PMD/CPD and SonarQube/SonarCloud to identify and document at least ten genuine code smells. Complete this table from measured tool output; do not estimate values.

| Metric | Before refactoring | After refactoring | Evidence |
|---|---:|---:|---|
| PMD violations | [measure] | [measure] | [attach report] |
| Duplicate-code findings | [measure] | [measure] | [attach report] |
| Maintainability / reliability findings | [measure] | [measure] | [Sonar report] |
| Refactored smells (minimum 10) | [list actual items] | Resolved / accepted with reason | [PR/commit links] |

### 4. Testing and quality assurance
JUnit 5 tests cover preservation strategy variants, artifact validation, duplicate IDs, observer notification, search/filter combinations, exhibition assignment/removal and JSON persistence after repository recreation. Mockito isolates service tests from repository implementations. Parameterized tests exercise each preservation condition. JaCoCo generates line coverage and Maven verification enforces a 70% combined service/repository line-coverage threshold. Checkstyle and PMD run as part of Maven verification. Enter the actual execution results below after running the build.

| Evidence | Actual result |
|---|---|
| `mvn clean verify` | [PASS/FAIL + date] |
| JUnit tests | [passed / failed / skipped] |
| JaCoCo line coverage | [actual %] |
| Checkstyle | [actual result] |
| PMD / CPD | [actual findings] |
| Docker build | [PASS/FAIL] |
| GitHub Actions | [run URL] |

### 5. CI/CD, collaboration and retrospective
GitHub Actions verifies the Maven build, tests and quality gates, uploads reports, and builds the Docker image. The team workflow uses issues, feature branches, reviewed pull requests and a protected main branch. Record actual board/PR/release links here. Docker validates the Java 17 packaged application; because the product is a JavaFX desktop GUI, interactive runtime requires a display server.

**Member contributions:** Urooj Fatima — [record actual tasks and PRs]. Sumeet Kumar — [record actual tasks and PRs].  
**Retrospective:** [record what went well, what was difficult, and 2–3 specific actions for the next iteration].

### 6. Conclusion
DEMEUS provides a maintainable desktop workflow for museum artifact records and exhibitions while demonstrating layered design, SOLID-oriented responsibilities, design patterns, defensive validation and automated quality practices. Final marks evidence depends on real test/coverage results, code-smell measurements, GitHub collaboration history and the team's live demonstration; these are intentionally left as measured evidence rather than fabricated claims.
