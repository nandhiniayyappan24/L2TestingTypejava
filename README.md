# Compliance URL (API Service)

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

**15 techniques**, **17 metrics**.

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

### API Endpoint Validation (`techniques/API Endpoint Validation/`)

- **Unauthenticated Endpoint Testing** → Unauthenticated API Endpoint Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Audit Evidence Completeness (`techniques/Audit Evidence Completeness/`)

- **SOC 2 Evidence Collection Rate** → Evidence Collection Rate % (`Checkstyle` / `PMD 7.26 + Checkstyle`)

### Authentication & Authorization Testing (`techniques/Authentication & Authorization Testing/`)

- **Broken Access Control Testing** → Unauthorized Access Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Authorization Testing (`techniques/Authorization Testing/`)

- **BOLA / IDOR Testing** → BOLA Finding Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Change Management Testing (`techniques/Change Management Testing/`)

- **Change Control Verification** → Unreviewed Change Count (`Git` / `git / PyDriller`)

### Consent & Age-Gate Compliance (`techniques/Consent & Age-Gate Compliance/`)

- **COPPA Age Verification Testing** → Age-Gate Bypass Count (`JaCoCo` / `JaCoCo 0.8.14`)

### Cookie & Consent Testing (`techniques/Cookie & Consent Testing/`)

- **Cookie Consent Compliance** → Non-Consented Tracker Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)

### DAST — Dynamic Application Security Testing (`techniques/DAST — Dynamic Application Security Testing/`)

- **OWASP Top 10 Vulnerability Scan** → OWASP High/Critical Finding Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **SQL Injection Testing** → SQLi Vulnerability Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **XSS Testing** → XSS Vulnerability Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Data Subject Rights Testing (`techniques/Data Subject Rights Testing/`)

- **Right-to-Erasure Testing** → Data Deletion Verification Rate (`PMD` / `PMD 7.26`)

### PII in API Responses (`techniques/PII in API Responses/`)

- **PII Exposure in Live Responses** → PII in API Response Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Payment Data Security (`techniques/Payment Data Security/`)

- **Cardholder Data Exposure Scan** → CHD Exposure Finding Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)

### Rate Limiting Compliance (`techniques/Rate Limiting Compliance/`)

- **Rate Limit Enforcement Testing** → APIs Without Rate Limiting Count (`PMD` / `PMD 7.26`)

### Session Management Testing (`techniques/Session Management Testing/`)

- **Session Timeout Compliance** → Session Timeout Compliance Rate (`PMD` / `PMD 7.26`)

### TLS/Encryption Compliance (`techniques/TLS-Encryption Compliance/`)

- **TLS Configuration Testing** → Weak TLS Config Count (`Checkstyle` / `PMD 7.26 + Checkstyle`)

### Transport Security (`techniques/Transport Security/`)

- **Security Header Validation** → Missing Security Header Count (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
