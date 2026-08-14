# Static Code Analysis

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

**1 techniques**, **12 metrics**.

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

### Lint / Rule Violations (`techniques/Lint - Rule Violations/`)

- **Rule Detection Test** → Violation Density per KLOC (`Checkstyle` / `PMD 7.26`)
- **Unused Variable Detection** → Resource Waste Identification (`Checkstyle` / `PMD 7.26`)
- **Naming Convention Validation** → Semantic Consistency Score (`Checkstyle` / `PMD 7.26`)
- **Code Style Rule Validation** → Syntactic Uniformity Score (`Checkstyle` / `PMD 7.26`)
- **Complexity Rule Detection** → Structural Threshold Monitoring (`Checkstyle` / `PMD 7.26`)
- **Rule Severity Classification** → Impact Prioritization (`Checkstyle` / `PMD 7.26`)
- **Multiple Violations Detection** → Aggregated Risk Assessment (`Checkstyle` / `PMD 7.26`)
- **False Positive Prevention** → Accuracy Tuning (`Checkstyle` / `PMD 7.26`)
- **Custom Rule Validation** → Project-Specific Enforcement (`Checkstyle` / `PMD 7.26`)
- **Configuration File Handling** → Environment Standardization (`Checkstyle` / `PMD 7.26`)
- **CI/CD Integration Validation** → Automated Gatekeeping (`Checkstyle` / `PMD 7.26`)
- **Violation Reporting Validation** → Quality Audit Trail (`Checkstyle` / `PMD 7.26`)
