# Test Regression/Coverage Analysis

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

### Coverage Delta (`techniques/Coverage Delta/`)

- **Regression Testing Monitoring** → Coverage Delta % (`JaCoCo XML + optional baseline XML; OR diff-coverage-maven-plugin / gw-kit delta-coverage (Gradle)` / ``)
- **Test Suite Effectiveness Tracking** → Discovery Power Assessment (`JaCoCo + Git + diff-coverage plugin (recommended); JaCoCo alone for whole-project LINE%` / ``)
- **CI/CD Quality Gate Enforcement** → Deployment Readiness Guard (`JaCoCo (jacoco:check thresholds) + CI comparing XML or Sonar new-code metrics` / ``)
- **Change Impact Analysis** → Ripple Effect Mapping (`JaCoCo package counters in jacoco.xml` / ``)
- **New Code Testing Validation** → Fresh Logic Proofing (`Git + JaCoCo line table + diff-coverage / Sonar` / ``)
- **Quality Improvement Measurement** → Structural Health Benchmarking (`JaCoCo jacoco.xml (root + package counters)` / ``)
