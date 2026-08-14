# Readability / Maintainability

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

**1 techniques**, **7 metrics**.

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

### Cognitive Complexity (`techniques/Cognitive Complexity/`)

- **Maintainability Evaluation** → Technical Debt Impact (`PMD` / `PMD 7.26 + Lizard`)
- **Testability Analysis** → Unit Test Complexity (`PMD` / `PMD 7.26 + Lizard`)
- **Risk Detection** → Defect Probability (`PMD` / `PMD 7.26 + Lizard`)
- **Refactoring Guidance** → Modularization Opportunity (`PMD` / `PMD 7.26 + Lizard`)
- **Code Review Support** → Reviewer Fatigue Factor (`PMD` / `PMD 7.26 + Lizard`)
- **Testing Effort Prioritization** → QA Resource Allocation (`PMD` / `PMD 7.26 + Lizard`)
- **Code Understandability Analysis** → Human Cognitive Load (`PMD` / `PMD 7.26 + Lizard`)
