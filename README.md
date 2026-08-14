# Security Code (Repository)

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

**4 techniques**, **9 metrics**.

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

### Access Control (`techniques/Access Control/`)

- **Privileged Access Audit** → Overprivileged Account Count (`Git` / `git / PyDriller`)

### Change Management Testing (`techniques/Change Management Testing/`)

- **Change Control Verification** → Unreviewed Change Count (`Git` / `git / PyDriller`)

### IaC Scanning (`techniques/IaC Scanning/`)

- **Open Security Group Rule Detection** → Open Firewall Rule Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **Unencrypted Storage Definition** → Unencrypted Storage Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **Publicly Exposed Resource Detection** → Public Storage Bucket Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)
- **CIS Benchmark Compliance** → CIS Benchmark Violation Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)

### Secret Scanning (`techniques/Secret Scanning/`)

- **Hardcoded Secret Detection** → Secrets Exposed in Code Count (`OWASP-Dependency-Check` / `OWASP Dep-Check 13 / Grype`)
- **Pre-Commit Secret Prevention** → Blocked Secret Commit Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Secrets in Git History** → Historical Secret Exposure Count (`OWASP-Dependency-Check` / `OWASP Dep-Check 13 / Grype`)
