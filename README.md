# Code Quality Auditing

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

### Code Duplication (`techniques/Code Duplication/`)

- **Defect Propagation Risk Detection** → Multi-Point Failure Probability (`CPD` / `CPD (PMD 7.26)`)
- **Refactoring Identification** → Redundancy Localization (`CPD` / `CPD (PMD 7.26)`)
- **Code Quality Assessment** → Structural Cleanliness Score (`CPD` / `CPD (PMD 7.26)`)
- **Test Maintenance Reduction** → Test Suite Streamlining (`CPD` / `CPD (PMD 7.26)`)
- **Refactoring Opportunity Detection** → Abstraction Potential (`CPD` / `CPD (PMD 7.26)`)
- **Risk-Based Testing Prioritization** → Regression Focus Mapping (`CPD` / `CPD (PMD 7.26)`)
- **Maintainability Testing** → Synchronization Verification (`CPD` / `CPD (PMD 7.26)`)
