# Proposal requirements traceability

| Proposal requirement | Implementation location |
|---|---|
| FR-01 to FR-05: artifact CRUD and validation | `ui/MainView.java`, `service/ArtifactService.java`, `exception/ArtifactValidationException.java` |
| FR-06 and FR-07: search/filter | `service/SearchService.java`, Collection screen in `ui/MainView.java` |
| FR-08 and FR-09: exhibitions and membership | `service/ExhibitionService.java`, `model/Exhibition.java`, Exhibitions screen |
| FR-10: preservation priority variants | `service/PreservationService.java`, `strategy/*PriorityStrategy.java` |
| FR-11: reports and collection summaries | `service/ReportService.java`, Reports screen |
| FR-12: local JSON persistence | `repository/Json*Repository.java`, `repository/JsonFileAdapter.java`, `data/*.json` |
| FR-13: Settings/About | Settings screen in `ui/MainView.java`, `config/AppSettings.java` |
| Layered architecture | `model/`, `service/`, `repository/`, `ui/` |
| Factory / Strategy / Observer / Adapter / Singleton | `factory/`, `strategy/`, `observer/`, `repository/JsonFileAdapter.java`, `config/AppSettings.java` |
| JUnit 5, Mockito, integration tests | `src/test/java/` |
| JaCoCo, Checkstyle, PMD, SonarCloud configuration | `pom.xml`, `config/checkstyle.xml`, `sonar-project.properties`, `.github/workflows/maven.yml` |
| Docker and CI/CD | `Dockerfile`, `.github/workflows/maven.yml` |
| UML | `docs/class-diagram.puml` |

The JavaFX visual design and local JSON approach from the supplied project have been retained. See `ASSESSMENT_EVIDENCE.md` for what still requires live team/GitHub evidence.
