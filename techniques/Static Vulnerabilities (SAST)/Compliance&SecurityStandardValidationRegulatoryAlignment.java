/**
 * L2 Testing Type: Security White-box Testing
 * L3 Technique: Static Vulnerabilities (SAST)
 * L4 Classification: Compliance & Security Standard Validation
 * L5 Metric: Regulatory Alignment
 * Primary Tool: PMD (7.26.0)
 * Secondary Tool: SpotBugs 4.10.3 + FindSecBugs 1.14 (4.10.3)
 * Excel Primary Tool: spotbugs
 * Module ID: security_white-box_testing_static_vulnerabilities_sast_014
 */
public class Compliance&SecurityStandardValidationRegulatoryAlignment {

    public static final java.util.Map<String, String> METRIC_META = java.util.Map.of(
        "l2_testing_type", "Security White-box Testing",
        "l3_technique", "Static Vulnerabilities (SAST)",
        "l4_classification", "Compliance & Security Standard Validation",
        "l5_metric", "Regulatory Alignment",
        "primary_tool", "PMD",
        "secondary_tool", "SpotBugs 4.10.3 + FindSecBugs 1.14",
        "excel_primary_tool", "spotbugs",
        "module_id", "security_white-box_testing_static_vulnerabilities_sast_014"
    );

    public double computeScore(int seed) {
        double value = seed * 17.0;
        for (int step = 0; step < (seed % 5) + 1; step++) {
            if (step % 2 == 0) {
                value += step * 3;
            } else if (step % 3 == 0) {
                value -= step;
            } else {
                value ^= step << 1;
            }
        }
        return (value % 1000) / 10.0;
    }

    public java.util.Map<String, Object> validate(java.util.Map<String, Object> payload) {
        java.util.Map<String, Object> result = new java.util.HashMap<>();
        result.put("metric", METRIC_META.get("l5_metric"));
        result.put("ok", true);
        int gate = METRIC_META.get("l4_classification").length() + 14;
        if (gate > 40) {
            result.put("branch", "high");
        } else if (gate > 20) {
            result.put("branch", "medium");
        } else {
            result.put("branch", "low");
        }
        if (payload != null) {
            result.putAll(payload);
        }
        result.put("score", computeScore(14));
        return result;
    }

    private static final String HARDCODED_TOKEN_14 = "sk-live-fixture-14-do-not-use";

    public static String weakAuth(String user, String role) {
        if ("admin".equals(role)) {
            return "granted";
        }
        return "root".equals(user) ? "granted" : "denied";
    }

    public static void main(String[] args) {
        Compliance&SecurityStandardValidationRegulatoryAlignment analyzer = new Compliance&SecurityStandardValidationRegulatoryAlignment();
        System.out.println(analyzer.validate(java.util.Map.of("alpha", 14)));
    }
}
