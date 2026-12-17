# DEMEUS — Digital Museum & Artifact Management System

**Java 17 | JavaFX 21 | Maven | JUnit 5 | JaCoCo | Docker**

A desktop-based system for managing historical artifacts, museum collections, exhibitions and preservation priorities.

---

## 01. Application Preview

![DEMEUS Application Dashboard](docs/screenshots/dashboard.png)

*DEMEUS Application Dashboard*

---

## 02. Technology Stack

| Layer | Technology | Purpose |
|---|---|---|
| Programming Language | Java 17 | Core application logic |
| Desktop Framework | JavaFX 21 | Graphical user interface |
| Build Tool | Apache Maven | Build and dependency management |
| Unit Testing | JUnit 5 | Automated testing |
| Mocking | Mockito 5 | Dependency isolation |
| Coverage | JaCoCo 0.8.12 | Code coverage analysis |
| Code Standards | Checkstyle | Coding conventions |
| Static Analysis | PMD / CPD | Code quality and duplication |
| Containerization | Docker | Reproducible build environment |
| CI/CD | GitHub Actions | Automated verification |
| Data Storage | JSON | Local data persistence |

---

## 03. System Architecture

```mermaid
flowchart TD
    UI["JavaFX Presentation Layer"]
    SERVICE["Service Layer"]
    FACTORY["Artifact Factory"]
    STRATEGY["Preservation Strategy"]
    OBSERVER["Observer Notifications"]
    REPO["Repository Interfaces"]
    ADAPTER["JSON File Adapter"]
    DATA[("JSON Data Files")]

    UI --> SERVICE
    SERVICE --> FACTORY
    SERVICE --> STRATEGY
    SERVICE --> OBSERVER
    SERVICE --> REPO
    REPO --> ADAPTER
    ADAPTER --> DATA
```

### Layer Responsibilities

| Layer | Package | Responsibility |
|---|---|---|
| Presentation | `com.demeus.ui` | JavaFX screens and user interactions |
| Application | `com.demeus.app` | Application initialization |
| Configuration | `com.demeus.config` | Shared application settings |
| Domain | `com.demeus.model` | Artifact models, categories and conditions |
| Business Logic | `com.demeus.service` | CRUD, search, exhibitions and reports |
| Persistence | `com.demeus.repository` | Repository contracts and JSON storage |
| Object Creation | `com.demeus.factory` | Category-based artifact construction |
| Policies | `com.demeus.strategy` | Preservation policies |
| Notifications | `com.demeus.observer` | Collection change notifications |

---

## 04. Implemented Design Patterns

| Design Pattern | Implementation | Technical Responsibility |
|---|---|---|
| Singleton | `AppSettings` | Single shared configuration instance |
| Factory | `ArtifactFactory` | Creates artifact objects by category |
| Strategy | `PreservationStrategy` | Separates preservation policies |
| Observer | `CollectionObserver` | Notifies UI about collection changes |
| Adapter | `JsonFileAdapter` | Isolates JSON serialization and file operations |

### Pattern Interaction

```mermaid
flowchart TD
    APP["Application"]
    SETTINGS["AppSettings<br/>Singleton"]
    SERVICE["ArtifactService"]
    FACTORY["ArtifactFactory"]
    STRATEGY["PreservationStrategy"]
    OBSERVER["CollectionObserver"]
    ADAPTER["JsonFileAdapter"]
    STORAGE[("JSON Storage")]

    APP --> SETTINGS
    APP --> SERVICE
    SERVICE --> FACTORY
    SERVICE --> STRATEGY
    SERVICE --> OBSERVER
    SERVICE --> ADAPTER
    ADAPTER --> STORAGE
```

---

## 05. Functional Modules

| Module | Operations | Implementation |
|---|---|---|
| Artifact Management | Create, Read, Update, Delete | `ArtifactService` |
| Artifact Search | Search by ID and name | `SearchService` |
| Category Filtering | Painting, Sculpture, Coin, Pottery, Manuscript | Artifact categories |
| Condition Tracking | Monitor artifact condition | `Condition` |
| Exhibition Management | Create, assign and remove artifacts | `ExhibitionService` |
| Preservation | Calculate preservation priority | `PreservationService` |
| Collection Reports | Totals and category/condition summaries | `ReportService` |
| Data Persistence | Read and write JSON files | JSON repositories |

### Artifact Categories

| Category | Model Type |
|---|---|
| Painting | `Painting` |
| Sculpture | `Sculpture` |
| Coin | `Coin` |
| Pottery | `BasicArtifact` |
| Manuscript | `BasicArtifact` |

---

## 06. Preservation Priority Logic

| Artifact Condition | Preservation Priority |
|---|---|
| Good / Stable | Low |
| Minor Damage | Medium |
| Damaged | High |
| Critical | Urgent |

### Preservation Evaluation Flow

```mermaid
flowchart TD
    START(["Artifact Selected"])
    CHECK["Evaluate Artifact Condition"]
    GOOD["Good / Stable"]
    MINOR["Minor Damage"]
    DAMAGED["Damaged"]
    CRITICAL["Critical"]

    LOW["LOW Priority"]
    MEDIUM["MEDIUM Priority"]
    HIGH["HIGH Priority"]
    URGENT["URGENT Priority"]

    START --> CHECK
    CHECK --> GOOD --> LOW
    CHECK --> MINOR --> MEDIUM
    CHECK --> DAMAGED --> HIGH
    CHECK --> CRITICAL --> URGENT
```

---

## 07. Data Persistence

| File | Purpose |
|---|---|
| `data/artifacts.json` | Stores artifact records |
| `data/exhibitions.json` | Stores exhibition records |

### Storage Flow

