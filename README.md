# Data Flow Testing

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

**2 techniques**, **16 metrics**.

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

### All Definition Coverage (`techniques/All Definition Coverage/`)

- **Variable Definition Detection** → All-Defs Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)
- **Definition-Use Mapping** → Data Path Correlation (`JaCoCo` / `JaCoCo 0.8.14`)
- **Coverage Measurement** → DU-Path Validation (`JaCoCo` / `JaCoCo 0.8.14`)
- **Uncovered Definition Detection** → Dead Data Identification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Edge Case Handling** → Null and Boundary Flow Analysis (`JaCoCo` / `JaCoCo 0.8.14`)
- **Reporting Validation** → Audit Trail Verification (`JaCoCo` / `JaCoCo 0.8.14`)

### All Uses Coverage (`techniques/All Uses Coverage/`)

- **Computational Use Detection (C-Use)** → Data Processing Validation (`JaCoCo` / `JaCoCo 0.8.14`)
- **Predicate Use Detection (P-Use)** → Logic Influence Assessment (`JaCoCo` / `JaCoCo 0.8.14`)
- **Definition-Use Pair Identification** → Path Correlation Mapping (`JaCoCo` / `JaCoCo 0.8.14`)
- **All-Uses Coverage Verification** → Comprehensive Data Proofing (`JaCoCo` / `JaCoCo 0.8.14`)
- **Partial Uses Coverage Detection** → Data Flow Gap Analysis (`JaCoCo` / `JaCoCo 0.8.14`)
- **Multiple Definitions Handling** → Ambiguity Resolution (`JaCoCo` / `JaCoCo 0.8.14`)
- **Cross-Function Use Detection** → Inter-procedural Tracking (`JaCoCo` / `JaCoCo 0.8.14`)
- **Unreachable Use Detection** → Ghost Use Identification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Coverage Reporting Validation** → Data Integrity Audit (`JaCoCo` / `JaCoCo 0.8.14`)
- **Variable Use Detection** → All-Uses Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)
