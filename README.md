# L2TestingTypejava

Java metric fixture repository for the Testable strategy mapping. Each branch is an isolated **Maven project** covering one L2 Testing Type (White Box) or one Excel sheet category (Security/Compliance/Performance).

**Remote:** https://github.com/nandhiniayyappan24/L2TestingTypejava.git

## Tool versions (from Excel — do not change manually)

| Primary Tool | Version (Enterprise Matrix) | Secondary Tool | Version (Alt Matrix) |
|---|---|---|---|
| CK | 0.42.0 | PMD 7.26 + Lizard | 7.26 |
| CPD | 7.26.0 | JaCoCo 0.8.14 | 0.8.14 |
| Checkstyle | 10.21.1 | PMD 7.26 | 7.26 |
| Git | 2.47.1 | CPD (PMD 7.26) | 7.26 |
| JaCoCo | 0.8.14 | PMD 7.26 + Checkstyle | 7.26 |
| OWASP-Dependency-Check | 12.1.0 | SpotBugs 4.10.3 + FindSecBugs 1.14 | 4.10.3 |
| PIT | 1.19.6 | OWASP Dep-Check 13 / Grype | 13.0.0 |
| PMD | 7.26.0 | JaCoCo 0.8.14 (branch proxy) | 0.8.14 |
| SpotBugs | 4.10.3 | PIT 1.19.6 | 1.19.6 |
| Static-DU-JaCoCo-composite | 0.8.14 | diff-cover + JaCoCo 0.8.14 | 0.8.14 |
| diff-cover | 9.2.0 | custom def-use (JaCoCo + AST) | 0.8.14 |
| | | git / PyDriller | 2.7 |

Sources:
- `Final_Enterprise_Mapping_Matrix 1.xlsx` → Java sheet
- `Alternative_Tools_Enterprise_Mapping_Matrix.xlsx` → Java sheet
- `Testable_Strategy_Metrics_Mapping_v0.2 (1).xlsx` → L2/L3/L4/L5 mappings

## Branches (16 total, 179 metrics)

### White Box — L2 Testing Type branches

| Branch | L2 Testing Type | Metrics |
|---|---|---|
| `Structural-Analysis` | Structural Analysis | 6 |
| `Readability--Maintainability` | Readability / Maintainability | 7 |
| `Code-Quality-Auditing` | Code Quality Auditing | 7 |
| `Static-Code-Analysis` | Static Code Analysis | 12 |
| `Security-White-box-Testing` | Security White-box Testing | 15 |
| `Control-Flow-Testing` | Control Flow Testing | 22 |
| `Mutation-Testing` | Mutation Testing | 4 |
| `Test-RegressionCoverage-Analysis` | Test Regression/Coverage Analysis | 6 |
| `Data-Flow-Testing` | Data Flow Testing | 16 |
| `Development-Process-Analysis` | Development Process Analysis | 5 |

### Sheet-category branches

| Branch | Excel Sheet | Metrics |
|---|---|---|
| `Security-Code-Repository` | Security Code (Repository) | 9 |
| `Security-URL-API-Service` | Security URL (API Service) | 17 |
| `Compliance-URL-API-Service` | Compliance URL (API Service) | 17 |
| `Performance-URL-API-Service` | Performance URL (API Service) | 16 |
| `Performance-Code-Repository` | Performance Code (Repository) | 10 |
| `Compliance-Code-Repository` | Compliance Code (Repository) | 10 |

## Project structure (each branch)

```
techniques/<L3 Technique Name>/     # e.g. techniques/Code Duplication/
  *.java                            # one class per L4/L5 metric pair
  metrics_manifest.json
pom.xml                             # Maven + JaCoCo/PMD/Checkstyle/SpotBugs/PIT/OWASP
src/test/java/MetricModuleTest.java
scripts/build.ps1 | build.sh
metrics_mapping.json
.github/workflows/build.yml
config/checkstyle.xml
```

Example — branch `Code-Quality-Auditing`:

```
techniques/Code Duplication/
  DefectPropagationRiskDetectionMultiPointFailureProbability.java
  RefactoringIdentificationRedundancyLocalization.java
  ...
```

## How to build

**Prerequisites:** JDK 17+, Maven 3.9+, Git

```bash
git clone https://github.com/nandhiniayyappan24/L2TestingTypejava.git
cd L2TestingTypejava
git checkout Code-Quality-Auditing   # pick any branch

# Full pipeline
mvn clean test                       # compile + unit tests + JaCoCo report
./scripts/build.sh                   # Linux/macOS: compile, test, jacoco, pmd, checkstyle, spotbugs

# Individual tool runs (primary tools only)
mvn pmd:pmd                          # PMD 7.26
mvn checkstyle:checkstyle            # Checkstyle
mvn spotbugs:spotbugs                # SpotBugs 4.10.3
mvn org.pitest:pitest-maven:mutationCoverage   # PIT 1.19.6
mvn org.jacoco:jacoco-maven-plugin:report      # JaCoCo 0.8.14
mvn org.owasp:dependency-check-maven:check     # OWASP Dependency-Check
mvn pmd:cpd                          # CPD (via PMD plugin)
```

### Build flow (what happens step by step)

1. **Maven compile** — `build-helper-maven-plugin` registers each `techniques/<L3>/` folder as a Java source root; all metric fixture classes compile (default package).
2. **Unit tests** — `MetricModuleTest` loads every generated class and verifies `METRIC_META` exists.
3. **JaCoCo** — attaches agent during tests; produces `target/site/jacoco/index.html` (branch/line coverage for coverage metrics).
4. **PMD + CPD** — static analysis and copy-paste detection on all technique sources (complexity, duplication, lint metrics).
5. **Checkstyle** — style/rule violation detection.
6. **SpotBugs + FindSecBugs** — bytecode security bug detection (SAST metrics).
7. **PIT** (optional/manual) — mutation testing for Mutation Testing branch.
8. **OWASP Dependency-Check** (optional/manual) — SCA for Security/Compliance branches.
9. **Git / diff-cover** — run externally against PR diffs using JaCoCo XML output.

CI runs compile + test + JaCoCo on every push via `.github/workflows/build.yml`.

## Regenerate locally

```bash
python generate_java_repo.py   # from workspace root
python audit_java_repo.py      # verify 179 metrics across 16 branches
```
