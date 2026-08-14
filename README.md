# Structural Analysis

Java Maven project for L2 metric fixtures (tool versions from `Final_Enterprise_Mapping_Matrix 1.xlsx`).

## Project layout

```
techniques/<L3 Technique Name>/   # one folder per L3 Technique
  *.java                          # metric fixture classes
  metrics_manifest.json
pom.xml                           # Maven build with CK/PMD/CPD/JaCoCo/etc.
src/test/java/MetricModuleTest.java
scripts/build.ps1 | build.sh
metrics_mapping.json
```

**1 techniques**, **6 metrics**.

## Primary tools (Java)

- **CK**: 17.0
- **CPD**: 8.0
- **Checkstyle**: 21.0
- **Git**: 8.0
- **JaCoCo**: 8.0
- **OWASP-Dependency-Check**: 8.0
- **PIT**: 8.0
- **PMD**: 8.0
- **SpotBugs**: 11.0
- **Static-DU-JaCoCo-composite**: 8.0
- **diff-cover**: 8.0

## Techniques

### Cyclomatic Complexity (`techniques/Cyclomatic Complexity/`)

- **Static Analysis Metric** → Execution Path Integrity (`CK` / `PMD 7.26`)
- **Decision Coverage** → Decision Outcome Verification (`CK` / `PMD 7.26`)
- **Condition Coverage** → Logical Sub-expression Validation (`CK` / `PMD 7.26`)
- **Logic Coverage Metric** → Total Logical Combinatorial Coverage (`CK` / `PMD 7.26`)
- **Maintainability Analysis** → Technical Debt Impact (`CK` / `PMD 7.26`)
- **Test Prioritization** → QA Resource Allocation (`CK` / `PMD 7.26`)