```mermaid
flowchart TD
    USER["User Action"]
    SERVICE["Service Layer"]
    REPOSITORY["Repository"]
    ADAPTER["JSON File Adapter"]
    FILE[("Local JSON File")]
    UPDATED["Updated Application Data"]

    USER --> SERVICE
    SERVICE --> REPOSITORY
    REPOSITORY --> ADAPTER
    ADAPTER --> FILE
    FILE --> ADAPTER
    ADAPTER --> UPDATED
```

### Storage Features

- Local-first storage.
- No external database server required.
- JSON serialization and deserialization.
- Missing parent directories are created when required.
- Storage failures are handled through `DataStorageException`.

---

## 08. Testing & Code Coverage

| Testing Component | Framework / Tool | Purpose |
|---|---|---|
| Unit Testing | JUnit 5 | Validate individual components |
| Service Testing | JUnit + Mockito | Test business operations |
| Repository Testing | JUnit 5 | Validate JSON persistence |
| Factory Testing | JUnit 5 | Verify artifact construction |
| UI Testing | JavaFX + JUnit | Verify application initialization |
| Coverage Analysis | JaCoCo | Measure executed code |

### Coverage Status

| Metric | Result |
|---|---|
| Latest reported overall coverage | 71% |
| Configured JaCoCo minimum | 70% |
| Threshold comparison | Above configured minimum |

> 71% is the latest locally reported result, not a live GitHub Actions result.

### Generate Coverage Report

```powershell
mvn clean test
mvn jacoco:report
Start-Process .\target\site\jacoco\index.html
```

---

## 09. Code Quality Gates

| Tool | Validation |
|---|---|
| Checkstyle | Formatting and coding conventions |
| PMD | Potential code-quality issues |
| CPD | Duplicate code detection |
| JaCoCo | Code coverage threshold |
| Maven Surefire | Automated test execution |

### Full Verification

```powershell
mvn clean verify
```

Reports are generated under the Maven `target/` directory.

---

## 10. CI/CD Pipeline

Workflow file: `.github/workflows/maven.yml`

### Pipeline Architecture

```mermaid
flowchart TD
    START["Git Push / Pull Request"]
    CHECKOUT["Checkout Repository"]
    JAVA["Configure Java 17"]
    BUILD["Maven Clean Verify"]
    TEST["JUnit + Checkstyle + PMD + JaCoCo"]
    REPORT["Upload Quality Reports"]
    DOCKER["Build Docker Image"]
    SONAR["Optional SonarCloud Analysis"]
    END(["Verification Complete"])

    START --> CHECKOUT
    CHECKOUT --> JAVA
    JAVA --> BUILD
    BUILD --> TEST
    TEST --> REPORT
    REPORT --> DOCKER
    DOCKER --> SONAR
    SONAR --> END
```

### Workflow Configuration

| Stage | Configuration |
|---|---|
| Trigger | Push to `main` / `develop` |
| Pull Requests | Target `main` |
| Java Environment | Temurin 17 |
| Build Command | `mvn --batch-mode clean verify` |
| Reports | JaCoCo, PMD, Checkstyle and JAR |
| Container Build | Docker |
| Optional Analysis | SonarCloud |

> Workflow execution must be verified in the GitHub Actions tab after pushing the repository.

---

## 11. Docker

### Build Image

```powershell
docker build -t demeus:1.0.0 .
```

### Verify Image

```powershell
docker images
```

DEMEUS is a JavaFX desktop application. Docker build validates the application build and packaging. Displaying its graphical interface from a container requires a compatible desktop display server.

---

## 12. Project Structure

```text
Museum_project/
│
├── .github/
│   ├── ISSUE_TEMPLATE/
│   ├── workflows/
│   │   └── maven.yml
│   └── pull_request_template.md
│
├── config/
│   └── checkstyle.xml
│
├── data/
│   ├── artifacts.json
│   └── exhibitions.json
│
├── docs/
│   ├── screenshots/
│   │   ├── README.md
│   │   └── dashboard.png
│   │
│   ├── class-diagram.puml
│   ├── ASSESSMENT_EVIDENCE.md
│   ├── ASSESSMENT_RUBRIC.md
│   ├── BUILD_VALIDATION.md
│   ├── FINAL_PROJECT_REPORT.md
│   └── REQUIREMENTS_TRACEABILITY.md
│
├── src/
│   ├── main/
│   │   ├── java/com/demeus/
│   │   │   ├── app/
│   │   │   ├── config/
│   │   │   ├── factory/
│   │   │   ├── model/
│   │   │   ├── observer/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── strategy/
│   │   │   └── ui/
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/com/demeus/
│
├── Dockerfile
├── pom.xml
├── README.md
└── sonar-project.properties
```

---

## 13. Build & Execution

### Requirements

- JDK 17 or later
- Apache Maven 3.9+
- Docker (optional)
- IntelliJ IDEA (recommended)

### Commands

```powershell
# Compile and test
mvn clean test

# Full verification
mvn clean verify

# Run JavaFX application
mvn javafx:run

# Build Docker image
docker build -t demeus:1.0.0 .
```

---

## 14. Assessment Documentation

| Document | Contents |
|---|---|
| `ASSESSMENT_RUBRIC.md` | Rubric mapping |
| `ASSESSMENT_EVIDENCE.md` | Evidence checklist |
| `BUILD_VALIDATION.md` | Build and verification records |
| `FINAL_PROJECT_REPORT.md` | Final project report |
| `REQUIREMENTS_TRACEABILITY.md` | Requirement-to-implementation mapping |
| `class-diagram.puml` | UML class diagram |

---

**DEMEUS — Digital Museum & Artifact Management System**

*Preserving History Through Technology*
