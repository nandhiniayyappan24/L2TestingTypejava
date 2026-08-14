# L2TestingTypejava

Java metric fixture repository. Each branch is an isolated L2 Testing Type (or sheet-category) Maven project.

## Tool versions

Primary and secondary tool versions are sourced from:
- `Final_Enterprise_Mapping_Matrix 1.xlsx` (Java sheet)
- `Alternative_Tools_Enterprise_Mapping_Matrix.xlsx` (Java sheet)

## Branches

- `Code-Quality-Auditing` — Code Quality Auditing (White Box)
- `Control-Flow-Testing` — Control Flow Testing (White Box)
- `Data-Flow-Testing` — Data Flow Testing (White Box)
- `Development-Process-Analysis` — Development Process Analysis (White Box)
- `Mutation-Testing` — Mutation Testing (White Box)
- `Readability--Maintainability` — Readability / Maintainability (White Box)
- `Security-White-box-Testing` — Security White-box Testing (White Box)
- `Static-Code-Analysis` — Static Code Analysis (White Box)
- `Structural-Analysis` — Structural Analysis (White Box)
- `Test-RegressionCoverage-Analysis` — Test Regression/Coverage Analysis (White Box)
- `Security-Code-Repository` — Security Code (Repository)
- `Security-URL-API-Service` — Security URL (API Service)
- `Compliance-URL-API-Service` — Compliance URL (API Service)
- `Performance-URL-API-Service` — Performance URL (API Service)
- `Performance-Code-Repository` — Performance Code (Repository)
- `Compliance-Code-Repository` — Compliance Code (Repository)

## Build

```bash
mvn test
# or
./scripts/build.sh
```
