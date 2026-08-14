# Development Process Analysis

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

**1 techniques**, **5 metrics**.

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

### Code Churn (`techniques/Code Churn/`)

- **Risk-Based Testing Prioritization** → Code Churn Score (`Git` / `git / PyDriller`)
- **Regression Testing Focus** → Impact-Driven Verification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Defect Prediction** → Fault Probability Modeling (`Git` / `git / PyDriller`)
- **Test Case Maintenance Identification** → Validation Suite Updates (`Git` / `git / PyDriller`)
- **Change Impact Analysis** → Side Effect Mapping (`Git` / `git / PyDriller`)
