# Refactoring evidence log (R4)

Record each change after tests are green. Link the issue, test, commit and measured static-analysis output. The following are code areas to inspect and record as verified smells; do not mark an item resolved unless the code and analysis output demonstrate the change.

| # | Candidate smell / area | Refactoring approach | Test that protects behaviour | Commit / PR | Before → after metric |
|---:|---|---|---|---|---|
| 1 | Compressed multi-responsibility artifact service methods | Extract focused validation and keep repository operations in service | ArtifactServiceTest | [link] | [measure] |
| 2 | Raw IllegalArgumentException for invalid artifact input | Introduce ArtifactValidationException | ArtifactServiceTest | [link] | [measure] |
| 3 | Generic storage exception without domain meaning | Introduce DataStorageException and log context | JsonFileAdapterTest | [link] | [measure] |
| 4 | JSON file operations mixed with repository mapping | Keep JSON serialization in JsonFileAdapter | JsonRepositoryIntegrationTest | [link] | [measure] |
| 5 | Search normalization mixed into filter predicates | Normalize query and era once | SearchServiceTest | [link] | [measure] |
| 6 | Exhibition input normalization duplicated in UI/service | Centralize defaults and trimming in ExhibitionService | ExhibitionServiceTest | [link] | [measure] |
| 7 | Observer list exposed to mutation during notification | Notify from a defensive copy | ArtifactServiceTest | [link] | [measure] |
| 8 | Update operation could silently recreate a missing artifact | Require existing old record before update | ArtifactServiceTest | [link] | [measure] |
| 9 | Future acquisition year accepted by validation | Validate against current year | ArtifactServiceTest | [link] | [measure] |
| 10 | No dedicated repository persistence regression test | Add temp-directory reopen integration tests | JsonRepositoryIntegrationTest | [link] | [measure] |

These are code-level improvements included in the supplied project. For full rubric evidence, use the team's Git history to demonstrate test-first green steps and attach actual PMD/Sonar before-and-after metrics. This document is not a substitute for measured static-analysis results.
