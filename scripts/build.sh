#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"
mvn -q -DskipTests compile
mvn -q test
mvn -q jacoco:report
mvn -q pmd:pmd
mvn -q checkstyle:checkstyle
mvn -q spotbugs:spotbugs
echo '{"status":"pass"}' > build_report.json
