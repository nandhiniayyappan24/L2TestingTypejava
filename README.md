# Security White-box Testing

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

**2 techniques**, **15 metrics**.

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

### Dependency Risk (SCA) (`techniques/Dependency Risk (SCA)/`)

- **Transitive Dependency Analysis** → Hidden Relationship Mapping (`PMD` / `PMD 7.26`)
- **License Compliance Testing** → Legal Risk Validation (`PMD` / `PMD 7.26`)
- **Supply Chain Security Analysis** → Trust Integrity Verification (`PMD` / `PMD 7.26`)
- **Dependency Health Monitoring** → Community Vitality Tracking (`PMD` / `PMD 7.26`)
- **Risk Prioritization** → Mitigation Effort Ranking (`PMD` / `PMD 7.26`)
- **Continuous Dependency Monitoring** → Real-Time Alerting (`PMD` / `PMD 7.26`)
- **Vulnerability Dependency Detection** → Known CVE Count (`PMD` / `PMD 7.26`)
- **Outdated Dependency Detection** → Version Lag Assessment (`PMD` / `PMD 7.26`)

### Static Vulnerabilities (SAST) (`techniques/Static Vulnerabilities (SAST)/`)

- **Secure Coding Validation** → Best Practice Compliance (`Checkstyle` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Input Validation Testing** → Entry Point Sanitization (`PMD` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Data Flow Security Analysis** → Sensitive Information Tracking (`PMD` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Authentication & Authorization Weakness Detection** → Access Control Verification (`PMD` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Dependency & Library Vulnerability Detection** → Supply Chain Security (`SpotBugs` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Compliance & Security Standard Validation** → Regulatory Alignment (`PMD` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
- **Security Vulnerability Detection** → Exploit Surface Identification (`PMD` / `SpotBugs 4.10.3 + FindSecBugs 1.14`)
