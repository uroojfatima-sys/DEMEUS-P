# Software Construction Lab — Assessment Rubric (20 marks)

| Criterion | Excellent | Good | Satisfactory | Poor |
|---|---|---|---|---|
| R1 Git and Agile (2) | Atomic commits, protected main, 3+ reviewed PRs, linked issues, tagged release (2) | Most practices; a few vague commits (1.5) | Little branching or review (1) | One bulk commit, no board (0) |
| R2 Setup, GUI and layers (3) | Checkstyle enforced; JAR runs; UML matches code; clean layers (3) | Minor UML mismatches or warnings (2) | Logic leaks into controllers (1) | Does not build, or no layers (0) |
| R3 SOLID and patterns (3) | 3+ justified, correct patterns; SOLID fixes shown (3) | Three patterns, one weak (2) | One or two, applied mechanically (1) | Missing or forced (0) |
| R4 Refactoring and analysis (3) | 10+ smells removed in green steps; metrics improve; legacy class covered (3) | 7–9 smells; limited analysis (2) | Some refactoring; thin tests (1) | Little change or broken tests (0) |
| R5 Defensive coding (2) | All input validated; custom exceptions; useful logs; friendly dialogs (2) | Most inputs validated (1.5) | Basic try/catch only (1) | Crashes on bad input (0) |
| R6 Testing (3) | TDD history; systematic cases; Mockito and integration tests; 70%+ coverage (3) | One gap, or 55–69% coverage (2) | Few tests, no design (1) | No meaningful tests (0) |
| R7 CI/CD and Docker (2) | Pipeline enforces gates; Docker works (2) | Pipeline works; Docker incomplete (1.5) | Pipeline builds only (1) | No pipeline (0) |
| R8 Demo, review, viva (2) | Smooth demo; useful review; retro actions; both explain code (2) | Minor gaps in explanation (1.5) | One member cannot explain (1) | Cannot explain own code (0) |

**Important:** GitHub-hosted reviews, branch protection, board history, measured static-analysis results, a successful CI run, and live demo evidence must be created/recorded by the team. They cannot be truthfully manufactured inside a source ZIP.
