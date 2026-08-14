# Compliance Code (Repository)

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

**6 techniques**, **10 metrics**.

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

### Change Management Testing (`techniques/Change Management Testing/`)

- **Change Control Verification** → Unreviewed Change Count (`Git` / `git / PyDriller`)

### IaC Security Scanning (`techniques/IaC Security Scanning/`)

- **Open Security Group Rule Detection** → Open Firewall Rule Count (IaC) (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **Unencrypted Storage Definition** → Unencrypted Storage Count (IaC) (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **Publicly Exposed Resource Detection** → Public Storage Bucket Count (IaC) (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **CIS Benchmark Compliance** → CIS Benchmark Violation Count (IaC) (`Checkstyle` / `PMD 7.26 + Checkstyle`)

### PII Logging Detection (`techniques/PII Logging Detection/`)

- **PII in Log Statements** → PII Log Statement Count (`PMD` / `PMD 7.26`)

### Secret Detection (`techniques/Secret Detection/`)

- **Hardcoded Secret Scan** → Secrets Exposed in Code Count (`OWASP-Dependency-Check` / `OWASP Dep-Check 13 / Grype`)
- **Pre-Commit Secret Prevention** → Blocked Secret Commit Count (`OWASP-Dependency-Check` / `OWASP Dep-Check 13 / Grype`)

### Secret Management (`techniques/Secret Management/`)

- **Secrets in Repo History** → Historical Secret Exposure Count (`OWASP-Dependency-Check` / `OWASP Dep-Check 13 / Grype`)

### Student PII Exposure Scan (`techniques/Student PII Exposure Scan/`)

- **PII in Codebase Detection** → PII in Codebase Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
