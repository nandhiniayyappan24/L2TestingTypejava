# Control Flow Testing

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

**3 techniques**, **22 metrics**.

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

### Branch Coverage (`techniques/Branch Coverage/`)

- **Conditional Logic Testing** → Boolean Accuracy Check (`JaCoCo` / `JaCoCo 0.8.14`)
- **Control Flow Validation** → Sequence Integrity Mapping (`JaCoCo` / `JaCoCo 0.8.14`)
- **Loop Condition Testing** → Iteration Boundary Verification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Edge Case Detection** → Boundary Failure Identification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Logic Error Detection** → Branch Misdirection Discovery (`JaCoCo` / `JaCoCo 0.8.14`)
- **Test Case Completeness** → Decision Coverage Gap Analysis (`JaCoCo` / `JaCoCo 0.8.14`)
- **Decision Outcome Verification** → Branch Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)

### Path Coverage (`techniques/Path Coverage/`)

- **Path Execution Tracking** → Retrieving data. Wait a few seconds and try to cut or copy again. (`JaCoCo` / `JaCoCo 0.8.14`)
- **Complete Coverage Path Verification** → Full Logic Validation (`JaCoCo` / `JaCoCo 0.8.14`)
- **Partial Path Coverage Detection** → Gap Identification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Nested Condition Path Testing** → Deep Logic Probing (`JaCoCo` / `JaCoCo 0.8.14`)
- **Loop Path Detection** → Iterative Route Analysis (`JaCoCo` / `JaCoCo 0.8.14`)
- **Unreachable Path Detection** → Ghost Code Discovery (`JaCoCo` / `JaCoCo 0.8.14`)
- **Exception Path Handling** → Error Flow Verification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Multi-Function Path Tracking** → Cross-Component Mapping (`JaCoCo` / `JaCoCo 0.8.14`)
- **CI/CD Integration Test** → Automated Quality Enforcement (`JaCoCo` / `JaCoCo 0.8.14`)
- **Path Detection Testing** → Path Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)

### Statement Coverage (`techniques/Statement Coverage/`)

- **Unit Testing Support** → Test Case Granularity (`JaCoCo` / `JaCoCo 0.8.14`)
- **Dead Code Detection** → Unreachable Logic Identification (`JaCoCo` / `JaCoCo 0.8.14`)
- **Test Completeness Evaluation** → Coverage Gap Analysis (`JaCoCo` / `JaCoCo 0.8.14`)
- **Basic Logic Validation** → Surface-Level Correctness (`JaCoCo` / `JaCoCo 0.8.14`)
- **Code Execution Verification** → Statement Coverage % (`JaCoCo` / `JaCoCo 0.8.14`)
