# Performance Code (Repository)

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

**9 techniques**, **10 metrics**.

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

### Algorithmic Complexity (`techniques/Algorithmic Complexity/`)

- **Complexity-Based Performance Risk** → Cyclomatic Complexity (Performance Hotspots) (`PMD` / `PMD 7.26`)
- **Big-O Complexity Review** → Nested Loop Depth Count (`CK` / `PMD 7.26 + Lizard`)

### Build Performance (`techniques/Build Performance/`)

- **Build Time Regression** → Build Duration (seconds) (`Git` / `git / PyDriller`)

### Bundle Size Analysis (`techniques/Bundle Size Analysis/`)

- **Unused Dependency Detection** → Unused Import Count (`PMD` / `PMD 7.26`)

### Concurrency Analysis (`techniques/Concurrency Analysis/`)

- **Thread-Safety Pattern Detection** → Race Condition Risk Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Database Query Analysis (`techniques/Database Query Analysis/`)

- **N+1 Query Pattern Detection** → N+1 Query Anti-Pattern Count (`PMD` / `PMD 7.26`)

### Dependency Graph Analysis (`techniques/Dependency Graph Analysis/`)

- **Circular Dependency Detection** → Circular Dependency Count (`PMD` / `PMD 7.26`)

### Memory Management (`techniques/Memory Management/`)

- **Memory Allocation Pattern Analysis** → Large Allocation in Loop Count (`PMD` / `PMD 7.26`)

### Technical Debt (`techniques/Technical Debt/`)

- **Code Churn in Performance-Critical Paths** → Churn Score (Performance Modules) (`Git` / `git / PyDriller`)

### Test Coverage (`techniques/Test Coverage/`)

- **Performance Test Code Coverage** → Performance Test Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)
