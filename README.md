# Performance URL (API Service)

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

**10 techniques**, **16 metrics**.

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

### Caching Effectiveness (`techniques/Caching Effectiveness/`)

- **Cache Hit Rate Testing** → Cache Hit Rate % (`JaCoCo` / `JaCoCo 0.8.14`)

### Connection Management (`techniques/Connection Management/`)

- **Connection Pool Exhaustion Testing** → Connection Pool Saturation % (`JaCoCo` / `JaCoCo 0.8.14`)

### Endpoint Latency Profiling (`techniques/Endpoint Latency Profiling/`)

- **Slowest Endpoint Detection** → Top-N Slowest Endpoints (p95 ms) (`JaCoCo` / `JaCoCo 0.8.14`)

### Endurance Testing (`techniques/Endurance Testing/`)

- **Soak Testing** → Memory Leak Score (`JaCoCo` / `JaCoCo 0.8.14`)

### Error State Stability (`techniques/Error State Stability/`)

- **Error Rate Monitoring** → 4xx/5xx Error Rate % (`JaCoCo` / `JaCoCo 0.8.14`)

### Latency Consistency (`techniques/Latency Consistency/`)

- **p95 Latency Testing** → p95 Response Time (ms) (`JaCoCo` / `JaCoCo 0.8.14`)
- **p99 Latency Testing** → p99 Response Time (ms) (`JaCoCo` / `JaCoCo 0.8.14`)
- **Mean Response Time Monitoring** → Mean Response Time (ms) (`JaCoCo` / `JaCoCo 0.8.14`)

### Load Signal Delta (`techniques/Load Signal Delta/`)

- **Load Testing** → Throughput Under Load (RPS) (`JaCoCo` / `JaCoCo 0.8.14`)
- **Stress Testing** → Peak Load Degradation % (`JaCoCo` / `JaCoCo 0.8.14`)
- **Baseline Comparison Testing** → Performance Regression Delta % (`JaCoCo` / `JaCoCo 0.8.14`)
- **Concurrency Testing** → Max Concurrent Users (VU) (`JaCoCo` / `JaCoCo 0.8.14`)

### Soak Testing (`techniques/Soak Testing/`)

- **CPU Utilisation Monitoring** → Average CPU Utilisation % (Soak) (`JaCoCo` / `JaCoCo 0.8.14`)

### Spike Testing (`techniques/Spike Testing/`)

- **Traffic Surge Handling** → Spike Recovery Time (s) (`JaCoCo` / `JaCoCo 0.8.14`)
- **Error Rate During Spike** → Spike Error Rate % (`JaCoCo` / `JaCoCo 0.8.14`)

### Throughput Consistency (`techniques/Throughput Consistency/`)

- **Request Success Rate** → Successful Request Rate % (`JaCoCo` / `JaCoCo 0.8.14`)
