# Build validation status

Validation performed while preparing this archive:

- Maven `pom.xml` and Checkstyle XML parsed successfully.
- GitHub Actions workflow and GitHub issue form YAML parsed successfully.
- Core Java domain, strategy, factory, observer, exception, repository-interface and service sources compiled successfully with `javac --release 17`.
- The complete Maven build, JUnit execution, JaCoCo measurement, Checkstyle/PMD execution, SonarCloud scan, JavaFX launch and Docker build were **not run in this preparation environment** because Maven and Docker are not installed here and external Maven downloads were unavailable.

Run these commands on the team's Java 17+ / Maven environment before submission:

```bash
mvn --batch-mode clean verify
mvn javafx:run
docker build -t demeus:1.0.0 .
```

Only report actual test counts, coverage percentages, static-analysis metrics, successful CI status and Docker results after these commands/workflows complete. The 70% JaCoCo gate is configured for the service and repository classes and may identify additional test gaps that should be fixed rather than bypassed.
