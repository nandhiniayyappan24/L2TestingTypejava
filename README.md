# Mutation Testing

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

**1 techniques**, **4 metrics**.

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

### Mutation Score (`techniques/Mutation Score/`)

- **Fault Detection Capability** → Logic Error Sensitivity (`PIT` / `PIT 1.19.6`)
- **Test Coverage Quality Validation** → Test Rigor Assessment (`PIT` / `PIT 1.19.6`)
- **Test Case Improvement Identification** → Weak Spot Localization (`PIT` / `PIT 1.19.6`)
- **Edge Case Detection** → Boundary Mutant Analysis (`PIT` / `PIT 1.19.6`)
